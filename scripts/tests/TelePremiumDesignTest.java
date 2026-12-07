import org.telegram.messenger.telepremium.TelePremiumDesign;

public class TelePremiumDesignTest {
    private static int checked;
    private static void expect(String stored, boolean legacy, TelePremiumDesign expected) {
        TelePremiumDesign actual = TelePremiumDesign.resolve(stored, legacy);
        if (actual != expected) throw new AssertionError(stored + " / " + legacy + " resolved as " + actual);
        checked++;
    }
    public static void main(String[] args) {
        expect(null, true, TelePremiumDesign.CLASSIC);
        expect(null, false, TelePremiumDesign.MODERN);
        expect("future-or-invalid", true, TelePremiumDesign.CLASSIC);
        expect("future-or-invalid", false, TelePremiumDesign.MODERN);
        for (TelePremiumDesign design : TelePremiumDesign.values()) {
            expect(design.key, true, design);
            expect(design.key, false, design);
        }
        System.out.println("PASS: " + checked + " stored design / legacy preference cases");
    }
}
