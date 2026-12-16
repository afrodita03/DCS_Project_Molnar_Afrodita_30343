package UVS_Fuzzy;

import Components.*;
import DataObjects.*;
import DataOnly.*;
import Enumerations.*;
import java.util.ArrayList;

public class Roundabout {
    public static void main(String[] args) {

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Roundabout";
        pn.NetworkPort = 1089;
        pn.Delay = 1000;

        FLRS plusRules = new FLRS(
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),
                new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),
                new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL), new FV(FZ.PL));

        FLRS moveRules = new FLRS(
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),
                new FV(FZ.PM), new FV(FZ.PL));

        DataFuzzy P_i1 = new DataFuzzy();
        P_i1.SetName("P_i1");
        pn.PlaceList.add(P_i1);

        DataFuzzy P_i2 = new DataFuzzy();
        P_i2.SetName("P_i2");
        pn.PlaceList.add(P_i2);

        DataFuzzy P_i3 = new DataFuzzy();
        P_i3.SetName("P_i3");
        pn.PlaceList.add(P_i3);

        DataFuzzy L1 = new DataFuzzy();
        L1.SetName("L1");
        pn.PlaceList.add(L1);

        DataFuzzy L2 = new DataFuzzy();
        L2.SetName("L2");
        pn.PlaceList.add(L2);

        DataFuzzy L3 = new DataFuzzy();
        L3.SetName("L3");
        pn.PlaceList.add(L3);

        DataFuzzy L1L2 = new DataFuzzy();
        L1L2.SetName("L1L2");
        pn.PlaceList.add(L1L2);

        DataFuzzy L1L2L3 = new DataFuzzy();
        L1L2L3.SetName("L1L2L3");
        pn.PlaceList.add(L1L2L3);

        DataFuzzy P_product = new DataFuzzy();
        P_product.SetName("P_product");
        pn.PlaceList.add(P_product);

        DataFuzzy E1 = new DataFuzzy();
        E1.SetName("E1");
        pn.PlaceList.add(E1);

        DataFuzzy E2 = new DataFuzzy();
        E2.SetName("E2");
        pn.PlaceList.add(E2);

        DataFuzzy E3 = new DataFuzzy();
        E3.SetName("E3");
        pn.PlaceList.add(E3);

        DataFuzzy P_out1 = new DataFuzzy();
        P_out1.SetName("P_out1");
        pn.PlaceList.add(P_out1);

        DataFuzzy P_out2 = new DataFuzzy();
        P_out2.SetName("P_out2");
        pn.PlaceList.add(P_out2);

        DataTransfer P_out3 = new DataTransfer();
        P_out3.SetName("P_out3");
        P_out3.Value = new TransferOperation("localhost", "1082", "P_R");
        pn.PlaceList.add(P_out3);

        DataFuzzy C_033 = new DataFuzzy();
        C_033.SetName("C_033");
        C_033.SetValue(new Fuzzy(0.33F));
        pn.ConstantPlaceList.add(C_033);

        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "t1";
        t1.InputPlaceName.add("P_i1");

        Condition t1Condition1 = new Condition(
                t1, "P_i1", TransitionCondition.NotNull);

        Condition t1Condition2 = new Condition(
                t1, "L1", TransitionCondition.IsNull);

        t1Condition1.SetNextCondition(LogicConnector.AND, t1Condition2);

        GuardMapping t1Guard = new GuardMapping();
        t1Guard.condition = t1Condition1;

        ArrayList<PlaceNameWithWeight> t1Weights = new ArrayList<>();
        t1Weights.add(new PlaceNameWithWeight("P_i1", 1F));

        ArrayList<String> t1Outputs = new ArrayList<>();
        t1Outputs.add("L1");

        t1Guard.Activations.add(new Activation(
                t1, moveRules, t1Weights,
                TransitionOperation.FLRS, t1Outputs));

        t1.GuardMappingList.add(t1Guard);
        t1.Delay = 0;
        pn.Transitions.add(t1);

        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "t2";
        t2.InputPlaceName.add("P_i2");

        Condition t2Condition1 = new Condition(
                t2, "P_i2", TransitionCondition.NotNull);

        Condition t2Condition2 = new Condition(
                t2, "L2", TransitionCondition.IsNull);

        t2Condition1.SetNextCondition(LogicConnector.AND, t2Condition2);

        GuardMapping t2Guard = new GuardMapping();
        t2Guard.condition = t2Condition1;

        ArrayList<PlaceNameWithWeight> t2Weights = new ArrayList<>();
        t2Weights.add(new PlaceNameWithWeight("P_i2", 1F));

        ArrayList<String> t2Outputs = new ArrayList<>();
        t2Outputs.add("L2");

        t2Guard.Activations.add(new Activation(
                t2, moveRules, t2Weights,
                TransitionOperation.FLRS, t2Outputs));

        t2.GuardMappingList.add(t2Guard);
        t2.Delay = 0;
        pn.Transitions.add(t2);

        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "t3";
        t3.InputPlaceName.add("P_i3");

        Condition t3Condition1 = new Condition(
                t3, "P_i3", TransitionCondition.NotNull);

        Condition t3Condition2 = new Condition(
                t3, "L3", TransitionCondition.IsNull);

        t3Condition1.SetNextCondition(LogicConnector.AND, t3Condition2);

        GuardMapping t3Guard = new GuardMapping();
        t3Guard.condition = t3Condition1;

        ArrayList<PlaceNameWithWeight> t3Weights = new ArrayList<>();
        t3Weights.add(new PlaceNameWithWeight("P_i3", 1F));

        ArrayList<String> t3Outputs = new ArrayList<>();
        t3Outputs.add("L3");

        t3Guard.Activations.add(new Activation(
                t3, moveRules, t3Weights,
                TransitionOperation.FLRS, t3Outputs));

        t3.GuardMappingList.add(t3Guard);
        t3.Delay = 0;
        pn.Transitions.add(t3);

        PetriTransition t12 = new PetriTransition(pn);
        t12.TransitionName = "t12";
        t12.InputPlaceName.add("L1");
        t12.InputPlaceName.add("L2");

        Condition t12Condition1 = new Condition(
                t12, "L1", TransitionCondition.NotNull);

        Condition t12Condition2 = new Condition(
                t12, "L2", TransitionCondition.NotNull);

        Condition t12Condition3 = new Condition(
                t12, "L1L2", TransitionCondition.IsNull);

        t12Condition1.SetNextCondition(LogicConnector.AND, t12Condition2);
        t12Condition2.SetNextCondition(LogicConnector.AND, t12Condition3);

        GuardMapping t12Guard = new GuardMapping();
        t12Guard.condition = t12Condition1;

        ArrayList<PlaceNameWithWeight> t12Weights = new ArrayList<>();
        t12Weights.add(new PlaceNameWithWeight("L1", 1F));
        t12Weights.add(new PlaceNameWithWeight("L2", 1F));

        ArrayList<String> t12Outputs = new ArrayList<>();
        t12Outputs.add("L1L2");

        t12Guard.Activations.add(new Activation(
                t12, plusRules, t12Weights,
                TransitionOperation.FLRS, t12Outputs));

        t12.GuardMappingList.add(t12Guard);
        t12.Delay = 0;
        pn.Transitions.add(t12);

        PetriTransition t4 = new PetriTransition(pn);
        t4.TransitionName = "t4";
        t4.InputPlaceName.add("L1L2");
        t4.InputPlaceName.add("L3");

        Condition t4Condition1 = new Condition(
                t4, "L1L2", TransitionCondition.NotNull);

        Condition t4Condition2 = new Condition(
                t4, "L3", TransitionCondition.NotNull);

        Condition t4Condition3 = new Condition(
                t4, "L1L2L3", TransitionCondition.IsNull);

        t4Condition1.SetNextCondition(LogicConnector.AND, t4Condition2);
        t4Condition2.SetNextCondition(LogicConnector.AND, t4Condition3);

        GuardMapping t4Guard = new GuardMapping();
        t4Guard.condition = t4Condition1;

        ArrayList<PlaceNameWithWeight> t4Weights = new ArrayList<>();
        t4Weights.add(new PlaceNameWithWeight("L1L2", 1F));
        t4Weights.add(new PlaceNameWithWeight("L3", 1F));

        ArrayList<String> t4Outputs = new ArrayList<>();
        t4Outputs.add("L1L2L3");

        t4Guard.Activations.add(new Activation(
                t4, plusRules, t4Weights,
                TransitionOperation.FLRS, t4Outputs));

        t4.GuardMappingList.add(t4Guard);
        t4.Delay = 0;
        pn.Transitions.add(t4);

        PetriTransition T5 = new PetriTransition(pn);
        T5.TransitionName = "T5";
        T5.InputPlaceName.add("L1L2L3");

        Condition T5Condition1 = new Condition(
                T5, "L1L2L3", TransitionCondition.NotNull);

        Condition T5Condition2 = new Condition(
                T5, "P_product", TransitionCondition.IsNull);

        T5Condition1.SetNextCondition(LogicConnector.AND, T5Condition2);

        GuardMapping T5Guard = new GuardMapping();
        T5Guard.condition = T5Condition1;

        ArrayList<PlaceNameWithWeight> T5Weights = new ArrayList<>();
        T5Weights.add(new PlaceNameWithWeight("L1L2L3", 1F));
        T5Weights.add(new PlaceNameWithWeight("C_033", 1F));

        T5Guard.Activations.add(new Activation(
                T5Weights, TransitionOperation.Prod_Fuzzy, "P_product", T5));

        T5.GuardMappingList.add(T5Guard);
        T5.Delay = 0;
        pn.Transitions.add(T5);

        PetriTransition t_split = new PetriTransition(pn);
        t_split.TransitionName = "t_split";
        t_split.InputPlaceName.add("P_product");

        GuardMapping t_splitGuard = new GuardMapping();
        t_splitGuard.condition = new Condition(
                t_split, "P_product", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> splitWeights = new ArrayList<>();
        splitWeights.add(new PlaceNameWithWeight("P_product", 1F));

        t_splitGuard.Activations.add(new Activation(
                splitWeights, TransitionOperation.Prod_Fuzzy, "E1", t_split));

        t_splitGuard.Activations.add(new Activation(
                splitWeights, TransitionOperation.Prod_Fuzzy, "E2", t_split));

        t_splitGuard.Activations.add(new Activation(
                splitWeights, TransitionOperation.Prod_Fuzzy, "E3", t_split));

        t_split.GuardMappingList.add(t_splitGuard);
        t_split.Delay = 0;
        pn.Transitions.add(t_split);

        PetriTransition t5 = new PetriTransition(pn);
        t5.TransitionName = "t5";
        t5.InputPlaceName.add("E1");

        GuardMapping t5Guard = new GuardMapping();
        t5Guard.condition = new Condition(
                t5, "E1", TransitionCondition.NotNull);

        t5Guard.Activations.add(new Activation(
                t5, "E1", TransitionOperation.Move, "P_out1"));

        t5.GuardMappingList.add(t5Guard);
        t5.Delay = 0;
        pn.Transitions.add(t5);

        PetriTransition t6 = new PetriTransition(pn);
        t6.TransitionName = "t6";
        t6.InputPlaceName.add("E2");

        GuardMapping t6Guard = new GuardMapping();
        t6Guard.condition = new Condition(
                t6, "E2", TransitionCondition.NotNull);

        t6Guard.Activations.add(new Activation(
                t6, "E2", TransitionOperation.Move, "P_out2"));

        t6.GuardMappingList.add(t6Guard);
        t6.Delay = 0;
        pn.Transitions.add(t6);

        PetriTransition t7 = new PetriTransition(pn);
        t7.TransitionName = "t7";
        t7.InputPlaceName.add("E3");

        GuardMapping t7Guard = new GuardMapping();
        t7Guard.condition = new Condition(
                t7, "E3", TransitionCondition.NotNull);

        t7Guard.Activations.add(new Activation(
                t7, "E3",
                TransitionOperation.SendOverNetwork, "P_out3"));

        t7.GuardMappingList.add(t7Guard);
        t7.Delay = 0;
        pn.Transitions.add(t7);

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}