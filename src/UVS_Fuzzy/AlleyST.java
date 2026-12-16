package UVS_Fuzzy;

import Components.*;
import DataObjects.*;
import DataOnly.*;
import Enumerations.*;

public class AlleyST {
    public static void main(String[] args) {

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Alley ST";
        pn.NetworkPort = 1090;
        pn.Delay = 1000;

        DataFuzzy P_i = new DataFuzzy();
        P_i.SetName("P_i");
        pn.PlaceList.add(P_i);

        DataTransfer P_out = new DataTransfer();
        P_out.SetName("P_out");
        P_out.Value = new TransferOperation("localhost", "1082", "P_st");
        pn.PlaceList.add(P_out);

        PetriTransition t_send = new PetriTransition(pn);
        t_send.TransitionName = "t_send";
        t_send.InputPlaceName.add("P_i");

        GuardMapping t_sendGuard = new GuardMapping();
        t_sendGuard.condition = new Condition(
                t_send, "P_i", TransitionCondition.NotNull);

        t_sendGuard.Activations.add(new Activation(
                t_send, "P_i",
                TransitionOperation.SendOverNetwork, "P_out"));

        t_send.GuardMappingList.add(t_sendGuard);
        t_send.Delay = 0;
        pn.Transitions.add(t_send);

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}