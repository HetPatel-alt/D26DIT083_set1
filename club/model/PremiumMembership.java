package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private int frozenDays = 0;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        super(name);
    }

    public String type() {
        return "PREMIUM";
    }

    protected double monthlyFee() {
        return 2500;
    }

    public double totalFee() {
        double total = super.totalFee();

        if (getMonths() >= 6) {
            total = total - (total * 0.10);
        }

        return total;
    }

    public void freeze(int days) throws FreezeLimitException {
        int daysLeft = MAX_FREEZE_DAYS - frozenDays;

        if (days < 1 || frozenDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                    "Freeze limit exceeded: only " + daysLeft + " day(s) left");
        }

        frozenDays = frozenDays + days;
    }

    public int getFrozenDays() {
        return frozenDays;
    }
}
