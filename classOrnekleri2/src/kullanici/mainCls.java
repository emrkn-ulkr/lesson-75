package kullanici;

import java.util.Scanner;
import kullanici.personelCls;

public class mainCls {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

//public personelC(int no, String isim, String soyİsim, int tecrube, double maas)
		System.out.println("Kullanıcı No:");
		int kno = scanner.nextInt();
		scanner.nextLine();

		System.out.println("Kullanıcı İsmi:");
		String kisim = scanner.nextLine();

		System.out.println("Kullanıcı Soyisim:");
		String ksoyisim = scanner.nextLine();

		System.out.println("Kullanıcı Kaç Yıl Tecrübeli:");
		int ktecrube = scanner.nextInt();
		scanner.nextLine();

		System.out.println("Kullanıcı Maaş:");
		double kmaas = scanner.nextDouble();
		scanner.nextLine();
		personelCls perso = new personelCls(kno, kisim, ksoyisim, ktecrube, kmaas);
		String islemler = "1-Kullanıcı Bilgilerini Göster\n" + "2-Zam Yap\n" + "3-Format at";
		System.out.println("Lütfen Yapmak İstediğiniz İşlemi Seçiniz");
		System.out.println(islemler);
		int secim = scanner.nextInt();
		scanner.nextLine();

		switch (secim) {
		case 1:
			System.out.println("Kullanıcı Bilgileri Yükleniyor:");
			perso.bilgiGoster();
			break;
		case 2:
			System.out.println("Zam Yapmak İstediğiniz Miktari Yazınız:");
			int zamMiktari = scanner.nextInt();
			scanner.nextLine();
			perso.zamYap(zamMiktari);
			break;

		case 3:
			System.out.println("Format İçin İsletim Sisteminizi Yazınız:");
			String islemSistemi = scanner.nextLine();
			System.out.println("Formatı Kim Atsın:");
			String formatiAtacakKisi = scanner.nextLine();
			perso.format(islemSistemi, formatiAtacakKisi);
			break;
		default:
			System.out.println("Lütfen Bir İşlem Rakamı Seçiniz");
		}

	}
}
