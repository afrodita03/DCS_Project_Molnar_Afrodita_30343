package UVS_Fuzzy;

import Components.*;
import DataObjects.*;
import DataOnly.*;
import Enumerations.*;
import java.util.ArrayList;

public class Lane2 {
    public static void main(String[] args) {

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Lane 2 and Exit Lane 2";
        pn.NetworkPort = 1082;
        pn.Delay = 1000;
        pn.NonBooking = true;

        FLRS plusRules = new FLRS(
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),
                new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),
                new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL), new FV(FZ.PL));

        FLRS moveRules = new FLRS(
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),
                new FV(FZ.PM), new FV(FZ.PL));

        FLRS moveTwoRules = new FLRS(
                new FV(FZ.NL, FZ.NL), new FV(FZ.NM, FZ.NM),
                new FV(FZ.ZR, FZ.ZR), new FV(FZ.PM, FZ.PM),
                new FV(FZ.PL, FZ.PL));

        DataFuzzy P_R = new DataFuzzy();
        P_R.SetName("P_R");
        pn.PlaceList.add(P_R);

        DataFuzzy P_st = new DataFuzzy();
        P_st.SetName("P_st");
        pn.PlaceList.add(P_st);

        DataFuzzy P_l = new DataFuzzy();
        P_l.SetName("P_l");
        pn.PlaceList.add(P_l);

        DataFuzzy lane = new DataFuzzy();
        lane.SetName("lane");
        pn.PlaceList.add(lane);

        DataFuzzy P_sup = new DataFuzzy();
        P_sup.SetName("P_sup");
        pn.PlaceList.add(P_sup);

        DataFuzzy P_TL = new DataFuzzy();
        P_TL.SetName("P_TL");
        P_TL.SetValue(new Fuzzy(-1F));
        pn.PlaceList.add(P_TL);

        DataFuzzy green = new DataFuzzy();
        green.SetName("green");
        green.SetValue(new Fuzzy(0F));
        pn.ConstantPlaceList.add(green);

        DataTransfer P_out = new DataTransfer();
        P_out.SetName("P_out");
        P_out.Value = new TransferOperation("localhost", "1080", "P_i2");
        pn.PlaceList.add(P_out);

        DataTransfer P_sup_out = new DataTransfer();
        P_sup_out.SetName("P_sup_out");
        P_sup_out.Value = new TransferOperation("localhost", "1092", "f2");
        pn.PlaceList.add(P_sup_out);

        DataFuzzy P_exit_in = new DataFuzzy();
        P_exit_in.SetName("P_exit_in");
        pn.PlaceList.add(P_exit_in);

        DataFuzzy P_moved = new DataFuzzy();
        P_moved.SetName("P_moved");
        pn.PlaceList.add(P_moved);

        DataTransfer P_Exit2 = new DataTransfer();
        P_Exit2.SetName("P_Exit2");
        P_Exit2.Value = new TransferOperation("localhost", "1089", "P_i1");
        pn.PlaceList.add(P_Exit2);

        PetriTransition t_in = new PetriTransition(pn);
        t_in.TransitionName = "t_in";
        t_in.InputPlaceName.add("P_R");
        t_in.InputPlaceName.add("P_st");

        Condition t_inCondition1 = new Condition(
                t_in, "P_R", TransitionCondition.NotNull);

        Condition t_inCondition2 = new Condition(
                t_in, "P_st", TransitionCondition.NotNull);

        Condition t_inCondition3 = new Condition(
                t_in, "P_l", TransitionCondition.IsNull);

        t_inCondition1.SetNextCondition(LogicConnector.AND, t_inCondition2);
        t_inCondition2.SetNextCondition(LogicConnector.AND, t_inCondition3);

        GuardMapping t_inGuard = new GuardMapping();
        t_inGuard.condition = t_inCondition1;

        ArrayList<PlaceNameWithWeight> t_inWeights = new ArrayList<>();
        t_inWeights.add(new PlaceNameWithWeight("P_R", 1F));
        t_inWeights.add(new PlaceNameWithWeight("P_st", 1F));

        ArrayList<String> t_inOutputs = new ArrayList<>();
        t_inOutputs.add("P_l");

        t_inGuard.Activations.add(new Activation(
                t_in, plusRules, t_inWeights,
                TransitionOperation.FLRS, t_inOutputs));

        t_in.GuardMappingList.add(t_inGuard);
        t_in.Delay = 0;
        pn.Transitions.add(t_in);

        PetriTransition t_send = new PetriTransition(pn);
        t_send.TransitionName = "t_send";
        t_send.InputPlaceName.add("P_l");

        Condition t_sendCondition1 = new Condition(
                t_send, "P_l", TransitionCondition.NotNull);

        Condition t_sendCondition2 = new Condition(
                t_send, "lane", TransitionCondition.IsNull);

        t_sendCondition1.SetNextCondition(LogicConnector.AND, t_sendCondition2);

        GuardMapping t_sendGuard = new GuardMapping();
        t_sendGuard.condition = t_sendCondition1;

        ArrayList<PlaceNameWithWeight> t_sendWeights = new ArrayList<>();
        t_sendWeights.add(new PlaceNameWithWeight("P_l", 1F));

        ArrayList<String> t_sendOutputs = new ArrayList<>();
        t_sendOutputs.add("lane");
        t_sendOutputs.add("P_sup");

        t_sendGuard.Activations.add(new Activation(
                t_send, moveTwoRules, t_sendWeights,
                TransitionOperation.FLRS, t_sendOutputs));

        t_send.GuardMappingList.add(t_sendGuard);
        t_send.Delay = 0;
        pn.Transitions.add(t_send);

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

        PetriTransition t_out = new PetriTransition(pn);
        t_out.TransitionName = "t_out";
        t_out.InputPlaceName.add("lane");

        Condition t_outCondition1 = new Condition(
                t_out, "lane", TransitionCondition.NotNull);

        Condition t_outCondition2 = new Condition(
                t_out, "P_TL", TransitionCondition.Equal, "green");

        t_outCondition1.SetNextCondition(LogicConnector.AND, t_outCondition2);

        GuardMapping t_outGuard = new GuardMapping();
        t_outGuard.condition = t_outCondition1;

        t_outGuard.Activations.add(new Activation(
                t_out, "lane",
                TransitionOperation.SendOverNetwork, "P_out"));

        t_out.GuardMappingList.add(t_outGuard);
        t_out.Delay = 5;
        pn.Transitions.add(t_out);

        PetriTransition t_exit = new PetriTransition(pn);
        t_exit.TransitionName = "t_exit";
        t_exit.InputPlaceName.add("P_exit_in");

        Condition t_exitCondition1 = new Condition(
                t_exit, "P_exit_in", TransitionCondition.NotNull);

        Condition t_exitCondition2 = new Condition(
                t_exit, "P_moved", TransitionCondition.IsNull);

        t_exitCondition1.SetNextCondition(LogicConnector.AND, t_exitCondition2);

        GuardMapping t_exitGuard = new GuardMapping();
        t_exitGuard.condition = t_exitCondition1;

        ArrayList<PlaceNameWithWeight> t_exitWeights = new ArrayList<>();
        t_exitWeights.add(new PlaceNameWithWeight("P_exit_in", 1F));

        ArrayList<String> t_exitOutputs = new ArrayList<>();
        t_exitOutputs.add("P_moved");

        t_exitGuard.Activations.add(new Activation(
                t_exit, moveRules, t_exitWeights,
                TransitionOperation.FLRS, t_exitOutputs));

        t_exit.GuardMappingList.add(t_exitGuard);
        t_exit.Delay = 0;
        pn.Transitions.add(t_exit);

        PetriTransition t_exit_send = new PetriTransition(pn);
        t_exit_send.TransitionName = "t_exit_send";
        t_exit_send.InputPlaceName.add("P_moved");

        GuardMapping t_exit_sendGuard = new GuardMapping();
        t_exit_sendGuard.condition = new Condition(
                t_exit_send, "P_moved", TransitionCondition.NotNull);

        t_exit_sendGuard.Activations.add(new Activation(
                t_exit_send, "P_moved",
                TransitionOperation.SendOverNetwork, "P_Exit2"));

        t_exit_send.GuardMappingList.add(t_exit_sendGuard);
        t_exit_send.Delay = 0;
        pn.Transitions.add(t_exit_send);

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}