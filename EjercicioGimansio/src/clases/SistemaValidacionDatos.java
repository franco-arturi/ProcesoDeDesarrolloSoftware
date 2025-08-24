package clases;

public  class SistemaValidacionDatos {


        public static boolean validarNombre(String nombre) {
            return nombre.length() >= 3 && nombre.length() <= 20;

        }

        public static boolean validarContraseña(int contraseña) {
            return contraseña>99999 && contraseña<100000000;
        }

        public static boolean valiadarMatricula(int numero) {
            return numero >= 10000 && numero <= 99999;
        }

        public static boolean validarEmail(String email) {
            return email.contains("@") && email.contains(".");
        }

        public static boolean validarMedioPago(String medioPago) {
            return medioPago.equalsIgnoreCase("Efectivo") ||
                    medioPago.equalsIgnoreCase("Tarjeta") ||
                    medioPago.equalsIgnoreCase("MercadoPago");
        }

        public static boolean validarRepeticion(int repeticion) {
            return repeticion >= 3 && repeticion <= 25;
        }

        public static boolean validarTiempoDescanso(float tiempoDescanso) {
            return tiempoDescanso >= 0 && tiempoDescanso <= 5;
        }

        public static boolean validarPrecio(float precio) {
            return precio >= 1000 && precio <= 100000;
        }
}
