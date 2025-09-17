package kullanici;

public class personelCls {

	public int no;
	public String isim;
	public String soyİsim;
	public int tecrube;
	public double maas;

	public personelCls(int no, String isim, String soyİsim, int tecrube, double maas) {
		this.no = no;
		this.isim = isim;
		this.soyİsim = soyİsim;
		this.tecrube = tecrube;
		this.maas = maas;
	}

	// no , isim , soyisim , tecrube , maas , calısan adında bir metot bu
	// parametreleri alacak,
	// bilgi göster adında bir başka metot olustur calısan bilgilerini goster
	// zam yap adında bir metot olustur girilen değeri kadar zam yapsın paramtere
	// olarak , bunları sout ile aktar ve
	// yapılan zamı ve güncel maası göçter metot içinde.
	// format at adında bir baska metot olustur parametre olarak isletim sistemini
	// ve kimin format atacağını al
	// su anda girilen kisi girilen isletim sistemine format atsın yazısı bas

	public void bilgiGoster() {
		System.out.println("*Kullanıcı Bilgileri*");
		System.out.println("Kullanıcı No:" + no);
		System.out.println("Kullanıcı İsim:" + isim);
		System.out.println("Kullanıcı Soyisim:" + soyİsim);
		System.out.println("Kullanıcı Tecrübe:" + tecrube);
		System.out.println("Kullanıcı Maaş:" + maas);
	}

	public double zamYap(double zamtutar) {
		maas += zamtutar;
		System.out.println("Zam Yapılan Miktar:" + zamtutar);
		System.out.println("Maaşın Güncel Durumu:" + maas);
		return maas;
	}

	public void format(String isletimSistemi, String isim) {

		System.out.println(isletimSistemi + "'ne Şu Anda " + isim.substring(0, 1).toUpperCase()
				+ isim.substring(1).toLowerCase() + " Tarafından Format Atılıyor...");
	}

}