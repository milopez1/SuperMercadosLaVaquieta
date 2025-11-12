package org.example;

import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 🐮 SUPERMERCADOS LA VAQUITA ===\n");

        // ---------- EMPLEADOS ----------
        // Cada empleado se representa como un diccionario (HashMap)
        ArrayList<HashMap<String, Object>> empleados = new ArrayList<>();

        HashMap<String, Object> emp1 = new HashMap<>();
        emp1.put("id", 1);
        emp1.put("nombre", "Martha López");
        emp1.put("cargo", "Cajera");
        emp1.put("salario", 1600000);
        empleados.add(emp1);

        HashMap<String, Object> emp2 = new HashMap<>();
        emp2.put("id", 2);
        emp2.put("nombre", "Carlos Gómez");
        emp2.put("cargo", "Gerente");
        emp2.put("salario", 3500000);
        empleados.add(emp2);

        HashMap<String, Object> emp3 = new HashMap<>();
        emp3.put("id", 3);
        emp3.put("nombre", "Ana Torres");
        emp3.put("cargo", "Reponedora");
        emp3.put("salario", 1300000);
        empleados.add(emp3);

        HashMap<String, Object> emp4 = new HashMap<>();
        emp4.put("id", 4);
        emp4.put("nombre", "Julián Pérez");
        emp4.put("cargo", "Seguridad");
        emp4.put("salario", 1200000);
        empleados.add(emp4);

        HashMap<String, Object> emp5 = new HashMap<>();
        emp5.put("id", 5);
        emp5.put("nombre", "Laura Ramírez");
        emp5.put("cargo", "Administrador de Inventario");
        emp5.put("salario", 2200000);
        empleados.add(emp5);

        // ---------- PRODUCTOS ----------
        // Cada producto también es un diccionario (HashMap)
        ArrayList<HashMap<String, Object>> productos = new ArrayList<>();

        HashMap<String, Object> prod1 = new HashMap<>();
        prod1.put("id", 101);
        prod1.put("nombre", "Arroz Diana 500g");
        prod1.put("precio_unitario", 3200.0);
        prod1.put("stock", 80);
        productos.add(prod1);

        HashMap<String, Object> prod2 = new HashMap<>();
        prod2.put("id", 102);
        prod2.put("nombre", "Aceite Premier 1L");
        prod2.put("precio_unitario", 9800.0);
        prod2.put("stock", 50);
        productos.add(prod2);

        HashMap<String, Object> prod3 = new HashMap<>();
        prod3.put("id", 103);
        prod3.put("nombre", "Pan Bimbo Grande");
        prod3.put("precio_unitario", 5500.0);
        prod3.put("stock", 40);
        productos.add(prod3);

        HashMap<String, Object> prod4 = new HashMap<>();
        prod4.put("id", 104);
        prod4.put("nombre", "Leche Alquería 1L");
        prod4.put("precio_unitario", 4500.0);
        prod4.put("stock", 60);
        productos.add(prod4);

        HashMap<String, Object> prod5 = new HashMap<>();
        prod5.put("id", 105);
        prod5.put("nombre", "Huevos Kikes (30 unidades)");
        prod5.put("precio_unitario", 15800.0);
        prod5.put("stock", 30);
        productos.add(prod5);

        // ---------- MOSTRAR INFORMACIÓN ----------
        System.out.println("👩‍💼 EMPLEADOS:\n");
        for (HashMap<String, Object> e : empleados) {
            System.out.println("ID: " + e.get("id") +
                    " | Nombre: " + e.get("nombre") +
                    " | Cargo: " + e.get("cargo") +
                    " | Salario: $" + e.get("salario"));
        }

        System.out.println("\n🛒 PRODUCTOS EN INVENTARIO:\n");
        for (HashMap<String, Object> p : productos) {
            System.out.println("ID: " + p.get("id") +
                    " | Producto: " + p.get("nombre") +
                    " | Precio Unitario: $" + p.get("precio_unitario") +
                    " | Stock: " + p.get("stock") + " unidades");
        }

        System.out.println("\n=== Fin del inventario inicial ===");
    }
}