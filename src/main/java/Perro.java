public class Perro extends Animal {

    private String sonido;

    public Perro(String nombre, String sonido) {
        super(nombre);
        this.sonido = sonido;
    }


    @Override
    public void hacerSonido() {
        if(sonido.equals("ladra")){
            System.out.println("Este animal ladra");
        }else{
            System.out.println("No es un perro");
        }
    }
}
