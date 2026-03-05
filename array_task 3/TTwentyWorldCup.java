class TTwentyWorldCup {

    public static void main(String[] args) {

        // Group A
        String groupA[] = {
            "IND","USA","PAK","NED","NAM(E)"
        };

        // Group B
        String groupB[] = {
            "SL(Q)","ZIM","AUS","IRE","OMAN(E)"
        };

        // Group C
        String groupC[] = {
            "WI(Q)","ENG(Q)","SCO(E)","ITA(E)","NEP(E)"
        };

        // Group D
        String groupD[] = {
            "RSA(Q)","NZ","AFG","UAE","CAN"
        };

        System.out.println("======= T20 WORLD CUP GROUPS =======");

        System.out.println("\nGroup A Teams");
        for(String team : groupA) {
            System.out.println(team);
        }

        System.out.println("\nGroup B Teams");
        for(String team : groupB) {
            System.out.println(team);
        }

        System.out.println("\nGroup C Teams");
        for(String team : groupC) {
            System.out.println(team);
        }

        System.out.println("\nGroup D Teams");
        for(String team : groupD) {
            System.out.println(team);
        }

        System.out.println("\nEND OF T20 WORLD CUP GROUPS");
    }
}
