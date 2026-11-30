package UVS_Fuzzy;

import Components.PetriNet;
import Components.PetriNetWindow;
import Enumerations.TransitionOperation;

public class ExitLane2 {
    public static void main(String[] args) {
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = createPetriNet();
        frame.setVisible(true);
    }

    static PetriNet createPetriNet() {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Exit Lane 2";
        pn.NetworkPort = 1086;
        pn.Delay = 1000;

        Lane2.addPlace(pn, "P_i");
        Lane2.addPlace(pn, "P_moved");
        Lane2.addTransfer(pn, "P_Exit2", Roundabout.NETWORK_PORT, "P_i1");
        Lane2.addFuzzyMove(pn, "t_1", "P_i", "P_moved");
        Lane2.addFlow(pn, "t_send", "P_moved", "P_Exit2", TransitionOperation.SendOverNetwork);
        return pn;
    }
}
