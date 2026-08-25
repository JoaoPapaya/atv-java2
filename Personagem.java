public class Personagem {
    private String nome;
    private String tipo;
    private int nivel;
    private int vida;
    private int vitorias;

    public Personagem(String n, String t, int lvl, int hp, int v){
        this.nome = n;
        this.tipo = t;
        this.nivel = lvl;
        this.vida = hp;
        this.vitorias = v;
    }

    public String getNome(){
        return nome;
    }
    public String getTipo(){
        return tipo;
    }
    public int getNivel(){
        return nivel;
    }
    public int getVida(){
        return vida;
    }
    public int getVitorias(){
        return vitorias;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public void setNivel(int nivel){
        if(nivel > 0){
            this.nivel = nivel;
        }
    }
    public void setVida(int vida){
        this.vida = vida;
        if(this.vida < 0){
            this.vida = 0;
        }
        if(this.vida > 100){
            this.vida = 100;
        }
    }
    public void setVitorias(int vitorias){
        if(vitorias >= 0){
            this.vitorias = vitorias;
        }
    }

    public void atacar(){
        System.out.println(nome + " realizou um ataque!");
    }

    public void subirNivel(){
        setNivel(this.nivel+1);
        System.out.println(nome + " subiu de nível!");
    }
    public void dano(int dano){
        if(dano >= 0){
            this.setVida(vida - dano);
        }else{
            System.out.println("Dano inválido");
        }
    }
    public void curar(int cura){
        if((this.vida + cura) <= 100){
            this.setVida(this.vida+cura);
        }else{
            this.setVida(100);
        }
    }
    public boolean vivo(){
        if(vida > 0){
            return true;
        }
        return false;
    }
    public void ganhou(){
        setVitorias(this.vitorias+1);
    }

    @Override
    public String toString(){
        return "Personagem: " + nome + 
        " | Tipo:" + tipo + 
        " | Nível: " + nivel + 
        " | Vida: " + vida +
        " | Vitórias: " + vitorias;
    }
}