
package Logica;

import java.util.*;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jdom.*;
import org.jdom.output.Format;
import org.jdom.output.XMLOutputter;

import org.jdom.Document;         // |
import org.jdom.Element;          // |\ Librerías
import org.jdom.JDOMException;    // |/ JDOM
import org.jdom.input.SAXBuilder; // |


public class Archivo {
    private static final String patronEmail= "^[_A-Za-z0-9\\+]+(\\.[_A-Za-z0-9-]+)*@"+"[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
    public static int ID;
    
    public boolean leerXml(String user, String clave){
        //Se crea un SAXBuilder para poder parsear el archivo
        SAXBuilder builder = new SAXBuilder();
        File xmlFile = new File(user+".xml" );
        try
        {
            //Se crea el documento a traves del archivo
            Document document = (Document) builder.build( xmlFile );
            //Se obtiene la raiz 'tables'
            Element rootNode = document.getRootElement();
            //Se obtiene la lista de hijos de la raiz 'tables'
            List list = rootNode.getChildren( "Datos" );
            //Se recorre la lista de hijos de 'tables'
            for ( int i = 0; i < list.size(); i++ ){
                //Se obtiene el elemento 'tabla'
                Element tabla = (Element) list.get(i);
                //Se obtiene el atributo 'nombre' que esta en el tag 'tabla'
                String nombreTabla = tabla.getAttributeValue("ID");
                //System.out.println( "Datos: " + nombreTabla );
                //Se obtiene la lista de hijos del tag 'tabla'
                List lista_campos = tabla.getChildren();
                //System.out.println("\tUsuario" );
                //Se recorre la lista de campos
                for ( int j = 0; j < lista_campos.size(); j++ ){
                    //Se obtiene el elemento 'campo'
                    Element campo = (Element)lista_campos.get( j );
                    String todo = campo.getText(); 
                    if(j==1)
                        if (todo.equals(clave))
                            return true;
                }
            }
    }catch ( IOException io ) {
        System.out.println( io.getMessage() );
    }catch ( JDOMException jdomex ) {
        System.out.println( jdomex.getMessage() );
    }
return false;  
}
    
    public String leerXml(String user){
        //Se crea un SAXBuilder para poder parsear el archivo
        String todo = "";
        SAXBuilder builder = new SAXBuilder();
        File xmlFile = new File(user+".xml" );
        try
        {
            //Se crea el documento a traves del archivo
            Document document = (Document) builder.build( xmlFile );
            //Se obtiene la raiz 'tables'
            Element rootNode = document.getRootElement();
            //Se obtiene la lista de hijos de la raiz 'tables'
            List list = rootNode.getChildren( "Datos" );
            //Se recorre la lista de hijos de 'tables'
            for ( int i = 0; i < list.size(); i++ ){
                //Se obtiene el elemento 'tabla'
                Element tabla = (Element) list.get(i);
                //Se obtiene el atributo 'nombre' que esta en el tag 'tabla'
                String nombreTabla = tabla.getAttributeValue("ID");
                //System.out.println( "Datos: " + nombreTabla );
                //Se obtiene la lista de hijos del tag 'tabla'
                List lista_campos = tabla.getChildren();
                //System.out.println("\tUsuario" );
                //Se recorre la lista de campos
                for ( int j = 0; j < lista_campos.size(); j++ ){
                    //Se obtiene el elemento 'campo'
                    Element campo = (Element)lista_campos.get( j );
                    if(j==0)
                        todo = "Nombre: "+todo+campo.getText()+"\n";
                    if(j==3)
                        todo = todo+"Partidas Ganadas: "+campo.getText()+"\n";
                    if(j==4)    
                        todo = todo+"Partidas Perdidas: "+campo.getText()+"\n";
                    if(j==5)
                        todo = todo+"Partidas Jugadas: "+campo.getText()+"\n";
                    if(j==6)
                        todo = todo+"Partidas Abandonadas: "+campo.getText();
//                System.out.println(todo);
                }
            }
    }catch ( IOException io ) {
        System.out.println( io.getMessage() );
    }catch ( JDOMException jdomex ) {
        System.out.println( jdomex.getMessage() );
    }
System.out.println(todo);
    return todo;  
}
    
