package Agentes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.CyclicBarrier;

import jade.core.Agent;
import jade.core.behaviours.Behaviour;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

//Freddy
public class Agente2 extends Agent{
    @Override
    protected void setup() {
        System.out.println("Emisor: Agente listo. Iniciando generación de IA.");
        addBehaviour(new Comportamiento());
    }

    class Comportamiento extends CyclicBehaviour{
        private String prompt = "Hola que opinas de los humanos?";

        @Override
        public void action() {
            String respuestaOllama = ejecutarScriptPython(prompt);

            if (respuestaOllama != null && !respuestaOllama.isEmpty()){
                ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                msg.addReceiver(new jade.core.AID("Jason", jade.core.AID.ISLOCALNAME));
                msg.setContent(respuestaOllama);
                send(msg);
                System.out.println("\u001B[31m +Freddy: \u001B[0m "+ respuestaOllama );
                
                ACLMessage reply = blockingReceive();

                if (reply != null) {
                    prompt = reply.getContent();
                }
            }else{
                System.out.println("Algo valió vrg :c");
            }
        }



        private String ejecutarScriptPython(String prompt) {
            StringBuilder output = new StringBuilder();
            
            try {
                String pythonExecutable = "./.env/Scripts/python.exe"; 
                
                String scriptPath = "ollama_gateway.py";
                
                // Creamos el comando completo
                String[] command = {pythonExecutable, scriptPath, "\"" + prompt + "\""}; 
                
                // Iniciamos el proceso
                Process p = Runtime.getRuntime().exec(command);
                
                // 3. Captura la Salida Estándar (stdout)
                // Esta es la respuesta que el script de Python imprime con 'print(respuesta_ia)'
                BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line).append("\n");
                }
                
                // Captura la Salida de Error (stderr) para depuración
                // Esto capturará los errores (como los de conexión a Ollama)
                BufferedReader errorReader = new BufferedReader(new InputStreamReader(p.getErrorStream()));
                String errorLine;
                while ((errorLine = errorReader.readLine()) != null) {
                    System.err.println("PYTHON ERROR (stderr): " + errorLine);
                }

                // Esperamos a que el proceso termine y obtenemos el código de salida
                int exitVal = p.waitFor(); 
                if (exitVal != 0) {
                    System.err.println("El script Python terminó con código de error: " + exitVal);
                    return null; // Falló la ejecución del script
                }

            } catch (IOException e) {
                System.err.println("Error de I/O al ejecutar el comando (¿Ruta de Python/Script incorrecta?): " + e.getMessage());
                return null;
            } catch (InterruptedException e) {
                System.err.println("El proceso de Python fue interrumpido.");
                Thread.currentThread().interrupt();
                return null;
            }
            
            // 4. Retorna el texto capturado
            return output.toString().trim();
        }

    }
}
