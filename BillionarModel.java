package aiwa.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import aiwa.entity.Billionar;

public class BillionarModel {

	public ArrayList<Billionar> findbycountry(String word) {

		ArrayList<Billionar> billionaries = new ArrayList<Billionar>();

		try {
			Class.forName("org.sqlite.JDBC");
			Connection conn =
				    DriverManager.getConnection("jdbc:sqlite:dbteamwork03.db");
			String sql = "select * from billionaries where country LIKE ?";
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setString(1, "%" + word + "%");
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {

				Billionar b = new Billionar();
				b.setBillionariesId(rs.getInt("billionariesId"));
				b.setBillionariesName(rs.getString("billionariesName"));
				b.setAge(rs.getInt("age"));
				b.setCountry(rs.getString("country"));
				b.setNetworth(rs.getString("networth"));
				b.setImage(rs.getString("image"));
				b.setDetails(rs.getString("details"));

				billionaries.add(b);
			}

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return billionaries;

	}

	public ArrayList<Billionar> findbyage(int ageMin, int ageMax) {
		ArrayList<Billionar> billionaries = new ArrayList<Billionar>();

		try {
			Class.forName("org.sqlite.JDBC");
			Connection conn = DriverManager.getConnection("jdbc:sqlite:dbteamwork03.db");
			String sql = "select * from billionaries where age>=? and age<=?";
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setInt(1, ageMin);
			stmt.setInt(2, ageMax);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {

				Billionar b = new Billionar();
				b.setBillionariesId(rs.getInt("billionariesId"));
				b.setBillionariesName(rs.getString("billionariesName"));
				b.setAge(rs.getInt("age"));
				b.setCountry(rs.getString("country"));
				b.setNetworth(rs.getString("networth"));
				b.setImage(rs.getString("image"));
				b.setDetails(rs.getString("details"));

				billionaries.add(b);
			}

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return billionaries;

	}

	public Billionar findById(int billionariesId) {

		try {
			Class.forName("org.sqlite.JDBC");
			Connection conn = DriverManager.getConnection("jdbc:sqlite:dbteamwork03.db");
			String sql = "select * from billionaries where billionariesid=?";
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setInt(1, billionariesId);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {

				Billionar b = new Billionar();
				b.setBillionariesId(rs.getInt("billionariesId"));
				b.setBillionariesName(rs.getString("billionariesName"));
				b.setAge(rs.getInt("age"));
				b.setCountry(rs.getString("country"));
				b.setNetworth(rs.getString("networth"));
				b.setImage(rs.getString("image"));
				b.setDetails(rs.getString("details"));

				conn.close();
				return b;
			}

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public ArrayList<Billionar> findAll() {

		ArrayList<Billionar> billionaries = new ArrayList<Billionar>();

		try {

			Class.forName("org.sqlite.JDBC");
			Connection conn = DriverManager.getConnection("jdbc:sqlite:dbteamwork03.db");
			String sql = "select * from billionaries";
			PreparedStatement stmt = conn.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {

				Billionar b = new Billionar();
				b.setBillionariesId(rs.getInt("billionariesid"));
				b.setBillionariesName(rs.getString("billionariesname"));
				b.setAge(rs.getInt("age"));
				b.setCountry(rs.getString("country"));
				//b.setNetworth(rs.getInt("networth"));
				b.setNetworth(rs.getString("networth"));
				b.setImage(rs.getString("image"));
				b.setDetails(rs.getString("details"));

				billionaries.add(b);

			}

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return billionaries;

	}

}
