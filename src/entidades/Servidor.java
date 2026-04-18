package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {
    private Modelo modelo = new Modelo();

    public void operar(int puerto) throws Exception {
        DatagramSocket socket = new DatagramSocket(puerto);
        System.out.println("Servidor Quiz corriendo en el puerto " + puerto);

        while(true) {
            byte[] bufferE = new byte[1024];
            DatagramPacket entrada = new DatagramPacket(bufferE, bufferE.length);
            socket.receive(entrada);

            String recibido = new String(entrada.getData(), 0, entrada.getLength()).trim();
            String[] partes = recibido.split("\\|");
            String respuestaServidor = "";

            if (partes[0].equals("NUEVA_PREGUNTA")) {
                respuestaServidor = modelo.obtenerPreguntaAleatoria();
            }
            else if (partes[0].equals("RESPUESTA")) {
                int id = Integer.parseInt(partes[1]);
                String respuestaCliente = partes[2];
                respuestaServidor = modelo.validarRespuesta(id, respuestaCliente);
            }

            // Devolver la respuesta al cliente
            byte[] buferS = respuestaServidor.getBytes();
            DatagramPacket salida = new DatagramPacket(buferS, buferS.length, entrada.getAddress(), entrada.getPort());
            socket.send(salida);
        }
    }
}