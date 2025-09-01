public class personaje3 extends Personaje {
    public personaje3(String nombre,Integer fuerza,Integer IQ,String poder){
        super(nombre,fuerza, IQ, poder);
    }
    @Override
    public void secreto(){
        System.out.println("Yo soy hulk");
    }
    
}
