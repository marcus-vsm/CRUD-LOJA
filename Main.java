import entities.DataBaseConnection;
import entities.Produtos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        List <Produtos> produtos = new ArrayList<>();
        try {
            Connection connection = DataBaseConnection.getInstance().connection();
            PreparedStatement pstm = connection.prepareStatement("SELECT * FROM produtos");
            ResultSet resultSet = pstm.executeQuery();
            while (resultSet.next()){
                String model = resultSet.getString("model");
                String brand = resultSet.getString("brand");
                produtos.add(new Produtos(model, brand));
            }
        } catch (SQLException ex){
            ex.printStackTrace();
        }
        produtos.forEach(produtos1 -> System.out.println(produtos1.getBrand()));
        sc.close();
    }
}