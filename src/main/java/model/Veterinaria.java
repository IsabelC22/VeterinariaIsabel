package model;

import java.util.ArrayList;

public class Veterinaria {

    private String nombre;
    private String nit;
    private String direccion;
    private ArrayList<Mascota> listaMascotas;

    //Constructor


    public Veterinaria(String nombre, String nit, String direccion) {
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.listaMascotas = new ArrayList<>();
    }

    //Getters

    public String getNombre() {
        return nombre;
    }

    public String getNit() {
        return nit;
    }

    public String getDireccion() {
        return direccion;
    }

    public ArrayList<Mascota> getListaMascotas() {
        return listaMascotas;
    }

    //Setters


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setListaMascotas(ArrayList<Mascota> listaMascotas) {
        this.listaMascotas = listaMascotas;
    }

    public String registrarMascota(Mascota nuevaMascota){
        String resultado = "";
        Mascota mascotaEncontrada = null;

        mascotaEncontrada = buscarMascota(nuevaMascota.getNumeroIdentificacion());

        if(mascotaEncontrada == null){
            listaMascotas.add(nuevaMascota);
            resultado = "La mascota fue registrada";
        }else{
            resultado = "La mascota ya se encuentra  registrada";
        }
        return resultado;
    }

    public Mascota buscarMascota(String numeroIdentificacion){

        Mascota resultado = null;
        for(int i = 0; i < listaMascotas.size(); i++){
            Mascota mascotaAux = listaMascotas.get(i);
            if(mascotaAux.getNumeroIdentificacion().equals(numeroIdentificacion)){
                resultado = mascotaAux;
                break;
            }
        }
        return resultado;
    }

    public String eliminarMascota(String numeroIdentificacion){
        Mascota mascotaEncontrada = null;

        mascotaEncontrada = buscarMascota(numeroIdentificacion);

        if(mascotaEncontrada != null){
            listaMascotas.remove(mascotaEncontrada);
            System.out.println("Mascota eliminada exitosamente");
            return "Mascota eliminada exitosamente";
        }else{
            return "Mascota no existe";
        }

    }

    public String actualizarMascota(String numeroIdentificacionActual,
                                    String nuevoNombre,byte nuevaEdad, String nuevaEnfermedad){
        String resultado = "";
        Mascota mascotaEncontrada= null;

        mascotaEncontrada = buscarMascota(numeroIdentificacionActual);
        if(mascotaEncontrada!= null){
            mascotaEncontrada.setNombre(nuevoNombre);
            mascotaEncontrada.setEdad(nuevaEdad);

            mascotaEncontrada.getListaEnfermedades().add(nuevaEnfermedad);

            resultado = "La informacion de la mascota fue actualizada correctamente";
        }else{
            resultado = "La mascota no existe";
        }

        return resultado;
    }
}
