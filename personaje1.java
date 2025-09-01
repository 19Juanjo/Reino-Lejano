public class personaje1 extends Personaje {
    public personaje1(String nombre,Integer fuerza,Integer IQ,String poder){
        super(nombre,fuerza, IQ, poder);
    }
    @Override
    public void secreto(){
        System.out.println("Yo soy Iron Man");
    }
    
}
