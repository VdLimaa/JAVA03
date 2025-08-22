/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cadastrodisciplinas;

/**
 *
 * @author unisanta
 */
public class DisciplinaBLL {
    public static void validaDados(Disciplina umadisciplina)
{
 Erro.setErro(false);
 if (umadisciplina.getCodigo().equals(""))
   {Erro.setErro("É necessário preencher o campo de CÓDIGO"); return;}
 if (umadisciplina.getTitulo().equals(""))
   {Erro.setErro("É necessário preencher o campo de TÍTULO!"); return;}
 if (umadisciplina.getCargaH().equals(""))
   {Erro.setErro("É necessário preencher o campo de CARGA HORÁRIA!"); return;}
 else
   try
     {
     Integer.parseInt(umadisciplina.getCodigo());
     }
   catch (Exception e)
     {
        Erro.setErro("O campo CÓDIGO deve ser numerico!"); return;
     }
 
    try
    {
        Integer.parseInt(umadisciplina.getCargaH());
    } 
    catch (Exception e)
    {
        Erro.setErro("O campo CARGA HORÁRIA deve ser numerico!"); return;
    }
    
 DisciplinaDAL.conecta("Livros.mdb");
 if (Erro.getErro()) return;
 DisciplinaDAL.inseriDisciplina(umadisciplina);
 if (Erro.getErro()) return;
 DisciplinaDAL.desconecta();
}    
    
public static void validaCodigo(Disciplina umadisciplina)
{
 Erro.setErro(false);
 if (umadisciplina.getCodigo().equals(""))
   {Erro.setErro("O campo CÓDIGO é de preenchimento obrigatório!"); return;}
 DisciplinaDAL.conecta("Livros.mdb");
 if (Erro.getErro()) return;
 DisciplinaDAL.consultaDisciplina(umadisciplina);
 if (Erro.getErro()) return;
 DisciplinaDAL.desconecta();
}
    
}
