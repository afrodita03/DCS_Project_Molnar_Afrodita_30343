package UVS_Fuzzy;

import Components.PetriNet;
import Components.PetriNetWindow;
import Enumerations.TransitionOperation;

public class AlleyST {
    public static void main(String[] args) {
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = createPetriNet();
        frame.setVisible(true);
    }

    static PetriNet createPetriNet() {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Alley ST";
        pn.NetworkPort = 1090;
        pn.Delay = 1000;

        Lane2.addPlace(pn, "P_i");
        Lane2.addTransfer(pn, "P_out", Lane2.NETWORK_PORT, "P_st");
        Lane2.addFlow(pn, "t_send", "P_i", "P_out", TransitionOperation.SendOverNetwork);
        return pn;
    }
}
