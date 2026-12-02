package JDBC;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.sql.*;


public class testJDBC {
    private static final String URL = "jdbc:postgresql://shawarma.threadqa.ru:5433/shawarma_db";
    private static final String USER = "shawarma_reader";
    private static final String PASSWORD = "shawara_cucumber_nadzor";

    @Test
    public void testJDBC() throws Exception{
        long idBase = OrderApi.createOrder(OrderApi.login());
        try(Connection conn = DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement statement = conn.prepareStatement(
                    "SELECT id,name,price FROM recipes Order by price desc")){
//            statement.setLong(1,idBase);

        try (ResultSet rs = statement.executeQuery()) {
            Assertions.assertTrue(rs.next());
            Assertions.assertEquals(rs.getInt("price"),999);
            Assertions.assertEquals(rs.getString("name"),"CUCUMBER BOSS XXL");
        }

        }
    }
}
