public class Main {
    public static void main(String[] args) throws InterruptedException {

        Cabecalho tr = new Cabecalho();

        tr.faculdade = "Centro Universitário Alfredo Nasser";
        tr.aluno = "Kelwin Afonso Milhome";
        tr.professor = "Brenno Pimenta";
        tr.tema = "Conhecimento Gerais";

        tr.mostrarCabecalho();

        try{
            Thread.sleep(2000);
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        for (int i = 3; i > 0; i--) {
            System.out.println(i);
            Thread.sleep(1000);
        }
        System.out.println("Começando o quiz!!");
        System.out.println("--------------------");
        Questao[] quiz = new Questao[15];

        quiz[0] = new Questao();
        quiz[0].pergunta = "01)Quem foi o primeiro Presidente da República do brasil?  ";
        quiz[0].opcaoA = "[A] Nilo Peçanha";
        quiz[0].opcaoB = "[B] Hermes da Fonseca";
        quiz[0].opcaoC = "[C] Deodoro da Fonseca";
        quiz[0].opcaoD = "[D] Getúlio Vargas";
        quiz[0].opcaoE = "[E] Luiz Inácio Lua da Silva";
        quiz[0].correta = "C";

        quiz[1] = new Questao();
        quiz[1].pergunta = "02)No primeiro filme da saga de Velozes e Furiosos, qual foi o 1° carro de Brian O'Conner? ";
        quiz[1].opcaoA = "[A] Mitsubishi Eclipse";
        quiz[1].opcaoB = "[B] Nissan Skyline R34 (Prata/Azul)";
        quiz[1].opcaoC = "[C] Toyota Supra";
        quiz[1].opcaoD = "[D] Mitsubishi Lancer Evolution";
        quiz[1].opcaoE = "[E] Nissan Skyline GT-R R34 (Azul)";
        quiz[1].correta = "A";

        quiz[2] = new Questao();
        quiz[2].pergunta = "03)Qual das formulas tem o nome de um filósofo?  ";
        quiz[2].opcaoA = "[A] Teorema de Tales";
        quiz[2].opcaoB = "[B] Lei de Hooke";
        quiz[2].opcaoC = "[C] Equação de Euler";
        quiz[2].opcaoD = "[D] Lei de Ohm";
        quiz[2].opcaoE = "[E] Teorema de Pitágoras";
        quiz[2].correta = "E";

        quiz[3] = new Questao();
        quiz[3].pergunta = "04)Qual é o menor país do mundo? ";
        quiz[3].opcaoA = "[A] Russia";
        quiz[3].opcaoB = "[B] Austrália";
        quiz[3].opcaoC = "[C] Cazaquistão";
        quiz[3].opcaoD = "[D] Vaticano";
        quiz[3].opcaoE = "[E] Paquistão";
        quiz[3].correta = "D";

        quiz[4] = new Questao();
        quiz[4].pergunta = "05)Qual o nome do jogo onde seu mundo é quadrado? ";
        quiz[4].opcaoA = "[A] Roblox";
        quiz[4].opcaoB = "[B] MineCraft";
        quiz[4].opcaoC = "[C] Terraria";
        quiz[4].opcaoD = "[D] Fifa24";
        quiz[4].opcaoE = "[E] Mario Kart";
        quiz[4].correta = "B";

        quiz[5] = new Questao();
        quiz[5].pergunta = "06)Quem foi o pai da física quântica? ";
        quiz[5].opcaoA = "[A] Schopenhauer";
        quiz[5].opcaoB = "[B] Albert Einstein";
        quiz[5].opcaoC = "[C] Erwin Schrödinger";
        quiz[5].opcaoD = "[D] Max Planck";
        quiz[5].opcaoE = "[E] Werner Heisenberg";
        quiz[5].correta = "D";

        quiz[6] = new Questao();
        quiz[6].pergunta = "07)No filme Os Vingadores, quem estava por trás ajudando loki? ";
        quiz[6].opcaoA = "[A] Thanos";
        quiz[6].opcaoB = "[B] Hela";
        quiz[6].opcaoC = "[C] Odin";
        quiz[6].opcaoD = "[D] Chitauri";
        quiz[6].opcaoE = "[E] Hulk";
        quiz[6].correta = "A";

        quiz[7] = new Questao();
        quiz[7].pergunta = "08)Qual dos carros foi o mais vendido no ano de 2025? ";
        quiz[7].opcaoA = "[A] Fiat Strada";
        quiz[7].opcaoB = "[B] VW Polo";
        quiz[7].opcaoC = "[C] Chevrolet Onix";
        quiz[7].opcaoD = "[D] Fiat Argo";
        quiz[7].opcaoE = "[E] Hyundai HB20";
        quiz[7].correta = "A";

        quiz[8] = new Questao();
        quiz[8].pergunta = "09)Qual o nome do maior osso do corpo humano? ";
        quiz[8].opcaoA = "[A] Patela";
        quiz[8].opcaoB = "[B] Tíbia";
        quiz[8].opcaoC = "[C] Fêmur";
        quiz[8].opcaoD = "[D] Falange";
        quiz[8].opcaoE = "[E] Escápula";
        quiz[8].correta = "C";

        quiz[9] = new Questao();
        quiz[9].pergunta = "10)Quantos ossos tem o corpo humano? ";
        quiz[9].opcaoA = "[A] 206 ossos";
        quiz[9].opcaoB = "[B] 196 ossos";
        quiz[9].opcaoC = "[C] 210 ossos";
        quiz[9].opcaoD = "[D] 240 ossos";
        quiz[9].opcaoE = "[E] 180 ossos";
        quiz[9].correta = "A";

        quiz[10] = new Questao();
        quiz[10].pergunta = "11)Qual é a lingua mais falada por nativos?";
        quiz[10].opcaoA = "[A] Russo";
        quiz[10].opcaoB = "[B] Inglês";
        quiz[10].opcaoC = "[C] Português";
        quiz[10].opcaoD = "[D] Alemão";
        quiz[10].opcaoE = "[E] Mandarim";
        quiz[10].correta = "E";

        quiz[11] = new Questao();
        quiz[11].pergunta = "12)Em que galáxia fica localizado nosso Sistema Solar?";
        quiz[11].opcaoA = "[A] Charuto";
        quiz[11].opcaoB = "[B] Grande Nuvem de Magalhães";
        quiz[11].opcaoC = "[C] Andrômeda";
        quiz[11].opcaoD = "[D] Via Láctea";
        quiz[11].opcaoE = "[E] Arp 184";
        quiz[11].correta = "D";

        quiz[12] = new Questao();
        quiz[12].pergunta = "13)Qual é o valor aproximado de (pi)?";
        quiz[12].opcaoA = "[A] 2,14";
        quiz[12].opcaoB = "[B] 3,14";
        quiz[12].opcaoC = "[C] 4,13";
        quiz[12].opcaoD = "[D] 1,34";
        quiz[12].opcaoE = "[E] 3,15";
        quiz[12].correta = "B";

        quiz[13] = new Questao();
        quiz[13].pergunta = "14)Qual é o elemento químico representado pela letra O?";
        quiz[13].opcaoA = "[A] Ouro";
        quiz[13].opcaoB = "[B] Osmio";
        quiz[13].opcaoC = "[C] Óxido";
        quiz[13].opcaoD = "[D] Oganessônio";
        quiz[13].opcaoE = "[E] Oxigênio";
        quiz[13].correta = "E";

        quiz[14] = new Questao();
        quiz[14].pergunta = "15)Qual foi a primeira capital do Brasil?";
        quiz[14].opcaoA = "[A] Rio de Janeiro";
        quiz[14].opcaoB = "[B] São Paulo";
        quiz[14].opcaoC = "[C] Salvador";
        quiz[14].opcaoD = "[D] Paraíba";
        quiz[14].opcaoE = "[E] Brasília";
        quiz[14].correta = "C";
        
        int acertos = 0;

        for (Questao esc : quiz) {
            esc.escrevaQuestao();
            String resposta = esc.leiaResposta();

            if (esc.isCorreta(resposta)) {
                acertos++;
            }
        }

        double porcent = (acertos * 100.0)/ quiz.length;
        System.out.println("=============================");
        System.out.println("Você acertou "+ acertos + " de "+ quiz.length + " questões ");
        System.out.printf("Seus acertos em porcentagem foi de: %.2f%%\n", porcent ,"%");
        System.out.println("=============================");






    }
}
