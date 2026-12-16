package UVS_Fuzzy;

import Components.*;
import DataObjects.*;
import DataOnly.*;
import Enumerations.*;
import java.util.ArrayList;

public class Lane3 {
    public static void main(String[] args) {

        FLRS moveRules = new FLRS(
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),
                new FV(FZ.PM), new FV(FZ.PL));

        FLRS moveTwoRules = new FLRS(
                new FV(FZ.NL, FZ.NL), new FV(FZ.NM, FZ.NM),
                new FV(FZ.ZR, FZ.ZR), new FV(FZ.PM, FZ.PM),
                new FV(FZ.PL, FZ.PL));

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Lane 3 and Exit Lane 3";
        pn.NetworkPort = 1083;
        pn.NonBooking = true;

        DataFuzzy input = new DataFuzzy();
        input.SetName("P_i");
        pn.PlaceList.add(input);

        DataFuzzy lane_start = new DataFuzzy();
        lane_start.SetName("P_l");
        pn.PlaceList.add(lane_start);

        DataFuzzy lane_end = new DataFuzzy();
        lane_end.SetName("lane");
        pn.PlaceList.add(lane_end);

        DataFuzzy P_sup = new DataFuzzy();
        P_sup.SetName("P_sup");
        pn.PlaceList.add(P_sup);

        DataFuzzy trafficLight = new DataFuzzy();
        trafficLight.SetName("P_TL");
        trafficLight.SetValue(new Fuzzy(-1F));
        pn.PlaceList.add(trafficLight);

        DataFuzzy green = new DataFuzzy();
        green.SetName("green");
        green.SetValue(new Fuzzy(0F));
        pn.ConstantPlaceList.add(green);

        DataTransfer output = new DataTransfer();
        output.SetName("P_out");
        output.Value = new TransferOperation("localhost", "1080", "P_i3");
        pn.PlaceList.add(output);

        DataTransfer P_sup_out = new DataTransfer();
        P_sup_out.SetName("P_sup_out");
        P_sup_out.Value = new TransferOperation("localhost", "1092", "f3");
        pn.PlaceList.add(P_sup_out);

        DataFuzzy P_exit_in = new DataFuzzy();
        P_exit_in.SetName("P_exit_in");
        pn.PlaceList.add(P_exit_in);

        DataFuzzy P_exit = new DataFuzzy();
        P_exit.SetName("P_exit");
        pn.PlaceList.add(P_exit);

        PetriTransition tIn = new PetriTransition(pn);
        tIn.TransitionName = "t_in";
        tIn.InputPlaceName.add("P_i");

        GuardMapping inGuard = new GuardMapping();
        inGuard.condition = new Condition(
                tIn, "P_i", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> inWeights = new ArrayList<>();
        inWeights.add(new PlaceNameWithWeight("P_i", 1F));

        ArrayList<String> inOutputs = new ArrayList<>();
        inOutputs.add("P_l");

        inGuard.Activations.add(new Activation(
                tIn, moveRules, inWeights,
                TransitionOperation.FLRS, inOutputs));

        tIn.GuardMappingList.add(inGuard);
        tIn.Delay = 0;
        pn.Transitions.add(tIn);

        PetriTransition tSend = new PetriTransition(pn);
        tSend.TransitionName = "t_send";
        tSend.InputPlaceName.add("P_l");

        GuardMapping sendGuard = new GuardMapping();
        sendGuard.condition = new Condition(
                tSend, "P_l", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> sendWeights = new ArrayList<>();
        sendWeights.add(new PlaceNameWithWeight("P_l", 1F));

        ArrayList<String> sendOutputs = new ArrayList<>();
        sendOutputs.add("lane");
        sendOutputs.add("P_sup");

        sendGuard.Activations.add(new Activation(
                tSend, moveTwoRules, sendWeights,
                TransitionOperation.FLRS, sendOutputs));

        tSend.GuardMappingList.add(sendGuard);
        tSend.Delay = 0;
        pn.Transitions.add(tSend);

        PetriTransition t_sup = new PetriTransition(pn);
        t_sup.TransitionName = "t_sup";
        t_sup.InputPlaceName.add("P_sup");

        GuardMapping supGuard = new GuardMapping();
        supGuard.condition = new Condition(
                t_sup, "P_sup", TransitionCondition.NotNull);

        supGuard.Activations.add(new Activation(
                t_sup, "P_sup",
                TransitionOperation.SendOverNetwork, "P_sup_out"));

        t_sup.GuardMappingList.add(supGuard);
        t_sup.Delay = 0;
        pn.Transitions.add(t_sup);

        PetriTransition tOut = new PetriTransition(pn);
        tOut.TransitionName = "t_out";
        tOut.InputPlaceName.add("lane");

        Condition hasTraffic = new Condition(
                tOut, "lane", TransitionCondition.NotNull);

        Condition isGreen = new Condition(
                tOut, "P_TL", TransitionCondition.Equal, "green");

        hasTraffic.SetNextCondition(LogicConnector.AND, isGreen);

        GuardMapping outGuard = new GuardMapping();
        outGuard.condition = hasTraffic;

        outGuard.Activations.add(new Activation(
                tOut, "lane",
                TransitionOperation.SendOverNetwork, "P_out"));

        tOut.GuardMappingList.add(outGuard);
        tOut.Delay = 5;
        pn.Transitions.add(tOut);

        PetriTransition t_exit = new PetriTransition(pn);
        t_exit.TransitionName = "t_exit";
        t_exit.InputPlaceName.add("P_exit_in");

        GuardMapping t_exitGuard = new GuardMapping();
        t_exitGuard.condition = new Condition(
                t_exit, "P_exit_in", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> t_exitWeights = new ArrayList<>();
        t_exitWeights.add(new PlaceNameWithWeight("P_exit_in", 1F));

        ArrayList<String> t_exitOutputs = new ArrayList<>();
        t_exitOutputs.add("P_exit");

        t_exitGuard.Activations.add(new Activation(
                t_exit, moveRules, t_exitWeights,
                TransitionOperation.FLRS, t_exitOutputs));

        t_exit.GuardMappingList.add(t_exitGuard);
        t_exit.Delay = 0;
        pn.Transitions.add(t_exit);

        pn.Delay = 1000;

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}