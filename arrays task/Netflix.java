class Netflix
{
	public static void main(String args[])
	{
		String appName = "Netflix";

		String languages[] = {
			"English",
			"Hindi",
			"Telugu",
			"Tamil",
			"Kannada",
			"Malayalam"
		};

		String tamilMovies[] = {
			"Vikram","Jailer","Master","Leo","Enthiran",
			"2.0","Kaithi","Soorarai Pottru","Jai Bhim","Asuran",
			"Thuppakki","Ghajini Tamil","Anniyan","Baasha","Sivaji",
			"Vada Chennai","Karnan","Mersal","Bigil","Theri",
			"Viswasam","Petta","Ponniyin Selvan","Kaala","Kabali",
			"Thalaivaa","Ayan","Singam","Saamy","Indian"
		};

		String kannadaMovies[] = {
			"KGF","Kantara","Charlie 777","Ugramm","Mungaru Male",
			"Raajakumara","Yuvarathnaa","James","Tagaru","Birbal",
			"Dia","Love Mocktail","RangiTaranga","Kirik Party","Mr and Mrs Ramachari",
			"Auto Raja","Aptamitra","Navagraha","Gaalipata","Bell Bottom",
			"Lucia","Avane Srimannarayana","Pogaru","Jogi","U Turn Kannada",
			"Shivaji Surathkal","Kavacha","Ayogya","Sarkari Hi Pra Shaale","Kendasampige"
		};

		String malayalamMovies[] = {
			"Drishyam","Lucifer","Bangalore Days","Premam","Kumbalangi Nights",
			"Charlie","Pulimurugan","Ayyappanum Koshiyum","Joji","Kurup",
			"Maheshinte Prathikaaram","Minnal Murali","Take Off","Uyare","Jallikattu",
			"Virus","Big B","Narasimham","Thanmatra","Manichitrathazhu",
			"Devasuram","Chotta Mumbai","Ustad Hotel","Ravanaprabhu","Odiyan",
			"Android Kunjappan","Neelakasham Pachakadal","Traffic","Jacobinte Swargarajyam","Home"
		};

		System.out.println("App name is " + appName);

		System.out.println("Available Languages:");
		System.out.println(
			languages[0]+"\n"+languages[1]+"\n"+languages[2]+"\n"+
			languages[3]+"\n"+languages[4]+"\n"+languages[5]+"\n"
		);

		System.out.println("Tamil Movies:");
		System.out.println(
			tamilMovies[0]+"\n"+tamilMovies[1]+"\n"+tamilMovies[2]+"\n"+tamilMovies[3]+"\n"+tamilMovies[4]+"\n"+
			tamilMovies[5]+"\n"+tamilMovies[6]+"\n"+tamilMovies[7]+"\n"+tamilMovies[8]+"\n"+tamilMovies[9]+"\n"+
			tamilMovies[10]+"\n"+tamilMovies[11]+"\n"+tamilMovies[12]+"\n"+tamilMovies[13]+"\n"+tamilMovies[14]+"\n"+
			tamilMovies[15]+"\n"+tamilMovies[16]+"\n"+tamilMovies[17]+"\n"+tamilMovies[18]+"\n"+tamilMovies[19]+"\n"+
			tamilMovies[20]+"\n"+tamilMovies[21]+"\n"+tamilMovies[22]+"\n"+tamilMovies[23]+"\n"+tamilMovies[24]+"\n"+
			tamilMovies[25]+"\n"+tamilMovies[26]+"\n"+tamilMovies[27]+"\n"+tamilMovies[28]+"\n"+tamilMovies[29]
		);

		System.out.println("Kannada Movies:");
		System.out.println(
			kannadaMovies[0]+"\n"+kannadaMovies[1]+"\n"+kannadaMovies[2]+"\n"+kannadaMovies[3]+"\n"+kannadaMovies[4]+"\n"+
			kannadaMovies[5]+"\n"+kannadaMovies[6]+"\n"+kannadaMovies[7]+"\n"+kannadaMovies[8]+"\n"+kannadaMovies[9]+"\n"+
			kannadaMovies[10]+"\n"+kannadaMovies[11]+"\n"+kannadaMovies[12]+"\n"+kannadaMovies[13]+"\n"+kannadaMovies[14]+"\n"+
			kannadaMovies[15]+"\n"+kannadaMovies[16]+"\n"+kannadaMovies[17]+"\n"+kannadaMovies[18]+"\n"+kannadaMovies[19]+"\n"+
			kannadaMovies[20]+"\n"+kannadaMovies[21]+"\n"+kannadaMovies[22]+"\n"+kannadaMovies[23]+"\n"+kannadaMovies[24]+"\n"+
			kannadaMovies[25]+"\n"+kannadaMovies[26]+"\n"+kannadaMovies[27]+"\n"+kannadaMovies[28]+"\n"+kannadaMovies[29]
		);

		System.out.println("Malayalam Movies:");
		System.out.println(
			malayalamMovies[0]+"\n"+malayalamMovies[1]+"\n"+malayalamMovies[2]+"\n"+malayalamMovies[3]+"\n"+malayalamMovies[4]+"\n"+
			malayalamMovies[5]+"\n"+malayalamMovies[6]+"\n"+malayalamMovies[7]+"\n"+malayalamMovies[8]+"\n"+malayalamMovies[9]+"\n"+
			malayalamMovies[10]+"\n"+malayalamMovies[11]+"\n"+malayalamMovies[12]+"\n"+malayalamMovies[13]+"\n"+malayalamMovies[14]+"\n"+
			malayalamMovies[15]+"\n"+malayalamMovies[16]+"\n"+malayalamMovies[17]+"\n"+malayalamMovies[18]+"\n"+malayalamMovies[19]+"\n"+
			malayalamMovies[20]+"\n"+malayalamMovies[21]+"\n"+malayalamMovies[22]+"\n"+malayalamMovies[23]+"\n"+malayalamMovies[24]+"\n"+
			malayalamMovies[25]+"\n"+malayalamMovies[26]+"\n"+malayalamMovies[27]+"\n"+malayalamMovies[28]+"\n"+malayalamMovies[29]
		);
	}
}
