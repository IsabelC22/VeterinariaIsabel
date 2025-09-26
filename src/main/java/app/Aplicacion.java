package app;

import model.Mascota;
import model.Veterinaria;

import javax.swing.*;
import java.util.ArrayList;

public class Aplicacion {

    public static void main (String[] args){


        Veterinaria vet = new Veterinaria("Amigos Peludos", "33424623", "Cra 27 #30A57");


        Mascota mascota1 = new Mascota("Toby","34214", "Perro", "Husky", (byte)6, "Amarillo", 18.7);
        Mascota mascota2 = new Mascota("Max","32459", "Perro", "Labrador", (byte)9, "Café", 15.3);
        Mascota mascota3 = new Mascota("Copito","21234", "Perro", "Poodle", (byte)4, "Blanco", 6.2);
        Mascota mascota4 = new Mascota("Mimi","56789", "Perro", "Chihuahua", (byte)6, "Amarillo", 8.9);


        String resultado1 = vet.registrarMascota(mascota1);
        String resultado2 = vet.registrarMascota(mascota2);
        String resultado3 = vet.registrarMascota(mascota3);
        String resultado4 = vet.registrarMascota(mascota4);

        JOptionPane.showMessageDialog(null,resultado1);
        JOptionPane.showMessageDialog(null,resultado2);
        JOptionPane.showMessageDialog(null,resultado3);
        JOptionPane.showMessageDialog(null,resultado4);

        mascota1.getListaEnfermedades().add("Moquillo");
        mascota2.getListaEnfermedades().add("Alergia cutánea");
        mascota3.getListaEnfermedades().add("Artritis");
        mascota4.getListaEnfermedades().add("Infección respiratoria");

        System.out.println(mascota1);
        System.out.println(mascota2);
        System.out.println(mascota3);
        System.out.println(mascota4);






    }



}