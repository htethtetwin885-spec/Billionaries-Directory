package aiwa.view;

import java.io.FileWriter;
import java.util.ArrayList;

import aiwa.entity.Billionar;

public class BillionarView {

	public void showHome() {

		try {

			FileWriter fw = new FileWriter("index.html");

			fw.write("<!DOCTYPE html>");
			fw.write("<html>");
			fw.write("<head>");
			fw.write("<meta charset='UTF-8'>");
			fw.write("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
			fw.write("<title>Billionaries Directory</title>");
			fw.write("<link rel='stylesheet' href='style.css'>");
			fw.write("</head>");

			fw.write("<body class='home'>");

			fw.write("<div class='home-card'>");

			fw.write("<div class='home-icon'>💰</div>");

			fw.write("<h1>Billionaries Directory</h1>");

			fw.write("<p class='home-subtitle'>");
			fw.write("世界の億万長者データベース");
			fw.write("</p>");

			fw.write("<p class='home-description'>");
			fw.write("Explore information about the world's billionaires.");
			fw.write("</p>");

			fw.write("<a href='billionariesList.html' class='home-button'>");
			fw.write("View Billionaries →");
			fw.write("</a>");

			fw.write("</div>");

			fw.write("</body>");
			fw.write("</html>");

			fw.close();

			System.out.println("index.html を作成しました");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void showList(ArrayList<Billionar> billionaries) {

		try {

			FileWriter fw = new FileWriter("billionariesList.html");

			fw.write("<!DOCTYPE html>");
			fw.write("<html>");
			fw.write("<head>");
			fw.write("<meta charset='UTF-8'>");
			fw.write("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
			fw.write("<title>Billionaires Directory</title>");
			fw.write("<link rel='stylesheet' href='style.css'>");
			fw.write("</head>");

			fw.write("<body>");

			fw.write("<div class='hero'>");

			fw.write("<div class='hero-icon'>💰</div>");

			fw.write("<div>");
			fw.write("<h1>Billionaries Directory</h1>");
			fw.write("<p>世界の億万長者データベース</p>");
			fw.write("</div>");

			fw.write("</div>");

			fw.write("<table>");

			fw.write("<tr>");
			fw.write("<th>billionariesId</th>");
			fw.write("<th>billionariesName</th>");
			fw.write("<th>Country</th>");
			fw.write("<th>Image</th>");
			fw.write("</tr>");

			for (Billionar b : billionaries) {

				fw.write("<tr>");

				fw.write("<td>");
				fw.write(String.valueOf(b.getBillionariesId()));
				fw.write("</td>");

				fw.write("<td>");
				fw.write(b.getBillionariesName());
				fw.write("</td>");

				fw.write("<td>");
				fw.write(b.getCountry());
				fw.write("</td>");

				fw.write("<td>");

				fw.write("<a href='details/"
						+ b.getBillionariesId()
						+ ".html'>");

				fw.write("<img src='"
						+ b.getImage()
						+ "' style='width:150px; height:150px; object-fit:cover;'>");

				fw.write("</a>");

				fw.write("</td>");

				fw.write("</tr>");

				showDetail(b);
			}

			fw.write("</table>");

			fw.write("</body>");
			fw.write("</html>");

			fw.close();

			System.out.println("billionariesList.html を作成しました");

		} catch (Exception e) {

			e.printStackTrace();

		}
	}

	public void showDetail(Billionar billionaries) {

		try {

			FileWriter fw = new FileWriter("details/" + billionaries.getBillionariesId() + ".html");

			//fw.write("<link rel='stylesheet' href= 'style.css'>");
			// fw.write("<h1><img height ='30px'  src ='../images/images.jpg'>Billionariesリスト</h1>");

			fw.write("<!DOCTYPE html>");
			fw.write("<html>");
			fw.write("<head>");
			fw.write("<meta charset='UTF-8'>");
			fw.write("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
			fw.write("<title>Billionaires Detail</title>");
			fw.write("<link rel='stylesheet' href='../style.css'>");
			fw.write("</head>");
			fw.write("<body>");

			fw.write("<h1>Billionaries詳細</h1>");

			fw.write("<table border='1'>");

			fw.write("<tr>");
			fw.write("<th>BillionariesId</th>");
			fw.write("<td>" + billionaries.getBillionariesId() + "</td>");
			fw.write("</tr>");

			fw.write("<tr>");
			fw.write("<th>BillionariesName</th>");
			fw.write("<td>" + billionaries.getBillionariesName() + "</td>");
			fw.write("</tr>");

			//fw.write("<tr>");
			//fw.write("<th>Age</th>");
			//fw.write("<td>" + billionaries.getAge() + "</td>");
			//fw.write("</tr>");

			fw.write("<tr>");
			fw.write("<th>Country</th>");
			fw.write("<td>" + billionaries.getCountry() + "</td>");
			fw.write("</tr>");

			fw.write("<tr>");
			fw.write("<th>Networth</th>");
			fw.write("<td>" + billionaries.getNetworth() + "</td>");
			fw.write("</tr>");

			fw.write("<tr>");
			fw.write("<th>Image</th>");
			//fw.write("<td><img height='100px' src ='" + billionaries.getImage() + "'></img></td>");
			fw.write("<td><img src='" + billionaries.getImage()
					+ "' style='width:200px; height:200px; object-fit:cover;'></td>");
			fw.write("</tr>");

			fw.write("<tr>");
			fw.write("<th>Details</th>");
			fw.write("<td>" + billionaries.getDetails() + "</td>");
			fw.write("</tr>");

			fw.write("</table>");

			fw.write("<a href='#' onclick='history.back()'>戻る</a>");

			fw.write("</body>");
			fw.write("</html>");

			fw.close();

			System.out.println(billionaries.getBillionariesId() + ".html を作成しました");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
