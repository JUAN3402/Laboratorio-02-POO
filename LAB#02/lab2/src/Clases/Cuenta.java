package Clases;

public class Cuenta {

    private String nombre;
    private String numeroCuenta;
    private double interes;
    private double saldo;

    public Cuenta() {
    }

    // Constructor con parámetros
    public Cuenta(String nombre, String numeroCuenta, double interes, double saldo) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.interes = interes;
        this.saldo = saldo;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getInteres() {
        return interes;
    }

    public void setInteres(double interes) {
        this.interes = interes;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void ingresar(double cantidad){
        if (cantidad <= 0){
            System.out.println("Ingreso denegado, valor inválido");
            return;
        }
        this.saldo += cantidad;
        System.out.println("Ingreso exitoso. Nuevo saldo: " + this.saldo);
    }

    public void extraccion(double cantidad){
        if (cantidad <= 0){
            System.out.println("Extracción denegada, valor inválido");
            return;
        }
        if (cantidad > this.saldo){
            System.out.println("Extracción denegada, no hay suficiente saldo");
            return;
        }
        this.saldo -= cantidad;
        System.out.println("Extracción exitosa. Nuevo saldo: " + this.saldo);
    }

    public void transferir(Cuenta destino, double cantidad){
        if (cantidad <= 0){
            System.out.println("Transferencia denegada, valor inválido");
            return;
        }
        if (cantidad > this.saldo){
            System.out.println("Transferencia denegada, no hay suficiente saldo");
            return;
        }
        this.saldo -= cantidad;
        destino.saldo += cantidad;
        System.out.println("Transferencia exitosa de " + cantidad + " desde " + this.nombre + " a " + destino.nombre);
        System.out.println("Saldo de " + this.nombre + ": " + this.saldo);
        System.out.println("Saldo de " + destino.nombre + ": " + destino.saldo);
    }
}