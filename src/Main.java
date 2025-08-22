import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Gestor de usuario CRUD
        Scanner sc = new Scanner(System.in);
        ArrayList<Usuario> usuarios = new ArrayList<>();

        int i = 0;
        int id = 0;
        int opcion = 0;
        String nombre = "";
        String nombreActualizado="";
        boolean validator= false;


        do{


            System.out.println("1- Create Usuario");
            System.out.println("2- Read Usuario");
            System.out.println("3- Update Usuario");
            System.out.println("4- Delete Usuario");
            System.out.println("5- Salir");
            opcion = sc.nextByte();
            sc.nextLine();



            switch (opcion){

                case 1: ///Create

                    System.out.println("Ingresa Nombre de Usuario");
                    nombre = sc.nextLine();
                    usuarios.add(new Usuario(id,nombre));
                    id++;
                    break;

                case 2: ///Read
                    System.out.println("Usuarios:");
                    for (Usuario mostrarUsuarios : usuarios){
                        System.out.println(mostrarUsuarios);
                    }

                    break;

                case 3: ///Update


                    System.out.println("Ingrese el nombre de la persona que quiere actualizar");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese el nombre deseado: ");
                    nombreActualizado = sc.nextLine();

                    for(Usuario coincidencia : usuarios){
                        if(coincidencia.getNombre().equals(nombre)){
                            usuarios.get(i).setNombre(nombreActualizado);
                            validator = true;
                        }
                        i++;
                    }

                    if(!validator){
                        System.out.println("No se encontro ningun nombre de Usuario registrado con ese nombre");
                    }else{
                        System.out.println("El usuario se Actualizo correctamente");
                    }

                    break;


                case 4: ///Delete

                    System.out.println("Ingresa el ID de la persona que quiere borrar: ");
                    i = sc.nextByte();

                    if(i > 0 && i<= usuarios.size()){                   //Valida que el ID este entre los ID ingresados
                        for(int j =0; j<usuarios.size();j++){           //
                            if(usuarios.get(j).getId() == i){
                                usuarios.remove(j);
                                validator = true;
                                break;
                            }
                        }
                        if(validator){
                            System.out.println("El usuario se Elimino correctamente");
                        }else{
                            System.out.println("No se encontro ningun nombre de Usuario registrado con ese nombre");
                        }
                    }else{
                        System.out.println("Ingrese un ID correcto");
                    }

                    break;

                case 5: ///Salir

                    System.out.println(" Saliendo...");

                    break;


                default:
                    System.out.println("ERROR Opcion incorrecta.");
                    break;
            }

        }while (opcion != 5);

    }
}