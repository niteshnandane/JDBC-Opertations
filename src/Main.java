import java.sql.*;
public class Main {

    private static final String url="jdbc:mysql://localhost:3306/mydb";

    private static final String username="root";

    private static final String password="2000@singot";

    public static void main(String[] args) {
      try {
          Class.forName("com.mysql.cj.jdbc.Driver");
      }
      catch (ClassNotFoundException e) {
          System.out.println(e.getMessage());
      }
try {
    Connection connection = DriverManager.getConnection(url, username, password);
    Statement statement=connection.createStatement();


    // code for fatch data

/*

    String query="select *from students";
    ResultSet resultSet=statement.executeQuery(query);

    while(resultSet.next()){
        int id=resultSet.getInt("id");
        String name=resultSet.getString("name");
        int age=resultSet.getInt("age");
        double marks=resultSet.getDouble("marks");

        System.out.println("Id :" + " " +id);
        System.out.println("NMAE:" + " " +name);
        System.out.println("Age" + " " +age);
        System.out.println("Marks" + " " +marks);
 }

*/



 //inset the date

/*

    String query= String.format("insert into students(name,age,marks) values('%s' , %o , %f) ","nitesh",21,70.4);
     int rowsAffected= statement.executeUpdate(query);
      if(rowsAffected>0){
          System.out.println("insertign row succefully");
      }
      else {
          System.out.println("not insert rows");
      }
*/


    //update data

/*
  String query=String.format("update students set marks=%f where id=%d", 80.6,2);
  int Update= statement.executeUpdate(query);
  if(Update>0){
      System.out.println("update succefully");
  }
  else{
      System.out.println(" not update");
  }

*/

    //delete record from database

 /*
    String query=String.format("delete from students where id=2");
    int Delete= statement.executeUpdate(query);
    if(Delete>0){
        System.out.println("delete succefully");
    }
    else{
        System.out.println(" not delete");
    }
*/

    //insert data

/*
    String query=String.format("insert into students(name,age,marks) values(?,?,?)");
    PreparedStatement preparedStatement=connection.prepareStatement(query);
    preparedStatement.setString(1,"reshabh");
    preparedStatement.setInt(2,22);
    preparedStatement.setDouble(3,79.89);

    int Insert=preparedStatement.executeUpdate();
    if(Insert>0){
        System.out.println("insert succefully");
    }
    else{
        System.out.println(" not not insert");
    }

*/

    // retrive data

    String query="select marks from students where  id=?";
    PreparedStatement preparedStatement=connection.prepareStatement(query);
    preparedStatement.setInt(1,1);
    ResultSet resultSet=preparedStatement.executeQuery();
    if(resultSet.next()){
     double marks=resultSet.getDouble("Marks");
        System.out.println("Marks:"+" " +marks);
    }


    }
catch(SQLException e){
    System.out.println(e.getMessage());

 }
    }
}