import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        //1 motor principal del conversor
        Scanner tecladoOpcionUsuario = new Scanner(System.in);
        int opcion = 0;
        double montoAConvertir = 0;
        String monedaBase = "";
        String monedaDestino = "";
        ConsultaAPI consulta = new ConsultaAPI();
        while (opcion != 2) {
            //(mensajes del menú)
            System.out.println("***************************************************************** \n");
            System.out.println("Bienvenido a su conversor de Monedas. Elija la opción que desea");
            System.out.println("1. Usar el conversor de Monedas");
            System.out.println("2. Salir del Sistema");
            System.out.println("*****************************************************************2");
            try {
                        opcion = Integer.parseInt(tecladoOpcionUsuario.nextLine());
                        if (opcion == 2) {
                            System.out.println("Muchas gracias por usar el Servicio");
                        } else if (opcion == 1) {
                            System.out.println("*****************************************************************");
                            System.out.println("Bienvenido a su conversor de Monedas. Elija la opción que desea");
                            System.out.println("1. Convertir de Pesos [ARS] a Dólares [USD]");
                            System.out.println("2. Convertir de Dólares [USD] a Pesos [ARS]");
                            System.out.println("3. Convertir de Reales [BRL] a Dólares [USD]");
                            System.out.println("4. Convertir de Dólares [USD] a Reales [BRL]");
                            System.out.println("5. Convertir de Guaraníes [PYG]  a Dólares [USD]");
                            System.out.println("6. Convertir Dólares [USD] a  Guaraníes [PYG]");
                            System.out.println("7. Convertir de Pesos [ARS] a Reales [BRL]");
                            System.out.println("8. Convertir de Reales [BRL] a Pesos [ARS]");
                            System.out.println("9. Volver al menú anterior");
                            System.out.println("*****************************************************************");
                            int opcionSwtich = Integer.parseInt(tecladoOpcionUsuario.nextLine());
                            switch (opcionSwtich) {
                                case 1:
                                    monedaBase = "ARS";
                                    monedaDestino = "USD";
                                    break;

                                case 2:
                                    monedaBase = "USD";
                                    monedaDestino = "ARS";
                                    break;

                                case 3:
                                    monedaBase = "BRL";
                                    monedaDestino = "USD";
                                    break;

                                case 4:
                                    monedaBase = "USD";
                                    monedaDestino = "BRL";
                                    break;

                                case 5:
                                    monedaBase = "PYG";
                                    monedaDestino = "USD";
                                    break;

                                case 6:
                                    monedaBase = "USD";
                                    monedaDestino = "PYG";
                                    break;

                                case 7:
                                    monedaBase = "ARS";
                                    monedaDestino = "BRL";
                                    break;

                                case 8:
                                    monedaBase = "BRL";
                                    monedaDestino = "ARS";
                                    break;

                                case 9:
                                    break;

                                default:
                                    System.out.println("Por favor elija una opción correcta");
                                    continue;
                            }

                            if (opcionSwtich >= 1 && opcionSwtich <= 8) {
                                MonedaDTO datos = consulta.buscarTasa(monedaBase, monedaDestino);
                                // Fíjate que aquí uso la tasa que viene DIRECTO de la API
                                Monedas monedaDeTrabajo = new Monedas(datos.base_code(), datos.conversion_rate());
                                System.out.println("¿Cuál es el monto que desea convertir?");
                                montoAConvertir = Double.parseDouble(tecladoOpcionUsuario.nextLine());
                                // Monto * Tasa de conversión que nos dio la API
                                double resultado = monedaDeTrabajo.calcularConversion(montoAConvertir);
                                System.out.println("*****************************************************************");
                                System.out.println("La cantidad de " + String.format("%.2f", montoAConvertir) + " [" + monedaBase + "] " +
                                        "Son " + String.format("%.2f", resultado) + " [" + monedaDestino + "]");
                                System.out.println("***************************************************************** \n");

                            }
                        }

            } catch (RuntimeException e) {
                System.out.println("Error en la API " + e.getMessage());
                System.out.println("No se pudo realizar la conversion en este momento. Vuelva a Intentarlo");
            } catch (Exception e) {
                System.out.println("*****************************************************************");
                System.out.println("ERROR: Entrada inválida. Por favor, use números y no letras.");
                System.out.println("*****************************************************************");
            }

            }
        }

    }
