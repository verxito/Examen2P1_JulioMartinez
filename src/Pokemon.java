public class Pokemon {
    private int id;
    private String especie;
    private String apodo;
    private String tipo;
    private int nivel;
    private double peso;
    
    public Pokemon(){
    }
    
    public Pokemon(int id, String especie, String apodo, String tipo, int nivel, double peso){
        this.id = id;
        this.especie = especie;
        this.apodo = apodo;
        this.tipo = tipo;
        this.nivel = nivel;
        this.peso = peso;
    }
    
    public int getId(){
        return this.id;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public String getEspecie(){
        return this.especie;
    }
    
    public void setEspecie(String especie){
        this.especie = especie;
    }
    
    public String getApodo(){
        return this.apodo;
    }
    
    public void setApodo(String apodo){
        this.apodo = apodo;
    }
    
    public String getTipo(){
        return this.tipo;
    }
    
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    
    public int getNivel(){
        return this.nivel;
    }
    
    public void setNivel(int nivel){
        this.nivel = nivel;
    }
    
    public double getPeso(){
        return this.peso;
    }
    
    public void SetPeso(double peso){
        this.peso = peso;
    }
    
    @Override
    public String toString(){
        return "ID     : " + this.id + "\nEspecie : " + this.especie + "\nApodo   : " + this.apodo + "\nTipo    : "+ this.tipo + "\nNivel  : " + this.nivel + "\nPeso   : " + this.peso;
    }
}
