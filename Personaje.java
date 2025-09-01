public class Personaje {
    private String nombre;
    private Integer fuerza;
    private Integer IQ;
    private String poder;
    
    public Personaje(String nombre,Integer fuerza,Integer IQ,String poder){
        this.nombre = nombre;
        this.fuerza = fuerza;
        this.IQ = IQ;
        this.poder = poder;
    }
    public void mostrarPersonaje(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Fuerza: " + fuerza);
        System.out.println("IQ: " + IQ);
        System.out.println("Poder: " + poder);
    }

    public void secreto(){
        System.out.println("Tengo un secreto");
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public Integer getFuerza(){
        return fuerza;
    }
    public void setFuerza(Integer fuerza){
        this.fuerza = fuerza;
    }

    public Integer getIQ(){
        return IQ;
    }
    public void setIQ(Integer IQ){
        this.IQ = IQ;
    }

    public String getPoder(){
        return poder;
    }
    public void setPoder(String poder){
        this.poder = poder;
    }

}

