class Netflix {

    public static void main(String[] args) {

        System.out.println("NETFLIX AVAILABLE MOVIES");

        String kannadaMovies[] = {
            "Devil", "Karnti", "Robert", "Kateera", "Mark", "Max",
            "Salaga", "Just Married", "Haiyagriva", "Seetha Payana",
            "Landlord", "Gathavaibhava", "Su from So", "Kantara",
            "KGF", "KGF Chapter One", "Vaamana", "FortyFive",
            "Ekka", "Maahadeva", "Brat", "Vritta", "Surya",
            "Simha", "Orange", "Mugulunage", "Kushi",
            "Ninety Nine", "Love Mocktail", "Surya Duplicate"
        };

        System.out.println("\nKannada Movies");
        for (String movie : kannadaMovies) {
            System.out.println(movie);
        }

        String englishMovies[] = {
            "Titanic", "Gladiator", "Jurassic Park", "The Shawshank Redemption",
            "The Godfather", "The Dark Knight", "Inception", "Forrest Gump",
            "The Matrix", "Fight Club", "Interstellar",
            "The Fellowship of the Ring", "The Two Towers",
            "The Return of the King", "The Silence of the Lambs",
            "Pulp Fiction", "The Avengers", "The Lion King",
            "Lion King 2", "Back to the Future", "Star Wars",
            "Avatar", "The Departed", "Mad Max", "The Prestige",
            "Braveheart", "The Green Mile", "Eternal Sunshine",
            "La La Land", "The Social Network"
        };

        System.out.println("\nEnglish Movies");
        for (String movie : englishMovies) {
            System.out.println(movie);
        }

        String teluguMovies[] = {
            "RRR", "Baahubali", "Pushpa", "Salaar", "Kalki", "AD",
            "Arjun Reddy", "Ala Vaikunthapurramuloo", "Rangasthalam",
            "Magadheera", "Jersey", "Srimanthudu", "Pokiri",
            "Maharshi", "Bharat Ane Nenu", "Sye", "Temper",
            "Chatrapathi", "Athadu", "Dookudu",
            "Janatha Garage", "Fidaa", "Geetha Govindam",
            "Khaidi No150", "Gabbar Singh", "Oopiri",
            "Businessman", "Leader", "Adhurs", "Mirchi"
        };

        System.out.println("\nTelugu Movies");
        for (String movie : teluguMovies) {
            System.out.println(movie);
        }

        String hindiMovies[] = {
            "Dangal", "3 Idiots", "PK", "Bajrangi Bhaijaan",
            "Pathaan", "Jawan", "Gadar 2", "Sholay", "DDLJ", "K3G",
            "Chennai Express", "Sultan", "Tiger Zinda Hai",
            "War", "Sanju", "Andhadhun", "Drishyam",
            "ZNMD", "YJHD", "Barfi", "Queen",
            "Taare Zameen Par", "Bhool Bhulaiyaa",
            "Don", "Krrish", "Ra One",
            "Tanu Weds Manu", "Golmaal",
            "Kick", "Ek Tha Tiger"
        };

        System.out.println("\nHindi Movies");
        for (String movie : hindiMovies) {
            System.out.println(movie);
        }

        String tamilMovies[] = {
            "Vikram", "Leo", "Jailer", "Master", "Enthiran",
            "Sivaji", "Baasha", "Theri", "Bigil", "Mersal",
            "Kaithi", "PS1", "PS2", "Viswasam", "Petta",
            "Asuran", "Soorarai", "NinetySix", "Anniyan",
            "Ghajini", "Thuppakki", "Kaththi", "Darbar",
            "Beast", "Varisu", "Love Today",
            "Don", "Kanchana", "Vada Chennai", "Jai Bhim"
        };

        System.out.println("\nTamil Movies");
        for (String movie : tamilMovies) {
            System.out.println(movie);
        }

        String malayalamMovies[] = {
            "Drishyam", "Drishyam 2", "Premam", "Lucifer",
            "Pulimurugan", "Minnal Murali", "Year 2018",
            "Bangalore Days", "Kumbalangi Nights",
            "Manichitrathazhu", "Spadikam", "Charlie",
            "Ustad Hotel", "Great Indian Kitchen",
            "Jana Gana Mana", "Kurup", "Ayyappanum",
            "Thanneer Mathan", "Android Kunjappan",
            "Malik", "Take Off", "Neram",
            "Iyobinte", "Classmates", "CID Moosa",
            "Oppam", "Traffic", "Hridayam",
            "Joji", "Rorschach"
        };

        System.out.println("\nMalayalam Movies");
        for (String movie : malayalamMovies) {
            System.out.println(movie);
        }

        System.out.println("\nEND OF LIST");
    }
}
