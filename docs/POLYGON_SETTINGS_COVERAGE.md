# Polygon settings verification map

Only the Polygon shell is redesigned. The settings entry screen uses three compact sections, a fixed opaque header outside the list, preserved route identifiers, and expanding row heights for accessibility text. The Account page renders its existing rows as grouped sections. Cloud storage, account/session operations, settings values and the Classic and Modern shells are not changed by this settings layout.

| Entry | Screens and states to exercise |
|---|---|
| My profile / Account | Profile overview, username, phone, bio, QR and photo actions; check normal and disabled controls. |
| Privacy and security | Last seen, calls, groups and exceptions; passkeys / two-step verification; deletion-period picker. |
| Devices | Device list, current-session badge, session details, termination confirmation, and empty list. |
| Chat settings | Themes and previews, wallpapers, font size, animations, emoji and sticker settings. |
| Notifications | Global toggles, custom chat exceptions, sound and vibration pickers; disabled and selected states. |
| Data and storage | Cache, automatic download profiles, save-to-gallery settings, proxy settings and quick replies. |
| Folders | Folder list, create/edit form, include/exclude selectors, recommended and empty states. |
| Energy saving | Battery threshold, disabled options, toggle and slider contrast. |
| Language | Search, selected and unselected rows, restrictions, alternate script and RTL. |
| Polygon Center | Appearance and interface mode, accounts, cloud, networks, downloads, and nested settings. |

For visual verification, run with an underlying light theme and dark theme, Russian and English, 100% and enlarged system font, and Android status/navigation bars visible. Inspect opaque headers, headings, text and icons, separators, input hints, toggles, and context menus. Repeat the main actions in Classic and Modern to check shell isolation. This table records code-audit destinations and a device test recipe, not device test results.
