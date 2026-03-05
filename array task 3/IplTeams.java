class IplTeams {

    public static void main(String[] args) {

        System.out.println("IPL AVAILABLE TEAMS");

        String teams[] = {
            "Royal Challengers Bangalore",
            "Lucknow Super Giants",
            "Chennai Super Kings",
            "Mumbai Indians",
            "Kolkata Knight Riders",
            "Rajasthan Royals",
            "Sunrisers Hyderabad",
            "Delhi Capitals",
            "Punjab Kings",
            "Gujarat Titans"
        };

        System.out.println("\nIPL Teams List");

        for(String team : teams) {
            System.out.println(team);
        }

        System.out.println("\nEND OF IPL TEAMS LIST");
    }
}
