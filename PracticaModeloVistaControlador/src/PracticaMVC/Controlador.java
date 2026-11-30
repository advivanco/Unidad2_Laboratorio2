/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PracticaMVC;

/**
 *
 * @author AYRTHON VIVANCO
 */
public class Controlador {
    //Atributo de relación
    private Modelo modelo;
    private Vista vista;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    
    public void realizarSuma(){
        double n1 = vista.getTxtnum1();
        double n2 = vista.getTxtnum2();
        double resultado = modelo.sumar(n1, n2);
        vista.setBtnresultado(resultado);
    }
    
    public void realizarResta(){
        double n1 = vista.getTxtnum1();
        double n2 = vista.getTxtnum2();
        double resultado = modelo.restar(n1, n2);
        vista.setBtnresultado(resultado);
    }
    public void realizarMultiplicacion(){
        double n1= vista.getTxtnum1();
        double n2= vista.getTxtnum2();
        double resultado= modelo.multiplicar(n1, n2);
        vista.setBtnresultado(resultado);
    }
    public void realizarDivision(){
        double n1= vista.getTxtnum1();
        double n2= vista.getTxtnum2();
        if (n2==0){
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        double resultado= modelo.dividir(n1, n2);
        vista.setBtnresultado(resultado);
    }
    public double borrar(){
        vista.limpiar();
        return 0;
    }
}