        public void agregarEstadistica(Pacman user ){
        //Se crea un SAXBuilder para poder parsear el archivo
        SAXBuilder builder = new SAXBuilder();
        File xmlFile = new File(user.getNombre()+".xml" );
        String nombreTabla="";
        String a="",b="",c="";
        int d=0,e=0,f=0,g=0;
        try
        {
            //Se crea el documento a traves del archivo
            System.out.println(user.getNombre()+user.getEstadistica().getPartidasAbandonadas());
        
            Document document = (Document) builder.build( xmlFile );
            //Se obtiene la raiz 'tables'
            Element rootNode = document.getRootElement();
            //Se obtiene la lista de hijos de la raiz 'tables'
            List list = rootNode.getChildren( "Datos" );
            //Se recorre la lista de hijos de 'tables'
            for ( int i = 0; i < list.size(); i++ ){
                //Se obtiene el elemento 'tabla'
                Element tabla = (Element) list.get(i);
                //Se obtiene el atributo 'nombre' que esta en el tag 'tabla'
                nombreTabla = tabla.getAttributeValue("ID");
                //System.out.println( "Datos: " + nombreTabla );
                //Se obtiene la lista de hijos del tag 'tabla'
                List lista_campos = tabla.getChildren();
                //System.out.println("\tUsuario" );
                //Se recorre la lista de campos
                for ( int j = 0; j < lista_campos.size(); j++ ){
                    //Se obtiene el elemento 'campo'
                    System.out.println(j);
                    Element campo = (Element)lista_campos.get( j );
                    if(j==0)
                        a=(campo.getText());
                    if(j==1)
                        b=(campo.getText());
                    if(j==2)
                        c=(campo.getText());
                    if(j==3)
                        d=(Integer.parseInt(campo.getText())+user.getEstadistica().getPartidasGanadas());
                    if(j==4)    
                        e=(Integer.parseInt(campo.getText())+user.getEstadistica().getPartidasPerdidas());
                    if(j==5)
                        f=(Integer.parseInt(campo.getText())+user.getEstadistica().getPartidasJugadas());
                    if(j==6){
                        g=(Integer.parseInt(campo.getText())+user.getEstadistica().getPartidasAbandonadas());
                    }
//                System.out.println(todo);
                }
            }
    }catch ( IOException io ) {
        System.out.println( io.getMessage() );
    }catch ( JDOMException jdomex ) {
        System.out.println( jdomex.getMessage() );
    }
        try{
            Element u = new Element("Usuario");
            Document doc = new Document(u);
            //doc.setRootElement(u);        
            Element staff = new Element("Datos");
            staff.setAttribute(new Attribute("ID", ""+nombreTabla));
            staff.addContent(new Element("Usuario").setText(a));
            staff.addContent(new Element("Clave").setText(b));
            staff.addContent(new Element("Correo").setText(c));
            staff.addContent(new Element("Ganadas").setText(""+d));
            staff.addContent(new Element("Perdidas").setText(""+e));
            staff.addContent(new Element("Jugadas").setText(""+f));
            staff.addContent(new Element("Abandonadas").setText(""+g));
            doc.getRootElement().addContent(staff);
            //new XMLOutputter().output(doc, System.out);
            XMLOutputter xmlOutput = new XMLOutputter();
            //display nice nice
            xmlOutput.setFormat(Format.getPrettyFormat());
            //xmlOutput.output(doc, new FileWriter("/home/meganiu/Descargas/"+ nombre +".xml"));
            xmlOutput.output(doc, new FileWriter(user.getNombre()+".xml"));
            System.out.println("Archivo salvado!");
      } catch (IOException io) {
        System.out.println(io.getMessage());
      }
        
}
    
    public boolean validarNombre (String nombre){ //Validacion del nombre del archivo
//        SAXBuilder builder = new SAXBuilder();
        File f = new File(nombre+".xml");
        if(f.exists())
            return true;
        else
            return false;
    }
    

    public void crearXML(String nombre, String clave, String correo) {
        //static int n = 1; TRANSFORMAR PARA HACER UNA ID PARA CADA USUARIO
        try{
            Element user = new Element("Usuario");
            Document doc = new Document(user);
            //doc.setRootElement(u);        
            Element staff = new Element("Datos");
            staff.setAttribute(new Attribute("ID", ""+ID++));
            staff.addContent(new Element("Usuario").setText(nombre));
            staff.addContent(new Element("Clave").setText(clave));
            staff.addContent(new Element("Correo").setText(correo));
            staff.addContent(new Element("Ganadas").setText("0"));
            staff.addContent(new Element("Perdidas").setText("0"));
            staff.addContent(new Element("Jugadas").setText("0"));
            staff.addContent(new Element("Abandonadas").setText("0"));
            doc.getRootElement().addContent(staff);
            //new XMLOutputter().output(doc, System.out);
            XMLOutputter xmlOutput = new XMLOutputter();
            //display nice nice
            xmlOutput.setFormat(Format.getPrettyFormat());
            //xmlOutput.output(doc, new FileWriter("/home/meganiu/Descargas/"+ nombre +".xml"));
            xmlOutput.output(doc, new FileWriter(nombre+".xml"));
            System.out.println("Archivo salvado!");
      } catch (IOException io) {
        System.out.println(io.getMessage());
      }
    } // FIN DEL METODO CREAR_XML
        
    public int[][] LeerTxt(String x) throws FileNotFoundException{
        File archivo = new File(x+".txt");
        Scanner lector = new Scanner (archivo);
        int dato[][] = new int[33][57];
        try{
            for(int i=0; i<32; i++){
                for(int j=0; j<56; j++){
                    dato[i][j] = lector.nextInt();
                }
            }
        } catch (Exception io) {
        System.out.println(io.getMessage());
        }
    return dato;
    }//FIN METODO LEER
    
    public static boolean validarCorreo (String correo){
        Pattern patron= Pattern.compile(patronEmail);
        Matcher matcher= patron.matcher(correo);
        return matcher.matches();
    }

       
}//FIN DE CLASE ARCHIVOS

