package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] memberships = new Membership[4];

        memberships[0] = new BasicMembership("Asha", 3);
        memberships[1] = new BasicMembership("Ravi");
        memberships[2] = new PremiumMembership("Meera", 6);
        memberships[3] = new PremiumMembership("Karan", 12);

        for (Membership m : memberships) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Membership member;

        member = memberships[2];
        handleFreeze(member, 20);

        member = memberships[2];
        handleFreeze(member, 15);

        member = memberships[3];
        handleFreeze(member, 30);

        member = memberships[0];
        handleFreeze(member, 10);

        double total = 0;

        for (Membership m : memberships) {
            total += m.totalFee();
        }

        System.out.println("Memberships created: "
                + Membership.getCreated());

        System.out.printf("Total fees: Rs. %.2f%n", total);
    }

    private static void handleFreeze(Membership m, int days) {
        if (m instanceof Freezable) {
            try {
                ((Freezable) m).freeze(days);
                System.out.println(
                    m.getName() + ": frozen " + days + " day(s)"
                );
            } catch (FreezeLimitException e) {
                System.out.println(
                    m.getName() + ": " + e.getMessage()
                );
            }
        } else {
            System.out.println(
                m.getName() + ": freezing not available for "
                + m.type()
            );
        }
    }
}
