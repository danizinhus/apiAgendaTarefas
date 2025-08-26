package br.com.cotiinformatica.factories;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
	public Connection getConnection() {
		try {

			var host = "jdbc:postgresql://localhost:5435/bd_agendatarefas";
			var user = "postgres";
			var pass = "coti";

			return DriverManager.getConnection(host, user, pass);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
