 public class Lutador {

    //Atributos
    private String name;
    private String nacionalidade;
    private int idade;
    private float altura;
    private float peso;
    private String categoria;
    private String genero;
    private int vitorias;
    private int derrotas;
    private int empates;

// Metodos

    public void apresentar () {
        System.out.println("SENHORAS E SENHORES APRESENTAMOS A VOCÊ MAIS UMA LUTA DO UEC, COM O ");
        System.out.println("Lutador " + this.name);
        System.out.println("Do país " + this.nacionalidade);
        System.out.println("Com a idade de " + this.idade + " anos");
        System.out.println("Com a altura de " + this.altura);
        System.out.println("Peso: " + this.peso + "KG");
        System.out.println("Categoria: " + this.categoria);
        System.out.println("Gênero: " + this.genero);
        System.out.println("Vitorias: " + this.vitorias);
        System.out.println("Derrotas: " + this.derrotas);
        System.out.println("Empates: " + this.empates);

    }
    public void status () {
        System.out.println("Lutador " + this.name);
        System.out.println("Peso " + this.peso);
        System.out.println("Vitorias: " + this.vitorias);
        System.out.println("Derrotas: " + this.derrotas);
        System.out.println("Empates: " + this.empates);
    }
    public void ganharLuta () {
        this.setVitorias(this.getVitorias() + 1);
    }
    public void perderLuta () {
        this.setDerrotas(this.getDerrotas() + 1);
    }
    public void empatarLuta () {
        this.setEmpates(this.getEmpates() + 1);
    }

    // Metodos Especias


     public Lutador(String name,int id, String na, String ge,  float pe, float al,  int vi, int de, int em) {
         this.name = name;
         this.idade = id;
         this.nacionalidade = na;
        this.genero = ge;
         this.setPeso(pe);
         this.altura = al;
         this.vitorias = vi;
         this.derrotas = de;
         this.empates = em;
     }

     public String getName() {
         return name;
     }

     public void setName(String name) {
         this.name = name;
     }

     public String getNacionalidade() {
         return nacionalidade;
     }

     public void setNacionalidade(String nacionalidade) {
         this.nacionalidade = nacionalidade;
     }

     public int getIdade() {
         return idade;
     }

     public void setIdade(int idade) {
         this.idade = idade;
     }

     public float getAltura() {
         return altura;
     }

     public void setAltura(float altura) {
         this.altura = altura;
     }

     public float getPeso() {
         return peso;
     }

     public void setPeso(float peso) {
        this.peso = peso;
        this.setCategoria();
     }

     public String getCategoria() {
         return categoria;
     }

     private void setCategoria() {
        if (this.peso < 52.2) {
            this.categoria = "INVÁLIDO";
        } else if (this.peso <= 70.3) {
            this.categoria = "LEVE";
        } else if (this.peso <= 83.9) {
            this.categoria = "MÉDIO";
        } else if (this.peso <= 120.2) {
            this.categoria = "PESSADO";
        } else {
            this.categoria = "INVÁLIDO";
        }
     }

     public String getGenero() {
         return genero;
     }

     public void setGenero(String genero) {
         this.genero = genero;
     }

     public int getVitorias() {
         return vitorias;
     }

     public void setVitorias(int vitorias) {
         this.vitorias = vitorias;
     }

     public int getDerrotas() {
         return derrotas;
     }

     public void setDerrotas(int derrotas) {
         this.derrotas = derrotas;
     }

     public int getEmpates() {
         return empates;
     }

     public void setEmpates(int empates) {
         this.empates = empates;
     }
 }
