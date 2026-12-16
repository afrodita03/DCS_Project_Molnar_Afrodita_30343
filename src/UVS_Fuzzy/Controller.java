package UVS_Fuzzy;

import Components.*;
import DataObjects.*;
import DataOnly.*;
import Enumerations.*;
import java.util.ArrayList;
import java.util.List;

public class Controller {
    public static void main(String[] args) {

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Controller";
        pn.NetworkPort = 1091;
        pn.NonBooking = true;
        pn.Delay = 1000;

        FLRS moveRules = new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL));

        DataFuzzy r1r2r3r4 = new DataFuzzy();
        r1r2r3r4.SetName("r1r2r3r4");
        r1r2r3r4.SetValue(new Fuzzy(0F));
        pn.PlaceList.add(r1r2r3r4);

        DataFuzzy g1r2r3r4 = new DataFuzzy();
        g1r2r3r4.SetName("g1r2r3r4");
        pn.PlaceList.add(g1r2r3r4);

        DataFuzzy y1r2r3r4 = new DataFuzzy();
        y1r2r3r4.SetName("y1r2r3r4");
        pn.PlaceList.add(y1r2r3r4);

        DataFuzzy r1g2r3r4 = new DataFuzzy();
        r1g2r3r4.SetName("r1g2r3r4");
        pn.PlaceList.add(r1g2r3r4);

        DataFuzzy r1y2r3r4 = new DataFuzzy();
        r1y2r3r4.SetName("r1y2r3r4");
        pn.PlaceList.add(r1y2r3r4);

        DataFuzzy r1r2g3r4 = new DataFuzzy();
        r1r2g3r4.SetName("r1r2g3r4");
        pn.PlaceList.add(r1r2g3r4);

        DataFuzzy r1r2y3r4 = new DataFuzzy();
        r1r2y3r4.SetName("r1r2y3r4");
        pn.PlaceList.add(r1r2y3r4);

        DataFuzzy r1r2r3g4 = new DataFuzzy();
        r1r2r3g4.SetName("r1r2r3g4");
        pn.PlaceList.add(r1r2r3g4);

        DataFuzzy r1r2r3y4 = new DataFuzzy();
        r1r2r3y4.SetName("r1r2r3y4");
        pn.PlaceList.add(r1r2r3y4);

        DataFuzzy ini = new DataFuzzy();
        ini.SetName("ini");
        ini.SetValue(new Fuzzy(-1F));
        pn.PlaceList.add(ini);


        DataFuzzy red = new DataFuzzy();
        red.SetName("red");
        red.SetValue(new Fuzzy(-1F));
        pn.ConstantPlaceList.add(red);

        DataFuzzy green = new DataFuzzy();
        green.SetName("green");
        green.SetValue(new Fuzzy(0F));
        pn.ConstantPlaceList.add(green);

        DataFuzzy yellow = new DataFuzzy();
        yellow.SetName("yellow");
        yellow.SetValue(new Fuzzy(1F));
        pn.ConstantPlaceList.add(yellow);


        DataInteger d1 = new DataInteger();
        d1.SetName("d1");
        d1.SetValue(5);
        pn.PlaceList.add(d1);

        DataInteger d2 = new DataInteger();
        d2.SetName("d2");
        d2.SetValue(5);
        pn.PlaceList.add(d2);

        DataInteger d3 = new DataInteger();
        d3.SetName("d3");
        d3.SetValue(5);
        pn.PlaceList.add(d3);

        DataInteger d4 = new DataInteger();
        d4.SetName("d4");
        d4.SetValue(5);
        pn.PlaceList.add(d4);


        DataTransfer P_TL1 = new DataTransfer();
        P_TL1.SetName("P_TL1");
        P_TL1.Value = new TransferOperation("localhost", "1081", "P_TL");
        pn.PlaceList.add(P_TL1);

        DataTransfer P_TL2 = new DataTransfer();
        P_TL2.SetName("P_TL2");
        P_TL2.Value = new TransferOperation("localhost", "1082", "P_TL");
        pn.PlaceList.add(P_TL2);

        DataTransfer P_TL3 = new DataTransfer();
        P_TL3.SetName("P_TL3");
        P_TL3.Value = new TransferOperation("localhost", "1083", "P_TL");
        pn.PlaceList.add(P_TL3);

        DataTransfer P_TL4 = new DataTransfer();
        P_TL4.SetName("P_TL4");
        P_TL4.Value = new TransferOperation("localhost", "1084", "P_TL");
        pn.PlaceList.add(P_TL4);


        PetriTransition tIni = new PetriTransition(pn);
        tIni.TransitionName = "t_ini";
        tIni.InputPlaceName.add("ini");

        GuardMapping gIni = new GuardMapping();

        gIni.condition = new Condition(tIni, "ini", TransitionCondition.NotNull);
        gIni.Activations.add(new Activation(tIni, "red", TransitionOperation.SendOverNetwork, "P_TL1"));
        gIni.Activations.add(new Activation(tIni, "red", TransitionOperation.SendOverNetwork, "P_TL2"));
        gIni.Activations.add(new Activation(tIni, "red", TransitionOperation.SendOverNetwork, "P_TL3"));
        gIni.Activations.add(new Activation(tIni, "red", TransitionOperation.SendOverNetwork, "P_TL4"));

        tIni.GuardMappingList.add(gIni);
        tIni.Delay = 0;
        pn.Transitions.add(tIni);


        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "t1";
        t1.InputPlaceName.add("r1r2r3r4");

        GuardMapping g1 = new GuardMapping();
        g1.condition = new Condition(t1, "r1r2r3r4", TransitionCondition.NotNull);

        g1.Activations.add(new Activation(
                t1, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("r1r2r3r4", 1F))),
                TransitionOperation.FLRS, new ArrayList<>(List.of("g1r2r3r4"))));
        g1.Activations.add(new Activation(t1, "green", TransitionOperation.SendOverNetwork, "P_TL1"));

        t1.GuardMappingList.add(g1);
        t1.Delay = 5;
        pn.Transitions.add(t1);


        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "t2";
        t2.InputPlaceName.add("g1r2r3r4");
        t2.InputPlaceName.add("d1");

        GuardMapping g2 = new GuardMapping();
        g2.condition = new Condition(t2, "g1r2r3r4", TransitionCondition.NotNull);
        g2.condition.SetNextCondition(LogicConnector.AND, new Condition(t2, "d1", TransitionCondition.NotNull));

        g2.Activations.add(new Activation(
                t2, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("g1r2r3r4", 1F))),
                TransitionOperation.FLRS,
                new ArrayList<>(List.of("y1r2r3r4"))));

        g2.Activations.add(new Activation(t2, "yellow", TransitionOperation.SendOverNetwork, "P_TL1"));
        g2.Activations.add(new Activation(t2, "d1", TransitionOperation.Move, "d1"));
        g2.Activations.add(new Activation(t2, "d1", TransitionOperation.DynamicDelay, ""));

        t2.GuardMappingList.add(g2);
        t2.Delay = 5;
        pn.Transitions.add(t2);


        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "t3";
        t3.InputPlaceName.add("y1r2r3r4");

        GuardMapping g3 = new GuardMapping();
        g3.condition = new Condition(t3, "y1r2r3r4", TransitionCondition.NotNull);

        g3.Activations.add(new Activation(
                t3, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("y1r2r3r4", 1F))),
                TransitionOperation.FLRS,
                new ArrayList<>(List.of("r1g2r3r4"))));
        g3.Activations.add(new Activation(t3, "red", TransitionOperation.SendOverNetwork, "P_TL1"));
        g3.Activations.add(new Activation(t3, "green", TransitionOperation.SendOverNetwork, "P_TL2"));

        t3.GuardMappingList.add(g3);
        t3.Delay = 5;
        pn.Transitions.add(t3);


        PetriTransition t4 = new PetriTransition(pn);
        t4.TransitionName = "t4";
        t4.InputPlaceName.add("r1g2r3r4");
        t4.InputPlaceName.add("d2");

        GuardMapping g4 = new GuardMapping();
        g4.condition = new Condition(t4, "r1g2r3r4", TransitionCondition.NotNull);
        g4.condition.SetNextCondition(LogicConnector.AND, new Condition(t4, "d2", TransitionCondition.NotNull));

        g4.Activations.add(new Activation(
                t4, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("r1g2r3r4", 1F))),
                TransitionOperation.FLRS,
                new ArrayList<>(List.of("r1y2r3r4"))));
        g4.Activations.add(new Activation(t4, "yellow", TransitionOperation.SendOverNetwork, "P_TL2"));
        g4.Activations.add(new Activation(t4, "d2", TransitionOperation.Move, "d2"));
        g4.Activations.add(new Activation(t4, "d2", TransitionOperation.DynamicDelay, ""));

        t4.GuardMappingList.add(g4);
        t4.Delay = 5;
        pn.Transitions.add(t4);


        PetriTransition t5 = new PetriTransition(pn);
        t5.TransitionName = "t5";
        t5.InputPlaceName.add("r1y2r3r4");

        GuardMapping g5 = new GuardMapping();
        g5.condition = new Condition(t5, "r1y2r3r4", TransitionCondition.NotNull);

        g5.Activations.add(new Activation(
                t5, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("r1y2r3r4", 1F))),
                TransitionOperation.FLRS,
                new ArrayList<>(List.of("r1r2g3r4"))));
        g5.Activations.add(new Activation(t5, "red", TransitionOperation.SendOverNetwork, "P_TL2"));
        g5.Activations.add(new Activation(t5, "green", TransitionOperation.SendOverNetwork, "P_TL3"));

        t5.GuardMappingList.add(g5);
        t5.Delay = 5;
        pn.Transitions.add(t5);


        PetriTransition t6 = new PetriTransition(pn);
        t6.TransitionName = "t6";
        t6.InputPlaceName.add("r1r2g3r4");
        t6.InputPlaceName.add("d3");

        GuardMapping g6 = new GuardMapping();
        g6.condition = new Condition(t6, "r1r2g3r4", TransitionCondition.NotNull);
        g6.condition.SetNextCondition(LogicConnector.AND, new Condition(t6, "d3", TransitionCondition.NotNull));

        g6.Activations.add(new Activation(
                t6, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("r1r2g3r4", 1F))),
                TransitionOperation.FLRS,
                new ArrayList<>(List.of("r1r2y3r4"))));
        g6.Activations.add(new Activation(t6, "yellow", TransitionOperation.SendOverNetwork, "P_TL3"));
        g6.Activations.add(new Activation(t6, "d3", TransitionOperation.Move, "d3"));
        g6.Activations.add(new Activation(t6, "d3", TransitionOperation.DynamicDelay, ""));

        t6.GuardMappingList.add(g6);
        t6.Delay = 5;
        pn.Transitions.add(t6);


        PetriTransition t7 = new PetriTransition(pn);
        t7.TransitionName = "t7";
        t7.InputPlaceName.add("r1r2y3r4");

        GuardMapping g7 = new GuardMapping();
        g7.condition = new Condition(t7, "r1r2y3r4", TransitionCondition.NotNull);

        g7.Activations.add(new Activation(
                t7, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("r1r2y3r4", 1F))),
                TransitionOperation.FLRS,
                new ArrayList<>(List.of("r1r2r3g4"))));
        g7.Activations.add(new Activation(t7, "red", TransitionOperation.SendOverNetwork, "P_TL3"));
        g7.Activations.add(new Activation(t7, "green", TransitionOperation.SendOverNetwork, "P_TL4"));

        t7.GuardMappingList.add(g7);
        t7.Delay = 5;
        pn.Transitions.add(t7);


        PetriTransition t8 = new PetriTransition(pn);
        t8.TransitionName = "t8";
        t8.InputPlaceName.add("r1r2r3g4");
        t8.InputPlaceName.add("d4");

        GuardMapping g8 = new GuardMapping();
        g8.condition = new Condition(t8, "r1r2r3g4", TransitionCondition.NotNull);
        g8.condition.SetNextCondition(LogicConnector.AND, new Condition(t8, "d4", TransitionCondition.NotNull));

        g8.Activations.add(new Activation(
                t8, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("r1r2r3g4", 1F))),
                TransitionOperation.FLRS,
                new ArrayList<>(List.of("r1r2r3y4"))));
        g8.Activations.add(new Activation(t8, "yellow", TransitionOperation.SendOverNetwork, "P_TL4"));
        g8.Activations.add(new Activation(t8, "d4", TransitionOperation.Move, "d4"));
        g8.Activations.add(new Activation(t8, "d4", TransitionOperation.DynamicDelay, ""));

        t8.GuardMappingList.add(g8);
        t8.Delay = 5;
        pn.Transitions.add(t8);


        PetriTransition t9 = new PetriTransition(pn);
        t9.TransitionName = "t9";
        t9.InputPlaceName.add("r1r2r3y4");

        GuardMapping g9 = new GuardMapping();
        g9.condition = new Condition(t9, "r1r2r3y4", TransitionCondition.NotNull);

        g9.Activations.add(new Activation(
                t9, moveRules,
                new ArrayList<>(List.of(
                        new PlaceNameWithWeight("r1r2r3y4", 1F))),
                TransitionOperation.FLRS,
                new ArrayList<>(List.of("r1r2r3r4"))));
        g9.Activations.add(new Activation(t9, "red", TransitionOperation.SendOverNetwork, "P_TL4"));

        t9.GuardMappingList.add(g9);
        t9.Delay = 5;
        pn.Transitions.add(t9);


        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}