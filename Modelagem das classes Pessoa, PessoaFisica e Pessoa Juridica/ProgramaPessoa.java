// Classe principal
public class ProgramaPessoa {

    public static void main(String[] args) {
        PessoaFisica pf = new PessoaFisica();

        pf.setNome("Jessica");
        pf.setDataNascimento("24/07/2008");
        pf.setCpf("123.456.789-00");
        pf.setSexo('F');

        System.out.println("PESOA FISICA");
        System.out.println("Nome: " + pf.getNome());
        System.out.println("Data Nasc: " + pf.getDataNascimento());
        System.out.println("CPF: " + pf.getCpf());
        System.out.println("Sexo: " + pf.getSexo());
        System.out.println();


        PessoaJuridica pj = new PessoaJuridica();

        pj.setNome("Empresa Nay");
        pj.setDataNascimento("31/01/2009");
        pj.setCnpj("12.345.678/0001-99");

        System.out.println("PESSOA JURIDICA");
        System.out.println("Nome: " + pj.getNome());
        System.out.println("Data Fundação: " + pj.getDataNascimento());
        System.out.println("CNPJ: " + pj.getCnpj());
    }
}