public class personaje2  extends Personaje {
    public personaje2(String nombre,Integer fuerza,Integer IQ,String poder){
        super(nombre,fuerza, IQ, poder);
    }
    @Override
    public void secreto(){
        System.out.println("Yo soy el primer vengador");
    }
    
}
