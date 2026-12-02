package club.app;

import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {

    public static void main(String[] args) {
        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (int i = 0; i < members.length; i++) {
            System.out.println("Created: " + members[i].receipt());
        }

        try {
            BasicMembership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Main desk = new Main();
        desk.freezeMember(members, "Meera", 20);
        desk.freezeMember(members, "Meera", 15);
        desk.freezeMember(members, "Karan", 30);
        desk.freezeMember(members, "Asha", 10);

        double total = 0;

        for (int i = 0; i < members.length; i++) {
            total = total + members[i].totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", total);
    }

    public void freezeMember(Membership[] members, String name, int days) {
        for (int i = 0; i < members.length; i++) {
            Membership member = members[i];

            if (member.getName().equals(name)) {
                if (member instanceof Freezable) {
                    Freezable freezable = (Freezable) member;

                    try {
                        freezable.freeze(days);
                        System.out.println(name + ": frozen " + days + " day(s)");
                    } catch (FreezeLimitException e) {
                        System.out.println(name + ": " + e.getMessage());
                    }
                } else {
                    System.out.println(name + ": freezing not available for " + member.type());
                }

                return;
            }
        }
    }
}
