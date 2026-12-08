#!/usr/bin/env python3
"""Host-side guard for Polygon UI tokens and native route wiring; not an emulator test."""
from pathlib import Path
import json
import re
ROOT=Path(__file__).resolve().parents[1]
p=ROOT/'patches/tg13/overlay/TMessagesProj/src/main'
ui=p/'java/org/telegram/ui'
def code(name):
    return (ui/name).read_text()
skin=code('PolygonDesign.java')
def const(name):
    return int(re.search(r'\b'+name+r'\s*=\s*0x([A-Fa-f0-9]{8})',skin)[1],16)
def srgb(x):
    x=x/255
    return x/12.92 if x<=.04045 else ((x+.055)/1.055)**2.4
def lum(c):
    return sum(srgb((c>>o)&255)*w for o,w in ((16,.2126),(8,.7152),(0,.0722)))
def ratio(a,b):
    lo,hi=sorted((lum(a),lum(b)))
    return (hi+.05)/(lo+.05)
def blend(a,b):
    af=((a>>24)&255)/255
    return sum(round(((a>>n)&255)*af+((b>>n)&255)*(1-af))<<n for n in (16,8,0))
P,S,A=(const(x) for x in ('PRIMARY','SECONDARY','ACCENT'))
pairs=[]
for label,bg in [('список',const('BASE')),('панель',const('SURFACE')),('закреплённое',const('PINNED')),
                 ('нижняя панель, верх',0xff263440),('нижняя панель, низ',0xff131b23),
                 ('входящее',0xff222c37),('входящее выбранное',0xff344657),
                 ('исходящее',0xff1f4d48),('исходящее выбранное',0xff24554f)]:
    pairs.extend(((f'{label}: основной текст',P,bg),(f'{label}: подпись',S,bg)))
for n in ('BUTTON','BUTTON_PRESSED','BADGE'):
    pairs.append((n,P,const(n)))
pairs.extend((('акцент на основной поверхности',A,const('BASE')),
              ('акцент на панели',A,const('SURFACE')),
              ('управление историей поверх белого фото',P,blend(const('STORY_CONTROL'),0xffffffff)),
              ('управление историей поверх черного фото',P,blend(const('STORY_CONTROL'),0xff000000))))
pairs.extend((('Контакты: основной текст',P,const('BASE')),
              ('Контакты: время статуса',S,const('BASE')),
              ('Интерфейс: выбранный вариант',P,const('PINNED')),
              ('Интерфейс: пояснение',S,const('SURFACE')),
              ('Облако: поиск и подсказка',S,const('SURFACE')),
              ('Облако: иконка карточки',A,const('PINNED'))))
min_r=min(ratio(a,b) for _,a,b in pairs)
for label,a,b in pairs:
    r=ratio(a,b)
    print(f'{r:5.2f}:1  {label}')
    assert r>=4.5,(label,r)
dialogs=code('DialogsActivity.java')
tabs=code('MainTabsActivity.java')
assert 'POLYGON_CATEGORY_FIRST' in dialogs and 'selectPolygonCategory(id - POLYGON_CATEGORY_FIRST)' in dialogs
assert 'polygonCategories' not in dialogs and 'classicHome() || isPolygonHome() ? 0' in dialogs
assert 'TP_PolygonHomeSubtitle' in dialogs and 'TP_PolygonPeople' in skin
assert 'new SettingsActivity(args)' in tabs and 'new ProfileActivity(profileArgs)' in code('SettingsActivity.java')
assert 'new TelePremiumCloudActivity(currentAccount)' in tabs
assert 'polygonPresentation(savedTheme)' in code('TelePremiumCloudActivity.java')
assert 'search.setCompoundDrawableTintList' in code('TelePremiumCloudActivity.java')
assert 'new RecyclerListView(context, resourceProvider == PolygonDesign.PROVIDER' in code('ContactsActivity.java')
assert 'new UserCell(mContext, 58, 1, false, themed)' in code('Adapters/ContactsAdapter.java')
assert 'if (!polygonShell && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)' in tabs
assert 'if (classicDrawer != null || polygonShell)' in tabs
assert '? 150L : 320L' in code('ViewPagerActivity.java')
assert 'polygon ? PolygonDesign.centerTitle()' in code('SettingsActivity.java')
assert 'if (!polygon) {\n            items.add(UItem.asHeader(getString(R.string.SettingsHelp)))' in code('SettingsActivity.java')
assert 'if (!polygon) cell.setBackground(Theme.getSelectorDrawable(true));' in code('TelePremiumInterfaceModeActivity.java')
assert 'PolygonWordmark' in code('Stories/DialogStoriesCell.java') and 'polygonStoryControl()' in code('Stories/PeerStoriesView.java')
assert 'getResourceProvider() != null' in skin and 'isPolygon()' in skin
assert 'PolygonDesign.installFor(this)' in code('ActionBar/BaseFragment.java')
ru=json.loads((p/'assets/telepremium/strings_ru.json').read_text())
assert ru['TP_PolygonPeople']=='Люди' and ru['TP_PolygonHomeSubtitle']=='Сообщения'
print(f'PASS {len(pairs)} contrast pairs (minimum {min_r:.2f}:1); brand, filters, settings/profile, stories and isolation')
