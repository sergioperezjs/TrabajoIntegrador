package cagero;
import java.util.Scanner;

public class Registro {

    private int id;
    private String user;
    private String password;
    private String email;

    private Scanner sc = new Scanner(System.in);


    public Registro() {
    }


    public Registro(int id, String user, String password, String emain) {
        this.id = id;
        this.user = user;
        this.password = password;
        this.email = email;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmain() {
        return email;
    }

    public void setEmain(String emain) {
        this.email = email;
    }


    public void createRegistro(Registro registro) {
        System.out.println("--- Formulario de Registro ---");

        System.out.print("Ingrese ID: ");
        registro.setId(sc.nextInt());
        sc.nextLine(); // Limpiar buffer

        System.out.print("Ingrese Usuario: ");
        registro.setUser(sc.nextLine());

        System.out.print("Ingrese Password: ");
        registro.setPassword(sc.nextLine());

        System.out.print("Ingrese Email (emain): ");
        registro.setEmain(sc.nextLine());
    }


    public void getRegistro(Registro registro) {
        System.out.println("\n=== VISTA DE REGISTRO ===");
        System.out.println("ID: " + registro.getId());
        System.out.println("Usuario: " + registro.getUser());
        System.out.println("Email: " + registro.getEmain());
        System.out.println("=========================\n");
    }
}