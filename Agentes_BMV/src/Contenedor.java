import jade.wrapper.AgentContainer;
import jade.wrapper.StaleProxyException;
import Agentes.*;
import jade.core.Profile;
import jade.core.ProfileImpl;

public class Contenedor {
    AgentContainer agentContainer;
    public void contenedor(){
        jade.core.Runtime runtime = jade.core.Runtime.instance();
        Profile p = new ProfileImpl(null, 1099, null);
        agentContainer = runtime.createMainContainer(p);
        agregarAgentes();
    }

    private void agregarAgentes() {
        try {
            agentContainer.createNewAgent("Freddy", Agente2.class.getName(), null).start();
            agentContainer.createNewAgent("Jason", Agente1.class.getName(), null).start();
        } catch (StaleProxyException e) {
            e.printStackTrace();
        }
    }
}
