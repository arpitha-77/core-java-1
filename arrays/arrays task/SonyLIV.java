class SonyLIV
{
	public static void main(String args[])
	{
		String appName = "SonyLIV";

		String languages[] = {
			"English",
			"Hindi",
			"Telugu",
			"Tamil",
			"Kannada",
			"Malayalam"
		};

		String englishShows[] = {
			"Breaking Bad","The Boys","The Office","Friends","Suits",
			"Game of Thrones","House of the Dragon","Stranger Things","The Crown","Peaky Blinders",
			"Money Heist","Dark","Lupin","Sherlock","Vikings",
			"The Witcher","Narcos","Dexter","Prison Break","The Flash",
			"Arrow","Supergirl","Gotham","The Walking Dead","Westworld",
			"Black Mirror","Lost","The Big Bang Theory","How I Met Your Mother","The Simpsons"
		};

		String hindiShows[] = {
			"Scam 1992","Rocket Boys","The Family Man","Sacred Games","Paatal Lok",
			"Mirzapur","Aspirants","Kota Factory","Panchayat","Gullak",
			"Delhi Crime","Made in Heaven","Breathe","Criminal Justice","The Night Manager",
			"Special OPS","Inside Edge","Bandish Bandits","Hostages","Rudra",
			"Broken But Beautiful","Bose Dead or Alive","Mumbai Diaries","Asur","She"
		};

		System.out.println("App name is " + appName);

		System.out.println("Available Languages:");
		System.out.println(
			languages[0]+"\n"+languages[1]+"\n"+languages[2]+"\n"+
			languages[3]+"\n"+languages[4]+"\n"+languages[5]
		);

		System.out.println("\nEnglish Shows:");
		System.out.println(
			englishShows[0]+"\n"+englishShows[1]+"\n"+englishShows[2]+"\n"+englishShows[3]+"\n"+englishShows[4]+"\n"+
			englishShows[5]+"\n"+englishShows[6]+"\n"+englishShows[7]+"\n"+englishShows[8]+"\n"+englishShows[9]+"\n"+
			englishShows[10]+"\n"+englishShows[11]+"\n"+englishShows[12]+"\n"+englishShows[13]+"\n"+englishShows[14]+"\n"+
			englishShows[15]+"\n"+englishShows[16]+"\n"+englishShows[17]+"\n"+englishShows[18]+"\n"+englishShows[19]+"\n"+
			englishShows[20]+"\n"+englishShows[21]+"\n"+englishShows[22]+"\n"+englishShows[23]+"\n"+englishShows[24]+"\n"+
			englishShows[25]+"\n"+englishShows[26]+"\n"+englishShows[27]+"\n"+englishShows[28]+"\n"+englishShows[29]
		);

		System.out.println("\nHindi Shows:");
		System.out.println(
			hindiShows[0]+"\n"+hindiShows[1]+"\n"+hindiShows[2]+"\n"+hindiShows[3]+"\n"+hindiShows[4]+"\n"+
			hindiShows[5]+"\n"+hindiShows[6]+"\n"+hindiShows[7]+"\n"+hindiShows[8]+"\n"+hindiShows[9]+"\n"+
			hindiShows[10]+"\n"+hindiShows[11]+"\n"+hindiShows[12]+"\n"+hindiShows[13]+"\n"+hindiShows[14]+"\n"+
			hindiShows[15]+"\n"+hindiShows[16]+"\n"+hindiShows[17]+"\n"+hindiShows[18]+"\n"+hindiShows[19]+"\n"+
			hindiShows[20]+"\n"+hindiShows[21]+"\n"+hindiShows[22]+"\n"+hindiShows[23]+"\n"+hindiShows[24]
		);
	}
}
