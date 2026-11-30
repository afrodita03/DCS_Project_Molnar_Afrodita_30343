package UVS_Fuzzy;

import java.util.ArrayList;

import Components.Activation;
import Components.Condition;
import Components.GuardMapping;
import Components.PetriNet;
import Components.PetriNetWindow;
import Components.PetriTransition;
import DataObjects.DataFuzzy;
import DataOnly.PlaceNameWithWeight;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

public class Roundabout {
    static final int NETWORK_PORT = 1089;

    public static void main(String[] args) {
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = createPetriNet();
        frame.setVisible(true);
    }

    static PetriNet createPetriNet() {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Roundabout";
        pn.NetworkPort = NETWORK_PORT;
        pn.Delay = 1000;

        Lane2.addPlace(pn, "P_i1");
        Lane2.addPlace(pn, "P_i2");
        Lane2.addPlace(pn, "P_i3");

        Lane2.addPlace(pn, "L1");
        Lane2.addPlace(pn, "L2");
        Lane2.addPlace(pn, "L3");

        Lane2.addPlace(pn, "E1");
        Lane2.addPlace(pn, "E2");
        Lane2.addPlace(pn, "E3");

        Lane2.addFuzzyMove(pn, "t1", "P_i1", "L1");
        Lane2.addFuzzyMove(pn, "t2", "P_i2", "L2");
        Lane2.addFuzzyMove(pn, "t3", "P_i3", "L3");

        Lane2.addPlace(pn, "L1L2");
        Lane2.addPlace(pn, "L1L2L3");
        Lane2.addPlace(pn, "P_out1");
        Lane2.addPlace(pn, "P_out2");
        Lane2.addTransfer(pn, "P_out3", Lane2.NETWORK_PORT, "P_R");
        Lane2.addConstant(pn, "C_033", 0.33F);

        Lane2.addMerge(pn, "t12", "L1", "L2", "L1L2");
        Lane2.addMerge(pn, "t4", "L1L2", "L3", "L1L2L3");

        PetriTransition split = new PetriTransition(pn);
        split.TransitionName = "T5";
        split.InputPlaceName.add("L1L2L3");
        split.Delay = 0;

        GuardMapping splitGuard = new GuardMapping();
        splitGuard.condition = new Condition(split, "L1L2L3", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> inputs = new ArrayList<>();
        inputs.add(new PlaceNameWithWeight("L1L2L3", 1F));
        inputs.add(new PlaceNameWithWeight("C_033", 1F));

        splitGuard.Activations.add(product(split, inputs, "E1"));
        splitGuard.Activations.add(product(split, inputs, "E2"));
        splitGuard.Activations.add(product(split, inputs, "E3"));
        
        split.GuardMappingList.add(splitGuard);
        pn.Transitions.add(split);

        Lane2.addFlow(pn, "t5", "E1", "P_out1", TransitionOperation.Move);
        Lane2.addFlow(pn, "t6", "E2", "P_out2", TransitionOperation.Move);
        Lane2.addFlow(pn, "t7", "E3", "P_out3", TransitionOperation.SendOverNetwork);
        return pn;
    }

    private static Activation product(PetriTransition transition, ArrayList<PlaceNameWithWeight> inputs, String output) {
        return new Activation(inputs, TransitionOperation.Prod_Fuzzy, output, transition) {
            @Override
            public void Activate() throws CloneNotSupportedException {
                super.Activate();
                DataFuzzy result = (DataFuzzy) util.GetPetriObjectByName(output, transition.Parent.PlaceList);
                result.Value.GenerateFuzzyToken(result.Value.Value);
            }
        };
    }
}
