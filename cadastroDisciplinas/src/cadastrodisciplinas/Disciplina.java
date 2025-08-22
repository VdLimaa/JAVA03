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
public class Disciplina {
    private String codigo;
    private String titulo;
    private String cargaH;     
    
    public Disciplina (){}
    public void setCodigo(String _codigo) 
    {
        codigo=_codigo;
    }
    
    public void setTitulo(String _titulo) 
    {
        titulo=_titulo;
    }
    
    public void setCargaH(String _cargaH)
    {
        cargaH= _cargaH;
    }
    
    public String getCodigo()
    {
        return codigo;
    }
    public String getTitulo()
    {
        return titulo;
    }
    public String getCargaH()
    {
        return cargaH;
    }
}
