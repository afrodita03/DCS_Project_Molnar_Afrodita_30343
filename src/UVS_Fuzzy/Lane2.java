package UVS_Fuzzy;

import Components.Activation;
import Components.Condition;
import Components.GuardMapping;
import Components.PetriNet;
import Components.PetriNetWindow;
import Components.PetriTransition;
import DataObjects.DataFuzzy;
import DataObjects.DataTransfer;
import DataOnly.FLRS;
import DataOnly.FV;
import DataOnly.Fuzzy;
import DataOnly.PlaceNameWithWeight;
import DataOnly.TransferOperation;
import Enumerations.FZ;
import Enumerations.LogicConnector;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;
import java.util.ArrayList;
import java.util.List;

public class Lane2 {
    public static final int NETWORK_PORT = 1082;
    private static final int INTERSECTION_PORT = 1080;
    private static final String TRAFFIC_LIGHT_PLACE = "P_TL";

    public static void main(String[] args) {
        PetriNet pn = createPetriNet();
        System.out.println("Fuzzy Lane 2 ready to send to intersection P_i2 on port " + INTERSECTION_PORT);
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }

    static PetriNet createPetriNet() {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Lane 2";
        pn.NetworkPort = NETWORK_PORT;
        pn.Delay = 1000;
        pn.NonBooking = true;

        addPlace(pn, "P_R");
        addPlace(pn, "P_st");
        addPlace(pn, "P_l");
        addPlace(pn, "lane");
        addPlace(pn, "P_sup");
        addPlace(pn, TRAFFIC_LIGHT_PLACE).SetValue(new Fuzzy(-1F));
        addConstant(pn, "green", 0F);
        addTransfer(pn, "P_out", INTERSECTION_PORT, "P_i2");

        addMerge(pn, "t_in", "P_R", "P_st", "P_l");
        addFuzzyMove(pn, "t_send", "P_l", "lane", "P_sup");

        PetriTransition tOut = new PetriTransition(pn);
        tOut.TransitionName = "t_out";
        tOut.InputPlaceName.add("lane");

        Condition hasTraffic = new Condition(
                tOut, "lane", TransitionCondition.NotNull);
        Condition isGreen = new Condition(
                tOut, TRAFFIC_LIGHT_PLACE, TransitionCondition.Equal, "green");
        hasTraffic.SetNextCondition(LogicConnector.AND, isGreen);

        GuardMapping outGuard = new GuardMapping();
        outGuard.condition = hasTraffic;
        outGuard.Activations.add(new Activation(
                tOut, "lane", TransitionOperation.SendOverNetwork, "P_out"));
        tOut.GuardMappingList.add(outGuard);
        tOut.Delay = 5;
        pn.Transitions.add(tOut);

        return pn;
    }

    private static final FLRS ADDITION_RULES = new FLRS(
            new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),
            new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),
            new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),
            new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),
            new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL), new FV(FZ.PL)
    );

    private static final FLRS MOVE_RULES = new FLRS(
            new FV(FZ.NL, FZ.NL), new FV(FZ.NM, FZ.NM), new FV(FZ.ZR, FZ.ZR),
            new FV(FZ.PM, FZ.PM), new FV(FZ.PL, FZ.PL)
    );

    static DataFuzzy addPlace(PetriNet pn, String name) {
        DataFuzzy place = new DataFuzzy();
        place.SetName(name);
        pn.PlaceList.add(place);
        return place;
    }

    static void addConstant(PetriNet pn, String name, float value) {
        DataFuzzy constant = new DataFuzzy();
        constant.SetName(name);
        constant.SetValue(new Fuzzy(value));
        pn.ConstantPlaceList.add(constant);
    }

    static void addTransfer(PetriNet pn, String name, int port, String destination) {
        DataTransfer transfer = new DataTransfer();
        transfer.SetName(name);
        transfer.Value = new TransferOperation("localhost", String.valueOf(port), destination);
        pn.PlaceList.add(transfer);
    }

    static void addMerge(PetriNet pn, String name, String first, String second, String output) {
        addRuleTransition(pn, name, ADDITION_RULES, List.of(first, second), output);
    }

    static void addFuzzyMove(PetriNet pn, String name, String input, String... outputs) {
        addRuleTransition(pn, name, MOVE_RULES, List.of(input), outputs);
    }

    static void addFlow(PetriNet pn, String name, String input, String output, TransitionOperation operation) {
        PetriTransition transition = new PetriTransition(pn);
        transition.TransitionName = name;
        transition.InputPlaceName.add(input);
        transition.Delay = 0;

        GuardMapping guard = new GuardMapping();
        guard.condition = new Condition(transition, input, TransitionCondition.NotNull);
        guard.Activations.add(new Activation(transition, input, operation, output));
        transition.GuardMappingList.add(guard);
        pn.Transitions.add(transition);
    }

    private static void addRuleTransition(PetriNet pn, String name, FLRS rules,
                                          List<String> inputs, String... outputs) {
        PetriTransition transition = new PetriTransition(pn);
        transition.TransitionName = name;
        transition.InputPlaceName.addAll(inputs);
        transition.Delay = 0;

        GuardMapping guard = new GuardMapping();
        ArrayList<PlaceNameWithWeight> weights = new ArrayList<>();
        Condition previous = null;
        for (String input : inputs) {
            Condition condition = new Condition(transition, input, TransitionCondition.NotNull);
            if (previous == null) {
                guard.condition = condition;
            } else {
                previous.SetNextCondition(LogicConnector.AND, condition);
            }
            previous = condition;
            weights.add(new PlaceNameWithWeight(input, 1F));
        }
        previous.SetNextCondition(LogicConnector.AND,
                new Condition(transition, outputs[0], TransitionCondition.IsNull));
        guard.Activations.add(new Activation(transition, rules, weights,
                TransitionOperation.FLRS, new ArrayList<>(List.of(outputs))));
        transition.GuardMappingList.add(guard);
        pn.Transitions.add(transition);
    }
}
