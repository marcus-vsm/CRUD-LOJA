import entities.DataBaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        try {
            Connection connection = DataBaseConnection.getInstance().connection();
            connection.prepareStatement(sql:"SELECT * FROM produtos")
        } catch (SQLException ex){
            ex.printStackTrace();
        }
        sc.close();
    }
}