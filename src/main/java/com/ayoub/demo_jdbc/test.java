
package com.ayoub.demo_jdbc;


import java.sql.Connection;

public class test {
    public static void main(String[] args) {
        Connection cn = connexion.getCn();

        if (cn != null) {
            System.out.println("✅ Connexion réussie à la base DemoJDBC !");
        } else {
            System.out.println("❌ Connexion échouée !");
        }
    }
}