import accidentes.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // void lista opciones
    public static void opciones() {
        System.out.println("1. La marca más vendida");
        System.out.println("2. La Marca de Carros con más incidentes");
        System.out.println("3. El país de Origen más común y cuántos carros tiene");
        System.out.println("4. Mostrar los incidentes de cada dueño");

        System.out.println("5. Nueva marca ");
        System.out.println("6. Nuevo carro ");
        System.out.println("7. Nuevo dueño ");
        System.out.println("8. Nuevo incidente ");
        System.out.println("9. Nuevo comentario a un carro ");

        System.out.println("10. Salir ");
    }
    public static void main(String[] args) {

        boolean fin = false;
        Scanner letras = new Scanner(System.in);  // dos scanner para que no hayan problemas de lectura
        Scanner numeros = new Scanner(System.in);
        int opcion;

        // Listas

        ArrayList<Carro> carros = new ArrayList<>();
        ArrayList<Dueno> duenos = new ArrayList<>();
        ArrayList<Incidente> incidentes = new ArrayList<>();
        ArrayList<Marca> marcas = new ArrayList<>();

        // Datos base

        // MARCAS
        Marca m1 = new Marca(1, "Chevrolet", "USA");
        Marca m2 = new Marca(2, "BMW", "Alemania");
        Marca m3 = new Marca(3, "Mazda", "Japon");
        Marca m4 = new Marca(4, "Hyundai", "Korea");
        Marca m5 = new Marca(5, "Mercedes", "Alemania");

        marcas.add(m1); marcas.add(m2); marcas.add(m3); marcas.add(m4); marcas.add(m5);

        // CARROS                                                                       agrego carros a marcas
        Carro c1 = new Carro("AAA111", "CLA200", 2024);     m5.agregarCarro(c1);
        Carro c2 = new Carro("BBB222", "Traverse", 2019);   m1.agregarCarro(c2);
        Carro c3 = new Carro("CCC333", "320i", 2018);       m2.agregarCarro(c3);
        Carro c4 = new Carro("DDD444", "X1", 2020);         m2.agregarCarro(c4);
        Carro c5 = new Carro("EEE555", "Mazda 3", 2022);    m3.agregarCarro(c5);
        Carro c6 = new Carro("FFF666", "CX-5", 2021);       m3.agregarCarro(c6);
        Carro c7 = new Carro("GGG777", "Mazda 2", 2020);    m3.agregarCarro(c7);
        Carro c8 = new Carro("HHH888", "CX-30", 2023);      m3.agregarCarro(c8);
        Carro c9  = new Carro("III999", "Accent", 2022);    m4.agregarCarro(c9);
        Carro c10 = new Carro("JJJ111", "X4", 2020);        m2.agregarCarro(c10);
        Carro c11 = new Carro("KKK222", "C43S", 2024);      m5.agregarCarro(c11);

        carros.add(c1); carros.add(c2); carros.add(c3); carros.add(c4);
        carros.add(c5); carros.add(c6); carros.add(c7); carros.add(c8);
        carros.add(c9); carros.add(c10); carros.add(c11);

        // DUEÑOS
        Dueno d1 = new Dueno(1010, "Laura", "Méndez", "3157704411"); // Mazda (2)
        Dueno d2 = new Dueno(2020, "Carlos", "Núñez", "3208891002"); // Chevrolet (1)
        Dueno d3 = new Dueno(3030, "Diana", "Rincón", "3007608721"); // Mazda (1)
        Dueno d4 = new Dueno(4040, "Jorge", "Arias",  "3112349090"); // BMW (3)
        Dueno d5 = new Dueno(5050, "Sofía", "Pardo",  "3019005550"); // Hyundai (1)
        Dueno d6 = new Dueno(6060, "Jaime", "jimenez",  "3145407765"); // Mercedes (1)

        duenos.add(d1); duenos.add(d2); duenos.add(d3); duenos.add(d4); duenos.add(d5); duenos.add(d6);

        // Vincular Carros con Dueños
        c5.vincularDueno(d1);
        c6.vincularDueno(d1);
        c7.vincularDueno(d3);
        c2.vincularDueno(d2);
        c3.vincularDueno(d4);
        c4.vincularDueno(d4);
        c10.vincularDueno(d4);
        c9.vincularDueno(d5);
        c1.vincularDueno(d6);

        // COMENTARIOS
        c5.agregarComentario("Muy suave en ciudad.", "2024-02-12");
        c6.agregarComentario("Gran desempeño en carretera.", "2024-03-03");
        c3.agregarComentario("Manejo deportivo pero hay mejores", "2024-01-15");
        c1.agregarComentario("Alto consumo y muyy rapido", "2024-02-27");
        c9.agregarComentario("Poco consumo.", "2024-05-10");

        // INCIDENTES
        Incidente i1 = new Incidente(1, "Choque leve", "2024-01-05", "315-770-4411"); // d1 -> Mazda
        Incidente i2 = new Incidente(2, "Rayón",         "2024-02-19", "315-770-4411"); // d1 -> Mazda
        Incidente i3 = new Incidente(3, "Pinchazo",      "2024-03-09", "315-770-4411"); // d1 -> Mazda
        Incidente i4 = new Incidente(4, "Choque grave",  "2024-04-22", "300-660-7721"); // d3 -> Mazda

        Incidente i5 = new Incidente(5, "Golpe lateral", "2024-05-14", "311-234-9090"); // d4 -> BMW
        Incidente i6 = new Incidente(6, "Vidrio roto",   "2024-06-01", "311-234-9090"); // d4 -> BMW

        Incidente i7 = new Incidente(7, "Toque leve",    "2024-02-03", "320-889-1002"); // d2 -> Chevrolet

        incidentes.add(i1); incidentes.add(i2); incidentes.add(i3); incidentes.add(i4);
        incidentes.add(i5); incidentes.add(i6); incidentes.add(i7);

        // Relacionar Incidentes con Dueños
        d1.agregarIncidente(i1);
        d1.agregarIncidente(i2);
        d1.agregarIncidente(i3);
        d3.agregarIncidente(i4);
        d4.agregarIncidente(i5);
        d4.agregarIncidente(i6);
        d2.agregarIncidente(i7);

        // fin datos

        //Inicio menu de consultas y datos
        while (!fin) {
            opciones();
            System.out.print("Seleccione una opción: ");
            opcion = numeros.nextInt();

            switch (opcion) {
                case 1:
                    // Marca más vendida
                    Marca masVendida = null;
                    int maxCarros = 0;
                    for (Marca m : marcas) {
                        if (m.getCarros().size() > maxCarros) {
                            maxCarros = m.getCarros().size();
                            masVendida = m;
                        }
                    }
                    if (masVendida != null) {
                        System.out.println("La marca más vendida es: " + masVendida.getNombre() + " con " + maxCarros + " carros.");
                    }
                    break;
                case 2:
                    // Marca con más incidentes
                    System.out.println("NO FUI CAPAZ, SOY IDIOTA");
                    break;
                case 3:
                    // País de origen más común y cuántos carros tiene
                    String paisComun = null;
                    int maxCarrosPais = 0;
                    for (int i = 0; i < marcas.size(); i++) {
                        String paisActual = marcas.get(i).getPais();
                        int totalCarros = 0;
                        for (int j = 0; j < marcas.size(); j++) {
                            if (marcas.get(j).getPais().equals(paisActual)) {
                                totalCarros += marcas.get(j).getCarros().size();
                            }
                        }
                        if (totalCarros > maxCarrosPais) {
                            maxCarrosPais = totalCarros;
                            paisComun = paisActual;
                        }
                    }
                    if (paisComun != null) {
                        System.out.println("El país de origen más común es: " + paisComun + " con " + maxCarrosPais + " carros.");
                    }
                    break;
                case 4:
                    // Mostrar los incidentes de cada dueño
                    for (Dueno d : duenos) {
                        System.out.println("Dueño: " + d.getNombre() + " " + d.getApellido());
                        if (d.getIncidentes().isEmpty()) {
                            System.out.println("  Sin incidentes.");
                        } else {
                            for (Incidente i : d.getIncidentes()) {
                                System.out.println("Incidente: " + i.getTipoIncidente() + " - Fecha: " + i.getFechaIncidente());
                            }
                        }
                    }
                    break;
                case 5:
                    // Nueva marca
                    System.out.print("Nombre de la marca: ");
                    String nombreMarca = letras.nextLine();
                    System.out.print("País de origen: ");
                    String paisMarca = letras.nextLine();
                    int idMarca = marcas.size() + 1;
                    Marca nuevaMarca = new Marca(idMarca, nombreMarca, paisMarca);
                    marcas.add(nuevaMarca);
                    System.out.println("Marca agregada. ID asignado: " + idMarca);
                    break;
                case 6:
                    // Nuevo carro
                    System.out.print("Placa: ");
                    String placa = letras.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = letras.nextLine();
                    System.out.print("Año: ");
                    int ano = numeros.nextInt();
                    System.out.print("ID de la marca: ");
                    int idMarcaCarro = numeros.nextInt();
                    Marca marcaCarro = null;
                    for (Marca m : marcas) {
                        if (m.getId() == idMarcaCarro) {
                            marcaCarro = m;
                            break;
                        }
                    }
                    if (marcaCarro != null) {
                        Carro nuevoCarro = new Carro(placa, modelo, ano);
                        marcaCarro.agregarCarro(nuevoCarro);
                        carros.add(nuevoCarro);
                        System.out.print("Ingrese la cédula del dueño a asignar: ");
                        long cedulaDueno = numeros.nextLong();
                        boolean duenoEncontrado = false;
                        for (Dueno d : duenos) {
                            if (d.getCedula() == cedulaDueno) {
                                nuevoCarro.vincularDueno(d);
                                duenoEncontrado = true;
                                System.out.println("Carro agregado y asignado al dueño.");
                                break;
                            }
                        }
                        if (!duenoEncontrado) {
                            System.out.println("Carro agregado. Dueño no encontrado, no se asignó.");
                        }
                    } else {
                        System.out.println("Marca no encontrada.");
                    }
                    break;
                case 7:
                    // Muevo dueño
                    System.out.print("Cédula: ");
                    long cedula = numeros.nextLong();
                    System.out.print("Nombre: ");
                    String nombreDueno = letras.nextLine();
                    System.out.print("Apellido: ");
                    String apellidoDueno = letras.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = letras.nextLine();
                    Dueno nuevoDueno = new Dueno(cedula, nombreDueno, apellidoDueno, telefono);
                    duenos.add(nuevoDueno);
                    System.out.println("Dueño agregado.");
                    break;
                case 8:
                    // Nuevo incidente
                    System.out.print("ID incidente: ");
                    long idIncidente = numeros.nextLong();
                    System.out.print("Descripción: ");
                    String descIncidente = letras.nextLine();
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    String fechaIncidente = letras.nextLine();
                    System.out.print("Teléfono del dueño: ");
                    String telIncidente = letras.nextLine();
                    Dueno duenoIncidente = null;
                    for (Dueno d : duenos) {
                        if (d.getTelefono().equals(telIncidente)) {
                            duenoIncidente = d;
                            break;
                        }
                    }
                    if (duenoIncidente != null) {
                        Incidente nuevoIncidente = new Incidente(idIncidente, descIncidente, fechaIncidente, telIncidente);
                        incidentes.add(nuevoIncidente);
                        duenoIncidente.agregarIncidente(nuevoIncidente);
                        System.out.println("Incidente agregado y relacionado con el dueño.");
                    } else {
                        System.out.println("Teléfono no encontrado. No se agregó el incidente.");
                    }
                    break;
                case 9:
                    // Nuevo comentario a un carro
                    System.out.print("Placa del carro: ");
                    String placaComentario = letras.nextLine();
                    boolean encontrado = false;
                    for (Carro c : carros) {
                        if (c.getPlaca().equals(placaComentario)) {
                            System.out.print("Comentario: ");
                            String comentario = letras.nextLine();
                            System.out.print("Fecha (YYYY-MM-DD): ");
                            String fechaComentario = letras.nextLine();
                            c.agregarComentario(comentario, fechaComentario);
                            encontrado = true;
                            System.out.println("Comentario agregado.");
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Carro no encontrado.");
                    }
                    break;

                case 10:
                    fin = true;
                    System.out.println("Fué un placer mi señor");
                    break;
                default:
                    System.out.println("Lo que puso no es está acá rey.");
            }
            System.out.println();
        }

    }
}