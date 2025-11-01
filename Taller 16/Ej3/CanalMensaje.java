package Ej3;

 interface CanalMensaje {
     void enviar(String mensaje);
 }

class EmailCanal implements CanalMensaje {
     public void enviar(String m){ System.out.println("EMAIL "+m); }
 }

class SmsCanal implements CanalMensaje {
     public void enviar(String m){ System.out.println("SMS "+m); }
 }

class PushCanal implements CanalMensaje {
     public void enviar(String m){ System.out.println("PUSH "+m); }
 }

class Mensajero {
    public void enviarPor(CanalMensaje canal, String msg){ canal.enviar(msg); }
}

