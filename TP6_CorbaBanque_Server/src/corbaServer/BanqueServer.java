package corbaServer;

import java.util.Properties;
import javax.naming.Context;
import javax.naming.InitialContext;
import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import service.BanqueImpl;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            Properties props = new Properties();
            props.put("org.omg.CORBA.ORBInitialPort", "900");
            ORB orb = ORB.init(args, props);

            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            BanqueImpl servant = new BanqueImpl();

            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(servant);

            Context ctx = new InitialContext();
            ctx.rebind("BanqueService", ref);

            System.out.println("Serveur bancaire prêt et enregistré dans l'annuaire sur le port 900.");

            orb.run();

        } catch (Exception e) {
            System.err.println("Erreur lors du démarrage du serveur bancaire : " + e.getMessage());
        }
    }
}
