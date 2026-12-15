public class Gato extends Animal{

    private String sonido;

    public Gato(String nombre, String sonido) {
        super(nombre);
        this.sonido = sonido;
    }

    @Override
    public void hacerSonido() {
        if(sonido.equals("maulla")){
            System.out.println("este animal maulla");
        }else{
            System.out.println("No es un gato");
        }

    }
}
