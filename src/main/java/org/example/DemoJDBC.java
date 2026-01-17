package org.example;
import java.security.spec.ECField;
import java.sql.*;

public class DemoJDBC {

    private static final String URL =
            "jdbc:mysql://localhost:3306/auth_db_dev";

    private static final String USER = "root";
    private static final String PASSWORD = "Sanjay@098";

    public void fetch(){
        String sql = "SELECT * FROM roles where id="+2;

        try (
                Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {

            System.out.println(rs);

            while (rs.next()) {
                int id = rs.getInt("id");          // column name
                String name = rs.getString("name");


                System.out.println(id + " | " + name + " | " );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
    public void insertIntoRoles(){
        String sql="insert into roles(id,name,createdAt,updatedAt) values(?,?,?,?)";

        try(Connection conn=DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement ps=conn.prepareStatement(sql);
        ){


            int count=0;
           for(int i=20;i<=24;i++){
               ps.setInt(1,i);
               ps.setString(2,"manager"+i);
               ps.setDate(3, Date.valueOf("2026-01-12"));
               ps.setDate(4,Date.valueOf("2026-01-12"));
               ps.executeUpdate(); //we can ps.addBatch();
               count++;
           }


            //int[] rows=ps.executeBatch();

            System.out.println("total rows inserted"+count);

        }
        catch (Exception e){
            System.out.println("exception ");

        }
    }
    public void deleteBasedOntheId(){

        String sql="Delete from roles where id=?";
        try(Connection conn=DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement ps= conn.prepareStatement(sql);

        ){


            ps.setInt(1,1);
            int rows=ps.executeUpdate();
            System.out.println("no of rows deleted"+rows);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void rolesViewFetch(){

        String sql="select * from roles_view where id=?";
        try(Connection conn=DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement ps=conn.prepareStatement(sql);


        )
        {

            ps.setInt(1,2);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                int id=rs.getInt(1);
                String name=rs.getString(2);
                System.out.println(id+ " | " +name+ " | ");
            }
            rs.close();


        }
        catch (Exception e){
            System.out.println(e.getMessage());

        }
    }

    public void updateBasedOnId(){

        String sql="update roles set name=? where id=?";
        try(Connection conn=DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement ps=conn.prepareStatement(sql);

        ){

            ps.setString(1,"admin");
            ps.setInt(2,2);

            int row=ps.executeUpdate();
            System.out.println("rows updated"+row);


        } catch (Exception e) {

        }

    }

    public void storcProcCaller(){
        String sql="CALL sp_customer_details()";

        try(Connection conn=DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();

        ){

            while (rs.next()) {
                int id = rs.getInt("id");          // column name
                String name = rs.getString("name");


                System.out.println(id + " | " + name + " | " );
            }

        }
        catch (Exception e){

        }

    }

}
