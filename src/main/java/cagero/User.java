package cagero;

import java.util.Scanner;

public class User {
    private int id;
    private String userName;
    private String email;
    private String password;
    private double balance;

    private Scanner sc = new Scanner(System.in);

    // Constructor vacío
    public User() {}

    public User(int id, String userName, String email, String password, double balance) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.balance = balance;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public void createuser(User user) {
        System.out.println("--- Formulario de Registro de Usuario ---");

        System.out.print("Ingrese ID (entero): ");
        user.setId(sc.nextInt());
        sc.nextLine(); // Limpiar buffer

        System.out.print("Ingrese Nombre de Usuario: ");
        user.setUserName(sc.nextLine());

        System.out.print("Ingrese Email: ");
        user.setEmail(sc.nextLine());

        System.out.print("Ingrese Password: ");
        user.setPassword(sc.nextLine());

        System.out.print("Ingrese Saldo (double): ");
        user.setBalance(sc.nextDouble());
        sc.nextLine(); // Limpiar buffer

        System.out.println("Usuario creado con éxito.");
    }

    public void getuser(User user) {
        System.out.println("\n--- Datos del Usuario ---");
        System.out.println("ID: " + user.getId());
        System.out.println("Nombre: " + user.getUserName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Saldo: " + user.getBalance());
        System.out.println("-------------------------");
    }

}
