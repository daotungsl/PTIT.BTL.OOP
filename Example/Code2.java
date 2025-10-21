import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class PreparedStatementExample {
	private static String DB_URL = "jdbc:mysql://localhost:3306/test";
	private static String USER_NAME = "root";
	private static String PASSWORD = "Mysql.123456789";

	public static void main(String args[]) {
		try {
			Connection connect = getConnection(DB_URL, USER_NAME, PASSWORD);
			StringBuffer sql = new StringBuffer();
			Scanner scanner = new Scanner(System.in);
			int Diem = scanner.nextInt();
			String tenMH = scanner.nextLine();
			tenMH = scanner.nextLine();
			String GV = scanner.nextLine();

			sql.append("SELECT  student.ID, student.ten, student.dia_chi,\r\n" + " diem.diem\r\n"
					+ "		\r\n" + "FROM STUDENT,\r\n" + "	MONHOC,\r\n" + "DIEM\r\n"
					+ "WHERE  diem.ID = student.ID\r\n" + " AND monhoc.MAMH = diem.MAMH\r\n" + "\r\n");
			sql.append(" AND diem.diem > ?");
			
			if (!tenMH.equals("")) {
				sql.append(" AND monhoc.TENMH = ?");
				 
			}
			if (!GV.equals("")) {
				sql.append(" AND monhoc.GV = ?");
			}
			
			PreparedStatement preparedStatement = connect.prepareStatement(sql.toString());
			
			int dem = 1;
			preparedStatement.setInt(dem, Diem);
			dem++;
			if (!tenMH.equals("") ) {
				preparedStatement.setString(dem, tenMH);
				dem++;
			}
			
			if(!GV.equals("")) {
				preparedStatement.setString(dem, GV);
				dem++;
			}
             
             
			ResultSet rset = preparedStatement.executeQuery();
			while (rset.next()) {
				Integer ID = rset.getInt("ID");
				String ten = rset.getString("ten");
				String dia_chi = rset.getString("dia_chi");
				Integer diem = rset.getInt("diem");
				System.out.println(ID + " \t " + ten + " \t " + dia_chi + " \t " + diem);
			}
			connect.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}

	public static Connection getConnection(String dbURL, String userName, String password) {
		Connection connect = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			connect = DriverManager.getConnection(dbURL, userName, password);
			System.out.println("connect successfully!");
		} catch (Exception ex) {
			System.out.println("connect failure!");
			ex.printStackTrace();
		}
		return connect;
	}
}