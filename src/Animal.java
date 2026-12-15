public abstract class Animal {

    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public void dormir(){
        System.out.println("Este animal se llama: " + nombre);
    }

    public abstract void hacerSonido();
}
