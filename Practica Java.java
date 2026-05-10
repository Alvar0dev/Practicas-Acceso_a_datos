//Enunciado: Escribe un método en Java que lea un archivo de texto llamado "alumnos.txt",
//convierta el nombre de cada alumno a mayúsculas y lo escriba en un nuevo archivo llamado
//"alumnos_procesados.txt". Si ocurre un error, debe registrarse debidamente.

public static void main(String[] args) {

    try(
        BufferedReader br (new FileReader(new File (origen.txt)));
        BufferedWritter bw (new FileWritter(new File (destino.txt)));
        ){
        String linea;
        while(linea = br.readLine() != null){
            bw.write(linea.toUpperCase);
            bw.newLine();
        }
        System.out.println("Procesamiento Completado")
    } catch (IOExceptcion e){
        e.printStackTrace();
        System.out.println("Error en el proceso")
    }
}

Ahora igual pero con un stream

public static void main(String[] args) {

    try(
        BufferedInputStream bis = new BufferedInputStream (new FileInputStream (new File ("origen.jpg")));
        BufferedOutputStream bos = new BufferedOutputStream (new FileOutputStream(new File ("destino.jpg")));
        ){
        byte[]contenedor = new byte[1024];
        int contador;

        while (((contador = bis.read(contenedor)))!=-1){
            bos.write(contenedor,0,contador);
        }
        } catch(IOException e){
            System.err.println("Error en la transferencia");
            e.printStackTrace();
        }
}


Ejercicio 2 JDBC

//Enunciado Actualiza en un 10% el precio de los productos de una categoria utilizando una consulta 
// parametrizada. Tras la actualizacion realiza una consulta SELECT para listar los productos afectados leyendo el ResultSet

2 C- P- E- R

public class GestorProductos{ 



private static final String URL = "jdbc:mysql://localhots:3306/tienda"
private static final String USER = "root"
private static final String PASS = "1234"

public void actualizarYConsultar(String categoria double porcentaje){

 // CONSULTAS

String update = "UPDATE producto SET precio = precio + (precio * (?/100)) FROM almacen WHERE caterogia = ?"

String query = "SELECT producto FROM almacen WHERE caterogia = ?"

try(

    //CONEXION
    conn = DriverManager.getConnection(URL,USER,PASS);
    PreparedStatement psUpdate = conn.PreparedStatement(update);
    PreparedStatement psQuery = conn.PreparedStatement(query);
    
    // EJECUCION UPDATE

    psUpdate.setDouble (1 , porcentaje);
    psUpdate.setString (2, categoria);
    int filasAfectadas = psUpdate.executeUpdate();
    System.out.println("Se han actualizado" + filasAfectadas);

    //EJECUCION CONSULTA

    psQuery.setString(1,categoria)

    try(ResultSet rs = psQuery.executeQuery();
        while (rs.next()){
            Sring nombre = rs.getString("nombre");
            double nuevoPrecio = rs.getint("precio")
            System.out.println("El nuevo precio de " + nombre + "es" + precio);
            
        }

    )
)
}
}


//Ejercicio JDBC

public void GestorPrecioProductos{

    public final String URL ="jdbc:mySQL://localhost900:/tienda"
    public final String USER ="root"
    public final String PASS ="secret"

    public void Conexion(String categoria int porcentaje){

        String sqlUpdate = "UPDATE producto SET precio = precio +(precio * (?/100)) FROM tienda WHERE categoria = ?";
        String sqlQuery = "SELECT producto WHERE categoria = ?";
    try(
        conn = DriverManager.getConnection(URL,USER,PASS);
        PreparedStatement psUpdate = conn.preparedstatement(sqlUpdate);
        PreparedStatement psQuery = conn.preparedstatement(sqlQuery);
        ){
        //EJECUCION UPDATE
        psUpdate.getint(1,porcentaje);
        psUpdate.getString(2,categoria);
        int filasAfectadas = psUpdate.executeUpdate();
        System.out.println("las filas modificadas han sido" + filasAfectadas);
        
        //EJECUCION SELECT
        psQuery.getString(1,categoria);
        try (ResultSet rs = psQuery.executeQuery()){
            while(rs.next()=!null)
            String producto =rs.getString("nombre");
            int precio =rs.getint("precio");
            System.out.println("El precio de" producto+ " ahora es " + precio +"€");
            }
    } catch (SQLException e){
        e.PrintStackTrace();
        System.err.println("Error en la conexion o transaccion" e.getMessage());
        }
    }
}


