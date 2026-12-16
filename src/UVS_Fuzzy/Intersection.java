package UVS_Fuzzy;

import Components.*;
import DataObjects.*;
import DataOnly.*;
import Enumerations.*;
import java.util.ArrayList;

public class Intersection {
    public static void main(String[] args) {

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Intersection";
        pn.NetworkPort = 1080;
        pn.Delay = 1000;

        FLRS plusRules = new FLRS(
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),
                new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),
                new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL), new FV(FZ.PL));

        DataFuzzy P_i1 = new DataFuzzy();
        P_i1.SetName("P_i1");
        pn.PlaceList.add(P_i1);

        DataFuzzy P_i2 = new DataFuzzy();
        P_i2.SetName("P_i2");
        pn.PlaceList.add(P_i2);

        DataFuzzy P_i3 = new DataFuzzy();
        P_i3.SetName("P_i3");
        pn.PlaceList.add(P_i3);

        DataFuzzy P_i4 = new DataFuzzy();
        P_i4.SetName("P_i4");
        pn.PlaceList.add(P_i4);

        DataFuzzy P_12 = new DataFuzzy();
        P_12.SetName("P_12");
        pn.PlaceList.add(P_12);

        DataFuzzy P_34 = new DataFuzzy();
        P_34.SetName("P_34");
        pn.PlaceList.add(P_34);

        DataFuzzy P_i = new DataFuzzy();
        P_i.SetName("P_i");
        pn.PlaceList.add(P_i);

        DataFuzzy P_o1 = new DataFuzzy();
        P_o1.SetName("P_o1");
        pn.PlaceList.add(P_o1);

        DataFuzzy P_o2 = new DataFuzzy();
        P_o2.SetName("P_o2");
        pn.PlaceList.add(P_o2);

        DataFuzzy P_o3 = new DataFuzzy();
        P_o3.SetName("P_o3");
        pn.PlaceList.add(P_o3);

        DataFuzzy P_o4 = new DataFuzzy();
        P_o4.SetName("P_o4");
        pn.PlaceList.add(P_o4);

        DataFuzzy C_025 = new DataFuzzy();
        C_025.SetName("C_025");
        C_025.SetValue(new Fuzzy(0.25F));
        pn.ConstantPlaceList.add(C_025);

        DataFuzzy C_050 = new DataFuzzy();
        C_050.SetName("C_050");
        C_050.SetValue(new Fuzzy(0.50F));
        pn.ConstantPlaceList.add(C_050);

        DataFuzzy C_012 = new DataFuzzy();
        C_012.SetName("C_012");
        C_012.SetValue(new Fuzzy(0.12F));
        pn.ConstantPlaceList.add(C_012);

        DataTransfer P_out1 = new DataTransfer();
        P_out1.SetName("P_out1");
        P_out1.Value = new TransferOperation("localhost", "1081", "P_exit_in");
        pn.PlaceList.add(P_out1);

        DataTransfer P_out2 = new DataTransfer();
        P_out2.SetName("P_out2");
        P_out2.Value = new TransferOperation("localhost", "1082", "P_exit_in");
        pn.PlaceList.add(P_out2);

        DataTransfer P_out3 = new DataTransfer();
        P_out3.SetName("P_out3");
        P_out3.Value = new TransferOperation("localhost", "1083", "P_exit_in");
        pn.PlaceList.add(P_out3);

        DataTransfer P_out4 = new DataTransfer();
        P_out4.SetName("P_out4");
        P_out4.Value = new TransferOperation("localhost", "1084", "P_exit_in");
        pn.PlaceList.add(P_out4);

        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "t1";
        t1.InputPlaceName.add("P_i1");
        t1.InputPlaceName.add("P_i2");

        Condition t1Condition1 = new Condition(
                t1, "P_i1", TransitionCondition.NotNull);

        Condition t1Condition2 = new Condition(
                t1, "P_i2", TransitionCondition.NotNull);

        t1Condition1.SetNextCondition(LogicConnector.AND, t1Condition2);

        GuardMapping t1Guard = new GuardMapping();
        t1Guard.condition = t1Condition1;

        ArrayList<PlaceNameWithWeight> t1Weights = new ArrayList<>();
        t1Weights.add(new PlaceNameWithWeight("P_i1", 1F));
        t1Weights.add(new PlaceNameWithWeight("P_i2", 1F));

        ArrayList<String> t1Outputs = new ArrayList<>();
        t1Outputs.add("P_12");

        t1Guard.Activations.add(new Activation(
                t1, plusRules, t1Weights,
                TransitionOperation.FLRS, t1Outputs));

        t1.GuardMappingList.add(t1Guard);
        t1.Delay = 0;
        pn.Transitions.add(t1);

        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "t2";
        t2.InputPlaceName.add("P_i3");
        t2.InputPlaceName.add("P_i4");

        Condition t2Condition1 = new Condition(
                t2, "P_i3", TransitionCondition.NotNull);

        Condition t2Condition2 = new Condition(
                t2, "P_i4", TransitionCondition.NotNull);

        t2Condition1.SetNextCondition(LogicConnector.AND, t2Condition2);

        GuardMapping t2Guard = new GuardMapping();
        t2Guard.condition = t2Condition1;

        ArrayList<PlaceNameWithWeight> t2Weights = new ArrayList<>();
        t2Weights.add(new PlaceNameWithWeight("P_i3", 1F));
        t2Weights.add(new PlaceNameWithWeight("P_i4", 1F));

        ArrayList<String> t2Outputs = new ArrayList<>();
        t2Outputs.add("P_34");

        t2Guard.Activations.add(new Activation(
                t2, plusRules, t2Weights,
                TransitionOperation.FLRS, t2Outputs));

        t2.GuardMappingList.add(t2Guard);
        t2.Delay = 0;
        pn.Transitions.add(t2);

        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "t3";
        t3.InputPlaceName.add("P_12");
        t3.InputPlaceName.add("P_34");

        Condition t3Condition1 = new Condition(
                t3, "P_12", TransitionCondition.NotNull);

        Condition t3Condition2 = new Condition(
                t3, "P_34", TransitionCondition.NotNull);

        t3Condition1.SetNextCondition(LogicConnector.AND, t3Condition2);

        GuardMapping t3Guard = new GuardMapping();
        t3Guard.condition = t3Condition1;

        ArrayList<PlaceNameWithWeight> t3Weights = new ArrayList<>();
        t3Weights.add(new PlaceNameWithWeight("P_12", 1F));
        t3Weights.add(new PlaceNameWithWeight("P_34", 1F));

        ArrayList<String> t3Outputs = new ArrayList<>();
        t3Outputs.add("P_i");

        t3Guard.Activations.add(new Activation(
                t3, plusRules, t3Weights,
                TransitionOperation.FLRS, t3Outputs));

        t3.GuardMappingList.add(t3Guard);
        t3.Delay = 0;
        pn.Transitions.add(t3);

        PetriTransition t_s = new PetriTransition(pn);
        t_s.TransitionName = "t_s";
        t_s.InputPlaceName.add("P_i");

        GuardMapping t_sGuard = new GuardMapping();
        t_sGuard.condition = new Condition(
                t_s, "P_i", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> t_sWeights1 = new ArrayList<>();
        t_sWeights1.add(new PlaceNameWithWeight("P_i", 1F));
        t_sWeights1.add(new PlaceNameWithWeight("C_025", 1F));

        t_sGuard.Activations.add(new Activation(
                t_sWeights1, TransitionOperation.Prod_Fuzzy, "P_o1", t_s));

        ArrayList<PlaceNameWithWeight> t_sWeights2 = new ArrayList<>();
        t_sWeights2.add(new PlaceNameWithWeight("P_i", 1F));
        t_sWeights2.add(new PlaceNameWithWeight("C_050", 1F));

        t_sGuard.Activations.add(new Activation(
                t_sWeights2, TransitionOperation.Prod_Fuzzy, "P_o2", t_s));

        ArrayList<PlaceNameWithWeight> t_sWeights3 = new ArrayList<>();
        t_sWeights3.add(new PlaceNameWithWeight("P_i", 1F));
        t_sWeights3.add(new PlaceNameWithWeight("C_012", 1F));

        t_sGuard.Activations.add(new Activation(
                t_sWeights3, TransitionOperation.Prod_Fuzzy, "P_o3", t_s));

        ArrayList<PlaceNameWithWeight> t_sWeights4 = new ArrayList<>();
        t_sWeights4.add(new PlaceNameWithWeight("P_i", 1F));
        t_sWeights4.add(new PlaceNameWithWeight("C_012", 1F));

        t_sGuard.Activations.add(new Activation(
                t_sWeights4, TransitionOperation.Prod_Fuzzy, "P_o4", t_s));

        t_s.GuardMappingList.add(t_sGuard);
        t_s.Delay = 0;
        pn.Transitions.add(t_s);

        PetriTransition t_out1 = new PetriTransition(pn);
        t_out1.TransitionName = "t_out1";
        t_out1.InputPlaceName.add("P_o1");

        GuardMapping t_out1Guard = new GuardMapping();
        t_out1Guard.condition = new Condition(
                t_out1, "P_o1", TransitionCondition.NotNull);

        t_out1Guard.Activations.add(new Activation(
                t_out1, "P_o1",
                TransitionOperation.SendOverNetwork, "P_out1"));

        t_out1.GuardMappingList.add(t_out1Guard);
        t_out1.Delay = 5;
        pn.Transitions.add(t_out1);

        PetriTransition t_out2 = new PetriTransition(pn);
        t_out2.TransitionName = "t_out2";
        t_out2.InputPlaceName.add("P_o2");

        GuardMapping t_out2Guard = new GuardMapping();
        t_out2Guard.condition = new Condition(
                t_out2, "P_o2", TransitionCondition.NotNull);

        t_out2Guard.Activations.add(new Activation(
                t_out2, "P_o2",
                TransitionOperation.SendOverNetwork, "P_out2"));

        t_out2.GuardMappingList.add(t_out2Guard);
        t_out2.Delay = 5;
        pn.Transitions.add(t_out2);

        PetriTransition t_out3 = new PetriTransition(pn);
        t_out3.TransitionName = "t_out3";
        t_out3.InputPlaceName.add("P_o3");

        GuardMapping t_out3Guard = new GuardMapping();
        t_out3Guard.condition = new Condition(
                t_out3, "P_o3", TransitionCondition.NotNull);

        t_out3Guard.Activations.add(new Activation(
                t_out3, "P_o3",
                TransitionOperation.SendOverNetwork, "P_out3"));

        t_out3.GuardMappingList.add(t_out3Guard);
        t_out3.Delay = 5;
        pn.Transitions.add(t_out3);

        PetriTransition t_out4 = new PetriTransition(pn);
        t_out4.TransitionName = "t_out4";
        t_out4.InputPlaceName.add("P_o4");

        GuardMapping t_out4Guard = new GuardMapping();
        t_out4Guard.condition = new Condition(
                t_out4, "P_o4", TransitionCondition.NotNull);

        t_out4Guard.Activations.add(new Activation(
                t_out4, "P_o4",
                TransitionOperation.SendOverNetwork, "P_out4"));

        t_out4.GuardMappingList.add(t_out4Guard);
        t_out4.Delay = 5;
        pn.Transitions.add(t_out4);

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}