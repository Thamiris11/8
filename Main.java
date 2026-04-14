public class Main{
    public static void main(String[] args){

        produto arroz = new produto("arroz ",  25.00 ," mercearia " );
        System.out.println("O produto " + arroz.nome + "Custa : " + arroz.valor + " é do setor de" + arroz.setor);

        produto mostarda = new produto("mostarda heinz ");
        System.out.println("O produto " + mostarda.nome + "Custa : " + mostarda.valor + " é do setor de " + mostarda.setor);
    }

}

