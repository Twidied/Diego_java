package com.diego;

import java.util.Scanner;


public class Main {
    final static int maxRange = 10000;

    public static void main(String[] args) {
        /**
         * Crea una clase User con los atributos privados username y password. 
         * Implementa los métodos setUsername(String username), 
         * setPassword(String password) y checkPassword(String inputPassword) que compare contraseñas.
         */
        Scanner scan = new Scanner(System.in);
        boolean flag = true;
        user common = new User();
        Admin admin = new Admin();
        User user = new Admin();
        
        while (flag) {
            System.out.println("""
                    ++++++++++++++  MENU  ++++++++++++++
                            ** Ingrese la opcion deseada **
                    1. Ingrese su nombre
                    2. Ingrese su password
                    3. Validar password
                    4. Agregar permisos
                    5. Ver permisos
                    6. Ver info
                    0. Salir
                    """);
            switch (scan.nextInt()) {
                case 1:
                    scan.nextLine();
                    var tempName = scan.nextLine();
                    common.setUsername(tempName);
                    admin.setUsername(tempName);
                    user.setUsername(tempName);
                    break;

                case 2:
                    scan.nextLine();
                    var tempCheckPassword = scan.nextLine();
                    common.setUsername(tempName);
                    admin.setUsername(tempName);
                    user.setUsername(tempName);
                    break;

                case 3:
                    scan.nextLine();
                    var tempCheckPassword = scan.nextLine();
                    System.out.println("User: " + common.checkPassword(tempCheckPassword));
                    System.out.println("User: " + common.checkPassword(tempCheckPassword));

                    
                    break;
                case 6:
                    System.out.print(admin.showInfo());
                    break;

                case 5:
                    System.out.println(Admin.showPermissions());
                    System.out.println(((Admin)user).showPermissions());
                    break;

                case 4:
                    scan.nextLine();
                    var permiso = scan.nextLine();
                    var permiso = new String[]{"x", "y", "z";};
                    admin.setPermissions(permisos);
                    ((Admin)user).setPermissions(permisos);
                    break;

                case 0:
                    // Salir
                    flag = false;

                    break;
                default:
                    System.out.println("Ingrese una opcion " +
                            "valida......\nPresione Enter para continuar.");
                    scan.nextLine();
                    break;
            }
        }
        scan.close();
    }
}