Ejercicio 4 Transacciones con ORM (Hibernate)

//Enunciado: Guarda un objeto Empleado en la base de datos de forma segura. Si hay un fallo asegurate de aplicar un rollback a
//transaccion

import org.hibernate.*

public class EmpleadoDAO{
    public void guardarEmpleadoSeguro (Empleado emp){
        //Instanciamos Session con SessionFactory
        // inic Transaction
    Session session = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = null;

    try{
}catch(HibernateException e){
    if (tx != null){
        tx.rollback();
    }
    e.printStackTrace();
}finally{
    sesion.close();
    }
}}


import org.Hibernate.*

public class EmpleadoDAO{
    public guardarEmpleado (Empleado e){
    Transaccion tx = null;
    sesion = Hibernate.getSessionFactory().openSession();
    try{
        tx = session.beginTransaccion();
        session.save(e)
    }catch(HibernateException e){
        if (tx =! null){
            tx.rollback();
        }
        e.printStackTrace();
        }   finally{
        session.close();
        }
    }
}

Ejercicio 5 BBOO Db4o (QBE y NaviveQuery);
 
//Enunciado en una base de datos Db4o realiza dos consultas.

//Primero utiliza QBE para buscar al alumno exacto llamado "Ana" . Despues,

//Usa una Native Query(NQ) para buscar a todos los alumnos que sean mayores de edad y tengan:
//Una nota media de 7


import.com.db4o.*;

public class ConsultasDb4o {

    Db4oEmbedded.openFile("alumnos.db4o")

     Allublic void buscarAlumnos(ObjectContainer db){
        //BUSQUEDA QBE

        //Creamos la plantilla vacia y rellenamos solo lo que queramos igualar
        Alumno filtro = new Alumno();
        filtro.setNombre("Ana");

        //Guardamos en un <Set general de Objetos>los objetos que coinciden con nuestro filtro
        
        ObjectSet<Alumno> Resultados = db.queryByExample(filtro);

        for(Alumno a: Resultados){
            System.out.println("Encontrada " + a.getNombre())
        }
        //BUSQUEDA NATIVE QUERY

        ObjectSet<Alumno> ResultadosNQ = db.query(new Predicate<Alumno>(){

            public boolean match(Alumno a){

                //Filtro de lo que buscamos aqui nos dara en la funcion si hay una coindidencia en bool
                return a.getEdad() >= 18 && a.getNotaMedia() >7;
            };
            });

            for (Alumno a : ResultadosNQ){
                System.out.println("Encontrado" + a.getNombre() + "Nota:" + a.getNotaMedia())
            }
        }


     }

Ejercicio 6 Bases de datos Nativas XML (exist-db)

//Escribe una consulta Xquery(FLWOR) que busque libros con un precio menos a 20€ 
// y los devuelva ordenados por autor en un nuevo nodo XML

(:Busqueda FLWOR en eXist-db :)

for $x in doc("biblioteca.xml")//libro
where $x/precio < 20
order by $x/autor
return
    <resultado>
        {$x/titulo}
    </resultado>



Ejercicio 2 XML con JAXB

//Dado un fichero XML consecionario.xml utiliza JAXB para el deserializado a objetos Java y mostrar 
//la matricula de cada coche.

C- Contexto
U -