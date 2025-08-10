package top.meethigher.transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.concurrent.locks.LockSupport;

public class App {


    public static Connection getConnection(String jdbcUrl, String username, String password) throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(jdbcUrl, username, password);
    }

    public static void main(String[] args) throws Exception {
        Connection conn1 = getConnection("jdbc:postgresql://10.0.0.20:5432/first", "postgres", "postgres");
        Connection conn2 = getConnection("jdbc:postgresql://10.0.0.20:5432/second", "postgres", "postgres");


        conn1.setAutoCommit(false);
        conn2.setAutoCommit(false);

        Statement stat1 = conn1.createStatement();
        Statement stat2 = conn2.createStatement();
        stat1.execute("create table conn(id varchar)");
        stat2.execute("create table conn(id varchar)");

        // jdbc的事务，是针对单个Connection。如果需要复杂的事务，比如分布式，需要自己维护多个Connection的事务
        conn1.commit();
        conn2.commit();

        // conn1.rollback();
        // conn2.rollback();


        LockSupport.park();
    }
}
