/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gamemodelad;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dam218
 */
public class CRUDOperation {

    private static Connection connection = new DBConnection("juegos", "root", "").MySQLConnection();

    /**
     * Inserta una nueva categoria a la base de datos, utilizando los parámetros
     * insertados como argumentos.
     *
     * @param id
     * @param name
     */
    public static void insertNewCategoria(Integer id, String name) {

        PreparedStatement prepStatement;
        try {
            String insert = "insert into Categoria" + "values {?,?}";
            prepStatement = connection.prepareStatement(insert);
            prepStatement.setInt(1, id);
            prepStatement.setString(2, name);
            prepStatement.executeUpdate();
            System.out.println("Categoria insertada correctamente.");
            prepStatement.close();

        } catch (SQLException ex) {
            Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    /**
     * Inserts a new game into the database using the parameters given as
     * arguments
     *
     * @param id
     * @param name
     * @param pvp
     */
    public static void insertNewJuego(Integer id, String name, BigDecimal pvp) {

        PreparedStatement prepStatement;
        try {
            String insert = "insert into juego" + "(pkjuego,nombre,pvp)" + "values {?,? ,?}";
            prepStatement = connection.prepareStatement(insert);
            prepStatement.setInt(1, id);
            prepStatement.setString(2, name);
            prepStatement.setBigDecimal(3, pvp);
            prepStatement.executeUpdate();
            System.out.println("Juego insertado correctamente.");
            prepStatement.close();

        } catch (SQLException ex) {
            Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    /**
     * Inserts a new player into the database using the parameters given as
     * arguments.
     *
     * @param id
     * @param alias
     */
    public static void insertNewJugador(Integer id, String alias) {

        PreparedStatement prepStatement;
        try {
            String insert = "insert into jugador (pkjuego,alias)" + "values {?,?}";
            prepStatement = connection.prepareStatement(insert);
            prepStatement.setInt(1, id);
            prepStatement.setString(2, alias);
            prepStatement.executeUpdate();
            System.out.println("Jugador insertado correctamente.");
            prepStatement.close();

        } catch (SQLException ex) {
            Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    /**
     * Inserts a new game into the database using the given paremeters as
     * arguments
     *
     * @param id
     * @param date
     * @param puntos
     */
    public static void insertNewPartida(Integer id, String date, Integer puntos) {

        PreparedStatement prepStatement;
        try {
            String insert = "insert into partida (pkpartida,fecha,puntos)" + "values {?,?,?}";
            prepStatement = connection.prepareStatement(insert);
            prepStatement.setInt(1, id);
            prepStatement.setString(2, date);
            prepStatement.setInt(3, puntos);
            prepStatement.executeUpdate();
            System.out.println("Partida insertada correctamente.");
            prepStatement.close();

        } catch (SQLException ex) {
            Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    public static void selectCategoria() {
        try {
            Statement statement = connection.createStatement();
            String sql = "select * from categoria";
            ResultSet rs = statement.executeQuery(sql);
            Categoria cat;
            while (rs.next()) {
                cat = new Categoria();
                cat.setPkcategoria(rs.getInt("pkcategoria"));
                cat.setNombre(rs.getString("nombre"));
                System.out.println(cat.toString());
            }
        } catch (SQLException ex) {
            Logger.getLogger(CRUDOperation.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
