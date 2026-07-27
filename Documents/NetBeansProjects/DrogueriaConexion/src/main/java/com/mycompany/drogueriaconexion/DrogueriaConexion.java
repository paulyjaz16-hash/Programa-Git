package com.mycompany.drogueriaconexion;

import java.sql.*;

public class DrogueriaConexion {

    public static void main(String[] args) {
        // Parametros de conexion
        String user = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/drogueriaconexion";

        Connection conexion = null;
        Statement statement = null;
        ResultSet result = null;

        try {
            // 1. Cargar el Driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Conectar a MySQL
            conexion = DriverManager.getConnection(url, user, password);
            System.out.println("=== CONEXION EXITOSA A LA BASE DE DATOS ===");

            statement = conexion.createStatement();

            // --- A. INSERCION (CREATE) ---
            String sqlInsert = "INSERT INTO productos (nombre, precio, stock) VALUES ('Amoxicilina 500mg', 3500.0, 30)";
            statement.executeUpdate(sqlInsert);
            System.out.println("\n[OK] Producto insertado correctamente.");

            // --- B. CONSULTA (READ) ---
            System.out.println("\n--- LISTA DE PRODUCTOS ---");
            mostrarProductos(statement);

            // --- C. ACTUALIZACION (UPDATE) ---
            String sqlUpdate = "UPDATE productos SET precio = 4000.0, stock = 25 WHERE nombre = 'Amoxicilina 500mg'";
            statement.executeUpdate(sqlUpdate);
            System.out.println("\n[OK] Producto actualizado correctamente.");

            // --- MOSTRAR CAMBIOS TRAS ACTUALIZAR ---
            System.out.println("\n--- LISTA TRAS ACTUALIZAR ---");
            mostrarProductos(statement);

            // --- D. ELIMINACION (DELETE) ---
            String sqlDelete = "DELETE FROM productos WHERE nombre = 'Amoxicilina 500mg'";
            statement.executeUpdate(sqlDelete);
            System.out.println("\n[OK] Producto eliminado correctamente.");

            // --- MOSTRAR RESULTADO FINAL ---
            System.out.println("\n--- LISTA FINAL DE PRODUCTOS ---");
            mostrarProductos(statement);

        } catch (ClassNotFoundException e) {
            System.err.println("Error al cargar el Driver: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error de SQL: " + e.getMessage());
        } finally {
            // Cerrar conexiones para liberar memoria
            try {
                if (result != null) result.close();
                if (statement != null) statement.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }

    // Metodo auxiliar para consultar y mostrar los datos en consola
    private static void mostrarProductos(Statement stmt) throws SQLException {
        String sqlSelect = "SELECT * FROM productos";
        ResultSet rs = stmt.executeQuery(sqlSelect);
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id_producto") +
                               " | Nombre: " + rs.getString("nombre") +
                               " | Precio: $" + rs.getDouble("precio") +
                               " | Stock: " + rs.getInt("stock"));
        }
    }
}