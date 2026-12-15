package aiwa.controller;

import java.util.ArrayList;
import java.util.Scanner;

import aiwa.entity.Billionar;
import aiwa.model.BillionarModel;
import aiwa.view.BillionarView;

public class BillionarController {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		Scanner scanStr = new Scanner(System.in);

		BillionarModel bm = new BillionarModel();
		BillionarView bv = new BillionarView();

		bv.showHome();

		System.out.println("**** Billionaries System ****");
		//System.out.println("****Menu****");
		System.out.println("*****商品検索*****");

		while (true) {

			System.out.println("1.一覧 \n2.詳細 \n3.country検索 \n4.age検索 \n0.終了");

			int menu = scan.nextInt();
			if (menu == 1) {

				ArrayList<Billionar> billionaries = bm.findAll();
				bv.showList(billionaries);

			} else if (menu == 2) {
				System.out.println("billionriesIDを入力してください");
				int id = scan.nextInt();
				Billionar b = bm.findById(id);
				bv.showDetail(b);

			} else if (menu == 3) {
				System.out.println("countryを入力してください");
				String word = scanStr.nextLine();
				ArrayList<Billionar> billionaries = bm.findbycountry(word);
				bv.showList(billionaries);

			} else if (menu == 4) {
				System.out.println("age最小を入力してください。");
				int min = scan.nextInt();
				System.out.println("age最大を入力してください。");
				int max = scan.nextInt();
				ArrayList<Billionar> billionaries = bm.findbyage(min, max);
				bv.showList(billionaries);

			} else if (menu == 0) {
				System.out.println("終了します");
				break;
			}
		}
	}
}
