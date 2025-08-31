/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Aldriv
 */
public class Docente extends Persona {
    Conexion cn;
    private String codigo;
    private int id,id_profesion,salario;

    public Docente() {
    }

    public Docente(String codigo,String nit,int id,int id_profesion, String nombres, String apellidos, String direccion, String telefono, String fecha_nacimiento,String genero, int salario) {
        super(nit,nombres, apellidos, direccion, telefono, fecha_nacimiento,genero);
        this.codigo = codigo;
        this.id = id;
        this.id_profesion = id_profesion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_profesion() {
        return id_profesion;
    }

    public void setId_profesion(int id_profesion) {
        this.id_profesion = id_profesion;
    }
    
     public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }
    
    
    @Override
  public DefaultTableModel leer(){
  DefaultTableModel tabla = new DefaultTableModel();
  try{
      cn = new Conexion();
      cn.abrir_conexion();
      String query = "select e.id_docente as id,e.codigo,e.nit,e.nombres,e.apellidos,e.direccion,e.telefono,e.fecha_nacimiento,e.genero,e.salario, concat(p.id_profesion,') ',p.profesion) as profesion from docentes as e inner join profesion as p on e.id_profesion = p.id_profesion;";
      ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
      String encabezado[] = {"Id","Codigo","Nit","Nombres","Apellidos","Direccion","Telefono","Nacimiento","genero","salario","profesion"};
      tabla.setColumnIdentifiers(encabezado);
      String datos[] = new String[11];
      while(consulta.next()){
          datos[0] = consulta.getString("id");
          datos[1] = consulta.getString("codigo");
          datos[2] = consulta.getString("nit");
          datos[3] = consulta.getString("nombres");
          datos[4] = consulta.getString("apellidos");
          datos[5] = consulta.getString("direccion");
          datos[6] = consulta.getString("telefono");
          datos[7] = consulta.getString("fecha_nacimiento");
          datos[8] = consulta.getString("genero");
          datos[9] = consulta.getString("salario");
          datos[10] = consulta.getString("profesion");
          tabla.addRow(datos);
      }
      cn.cerrar_conexion();
  }catch(SQLException ex){
  System.out.println("Error: " + ex.getMessage());
  }
  return tabla;
  }  
    @Override
  public void crear(){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "INSERT INTO docentes(codigo,nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero,salario,id_profesion) VALUES(?,?,?,?,?,?,?,?,?,?)";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getCodigo());
          parametro.setString(2, getNit());
          parametro.setString(3, getNombres());
          parametro.setString(4, getApellidos());
          parametro.setString(5, getDireccion());
          parametro.setString(6, getTelefono());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setString(8, getGenero());
          parametro.setInt(9, getSalario());
          parametro.setInt(10, getId_profesion());
          int executar = parametro.executeUpdate();
          System.out.println("Se inserto " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  } 
    @Override
  public void actualizar (){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "update docentes set codigo=?,nit=?,nombres=?,apellidos=?,direccion=?,telefono=?,fecha_nacimiento=?,genero=?,salario=?,id_profesion=? where id_docente=?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getCodigo());
          parametro.setString(2, getNit());
          parametro.setString(3, getNombres());
          parametro.setString(4, getApellidos());
          parametro.setString(5, getDireccion());
          parametro.setString(6, getTelefono());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setString(8, getGenero());
          parametro.setString(9, String.valueOf(getSalario()));
          parametro.setInt(10, getId_profesion());
          parametro.setInt(11, getId());
          int executar = parametro.executeUpdate();
          System.out.println("Se actualizo " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  }
    @Override
  public void borrar (){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "delete from docentes where id_docente=?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setInt(1, getId());
          int executar = parametro.executeUpdate();
          System.out.println("Se borro " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  }
}
