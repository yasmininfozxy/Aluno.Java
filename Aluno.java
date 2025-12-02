public class Aluno {

    // ======== ATRIBUTOS (ENCAPSULADOS) ========                                              
    private String nome;
    private String matricula;
    private int idade;
    private String serie;
    private String turma;
    private float nota1;
    private float nota2;
    private float nota3;
    private float nota4;
    private float mediaFinal;
    private int frequencia; // porcentagem de presença %

    public Aluno() {
        // ======== CONSTRUTOR ========
         
        nome = "";
        matricula = "";
        idade = 0;
        serie = "";
        turma = "";
        nota1 = 0.0f;
        nota2 = 0.0f;
        nota3 = 0.0f;
        nota4 = 0.0f;
        mediaFinal = 0.0f;
        frequencia = 0;
    }
                                                                                       //setters (set...) para alterar valores
    // ======== GETTERS E SETTERS ========                                             //getters (get...) para acessar informações
    public void setNome(String nome) {
        nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setMatricula(String matricula) {
       matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setIdade(int idade) {
       idade = idade;
    }

    public int getIdade() {
        return idade;
    }

    public void setSerie(String serie) {
       serie = serie;
    }

    public String getSerie() {
        return serie;
    }

    public void setTurma(String turma) {
        turma = turma;
    }

    public String getTurma() {
        return turma;
    }

    public void setNota1(float nota) {
        nota1 = validarNota(nota);
    }

    public void setNota2(float nota) {
        nota2 = validarNota(nota);
    }

    public void setNota3(float nota) {
        nota3 = validarNota(nota);
    }

     public void setNota4(float nota) {
        nota4 = validarNota(nota);
    }

    public float getMediaFinal() {
        return mediaFinal;
    }

    public void setFrequencia(int freq) {
        if (freq < 0) freq = 0;
        if (freq > 100) freq = 100;
        frequencia = freq;
    }

    public int getFrequencia() {
        return frequencia;
    }

    // Validação automática das notas
    private float validarNota(float n) {
        if (n < 0) return 0;
        if (n > 10) return 10;
        return n;
    }

    // Calcula a média automaticamente
    public void calcularMedia() {
        mediaFinal = (nota1 + nota2 + nota3 + nota4) / 4;
    }

    // Avalia a situação acadêmica do aluno
    public String situacao() {
        if (frequencia < 75) {
            return "Reprovado por Falta";
        }

        if (mediaFinal >= 7) {
            return "Aprovado";
        } else if (mediaFinal >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    // Exibe um boletim completo
    public void exibirBoletim() {
        System.out.println("===== BOLETIM DO ALUNO =====");
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Série: " + serie + " | Turma: " + turma);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("-----------------------------");
        System.out.println("Notas:");
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Nota 3: " + nota3);
        System.out.println("Nota 4: " + nota4);
        System.out.println("Média Final: " + mediaFinal);
        System.out.println("Frequência: " + frequencia + "%");
        System.out.println("Situação: " + situacao());
        System.out.println("=============================");
    }

}



