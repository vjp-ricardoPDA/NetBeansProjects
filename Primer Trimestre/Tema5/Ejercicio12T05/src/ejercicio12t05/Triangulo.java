package ejercicio12t05;

/**
 *
 * @author alumno
 */
public class Triangulo {
    // atributos
    private float cateto1;
    private float cateto2;
    private float hipotenusa;
    
    //Constructores
    public Triangulo(){
        cateto1 = 0;
        cateto2 = 0;
        hipotenusa = 0;
    }
    public Triangulo(float c1, float c2){
        cateto1 = c1;
        cateto2 = c2;
        hipotenusa = 0;
    }
    
    //Getter y setter
    
    public void setCateto1(float c1){
        this.cateto1 = c1;
    }
    public float getCateto1(){
        return cateto1;
    }
    
    public void setCateto2(float c2){
        this.cateto2 = c2;
    }
    public float getCateto2(){
        return cateto2;
    }
    
    public void setHipotenusa(float h){
        this.hipotenusa = h;
    }
    public float getHipotenusa(){
        return hipotenusa;
    }
    
    //Metodos
    public float calcularHipotenusa(){ //Metodo implementado para el calculo de la hipotenusa 
        hipotenusa = (float) Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2) ); //y almacena el valor en la varible del objeto
        
        return hipotenusa; // devuelve el valor por si lo vamos a mostrar en un sout al momento 
    }
    
    
    
    //ToSyring
    
    @Override
    public String toString(){
        return "La hipotenusa con los catetos" + cateto1 + " y " + cateto2 + " es: " + hipotenusa;
    }
    
    
}

