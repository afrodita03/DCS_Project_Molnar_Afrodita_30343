package UVS_Fuzzy;

import Components.*;
import DataObjects.*;
import DataOnly.*;
import Enumerations.*;

public class Supervisor {
    public static void main(String[] args) {

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Fuzzy Supervisor";
        pn.NetworkPort = 1092;
        pn.NonBooking = true;
        pn.Delay = 1000;

        DataFuzzy f1 = new DataFuzzy();
        f1.SetName("f1");
        pn.PlaceList.add(f1);

        DataFuzzy f2 = new DataFuzzy();
        f2.SetName("f2");
        pn.PlaceList.add(f2);

        DataFuzzy f3 = new DataFuzzy();
        f3.SetName("f3");
        pn.PlaceList.add(f3);

        DataFuzzy f4 = new DataFuzzy();
        f4.SetName("f4");
        pn.PlaceList.add(f4);

        DataInteger d1 = new DataInteger();
        d1.SetName("d1");
        pn.PlaceList.add(d1);

        DataInteger d2 = new DataInteger();
        d2.SetName("d2");
        pn.PlaceList.add(d2);

        DataInteger d3 = new DataInteger();
        d3.SetName("d3");
        pn.PlaceList.add(d3);

        DataInteger d4 = new DataInteger();
        d4.SetName("d4");
        pn.PlaceList.add(d4);

        DataTransfer op1 = new DataTransfer();
        op1.SetName("op1");
        op1.Value = new TransferOperation("localhost", "1091", "d1");
        pn.PlaceList.add(op1);

        DataTransfer op2 = new DataTransfer();
        op2.SetName("op2");
        op2.Value = new TransferOperation("localhost", "1091", "d2");
        pn.PlaceList.add(op2);

        DataTransfer op3 = new DataTransfer();
        op3.SetName("op3");
        op3.Value = new TransferOperation("localhost", "1091", "d3");
        pn.PlaceList.add(op3);

        DataTransfer op4 = new DataTransfer();
        op4.SetName("op4");
        op4.Value = new TransferOperation("localhost", "1091", "d4");
        pn.PlaceList.add(op4);

        DataFuzzy PL = new DataFuzzy();
        PL.SetName("PL");
        PL.SetValue(new Fuzzy(1.0F));
        pn.ConstantPlaceList.add(PL);

        DataInteger c8 = new DataInteger();
        c8.SetName("c8");
        c8.SetValue(8);
        pn.ConstantPlaceList.add(c8);

        DataInteger c6 = new DataInteger();
        c6.SetName("c6");
        c6.SetValue(6);
        pn.ConstantPlaceList.add(c6);

        DataInteger c4 = new DataInteger();
        c4.SetName("c4");
        c4.SetValue(4);
        pn.ConstantPlaceList.add(c4);

        DataInteger c5 = new DataInteger();
        c5.SetName("c5");
        c5.SetValue(5);
        pn.ConstantPlaceList.add(c5);

        DataInteger c2 = new DataInteger();
        c2.SetName("c2");
        c2.SetValue(2);
        pn.ConstantPlaceList.add(c2);


        PetriTransition t0 = new PetriTransition(pn);
        t0.TransitionName = "T0";
        t0.InputPlaceName.add("f1");
        t0.InputPlaceName.add("f2");
        t0.InputPlaceName.add("f3");
        t0.InputPlaceName.add("f4");


        Condition g0_1Condition1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "PL");
        Condition g0_1Condition2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "PL");
        Condition g0_1Condition3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "PL");
        Condition g0_1Condition4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "PL");

        g0_1Condition1.SetNextCondition(LogicConnector.AND, g0_1Condition2);
        g0_1Condition2.SetNextCondition(LogicConnector.AND, g0_1Condition3);
        g0_1Condition3.SetNextCondition(LogicConnector.AND, g0_1Condition4);

        GuardMapping g0_1 = new GuardMapping();
        g0_1.condition = g0_1Condition1;

        g0_1.Activations.add(new Activation(t0, "c5", TransitionOperation.Move, "d1"));
        g0_1.Activations.add(new Activation(t0, "c5", TransitionOperation.Move, "d2"));
        g0_1.Activations.add(new Activation(t0, "c5", TransitionOperation.Move, "d3"));
        g0_1.Activations.add(new Activation(t0, "c5", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_1);


        Condition g0_2Condition1 = new Condition(t0, "f1", TransitionCondition.Equal, "PL");
        Condition g0_2Condition2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "PL");
        Condition g0_2Condition3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "PL");
        Condition g0_2Condition4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "PL");

        g0_2Condition1.SetNextCondition(LogicConnector.AND, g0_2Condition2);
        g0_2Condition2.SetNextCondition(LogicConnector.AND, g0_2Condition3);
        g0_2Condition3.SetNextCondition(LogicConnector.AND, g0_2Condition4);

        GuardMapping g0_2 = new GuardMapping();
        g0_2.condition = g0_2Condition1;

        g0_2.Activations.add(new Activation(t0, "c8", TransitionOperation.Move, "d1"));
        g0_2.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d2"));
        g0_2.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d3"));
        g0_2.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_2);


        Condition g0_3Condition1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "PL");
        Condition g0_3Condition2 = new Condition(t0, "f2", TransitionCondition.Equal, "PL");
        Condition g0_3Condition3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "PL");
        Condition g0_3Condition4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "PL");

        g0_3Condition1.SetNextCondition(LogicConnector.AND, g0_3Condition2);
        g0_3Condition2.SetNextCondition(LogicConnector.AND, g0_3Condition3);
        g0_3Condition3.SetNextCondition(LogicConnector.AND, g0_3Condition4);

        GuardMapping g0_3 = new GuardMapping();
        g0_3.condition = g0_3Condition1;

        g0_3.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d1"));
        g0_3.Activations.add(new Activation(t0, "c8", TransitionOperation.Move, "d2"));
        g0_3.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d3"));
        g0_3.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_3);


        Condition g0_4Condition1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "PL");
        Condition g0_4Condition2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "PL");
        Condition g0_4Condition3 = new Condition(t0, "f3", TransitionCondition.Equal, "PL");
        Condition g0_4Condition4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "PL");

        g0_4Condition1.SetNextCondition(LogicConnector.AND, g0_4Condition2);
        g0_4Condition2.SetNextCondition(LogicConnector.AND, g0_4Condition3);
        g0_4Condition3.SetNextCondition(LogicConnector.AND, g0_4Condition4);

        GuardMapping g0_4 = new GuardMapping();
        g0_4.condition = g0_4Condition1;

        g0_4.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d1"));
        g0_4.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d2"));
        g0_4.Activations.add(new Activation(t0, "c8", TransitionOperation.Move, "d3"));
        g0_4.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_4);


        Condition g0_5Condition1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "PL");
        Condition g0_5Condition2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "PL");
        Condition g0_5Condition3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "PL");
        Condition g0_5Condition4 = new Condition(t0, "f4", TransitionCondition.Equal, "PL");

        g0_5Condition1.SetNextCondition(LogicConnector.AND, g0_5Condition2);
        g0_5Condition2.SetNextCondition(LogicConnector.AND, g0_5Condition3);
        g0_5Condition3.SetNextCondition(LogicConnector.AND, g0_5Condition4);

        GuardMapping g0_5 = new GuardMapping();
        g0_5.condition = g0_5Condition1;

        g0_5.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d1"));
        g0_5.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d2"));
        g0_5.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d3"));
        g0_5.Activations.add(new Activation(t0, "c8", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_5);


        Condition g0_6Condition1 = new Condition(t0, "f1", TransitionCondition.Equal, "PL");
        Condition g0_6Condition2 = new Condition(t0, "f2", TransitionCondition.Equal, "PL");
        Condition g0_6Condition3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "PL");
        Condition g0_6Condition4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "PL");

        g0_6Condition1.SetNextCondition(LogicConnector.AND, g0_6Condition2);
        g0_6Condition2.SetNextCondition(LogicConnector.AND, g0_6Condition3);
        g0_6Condition3.SetNextCondition(LogicConnector.AND, g0_6Condition4);

        GuardMapping g0_6 = new GuardMapping();
        g0_6.condition = g0_6Condition1;

        g0_6.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d1"));
        g0_6.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d2"));
        g0_6.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d3"));
        g0_6.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_6);


        Condition g0_7Condition1 = new Condition(t0, "f1", TransitionCondition.Equal, "PL");
        Condition g0_7Condition2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "PL");
        Condition g0_7Condition3 = new Condition(t0, "f3", TransitionCondition.Equal, "PL");
        Condition g0_7Condition4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "PL");

        g0_7Condition1.SetNextCondition(LogicConnector.AND, g0_7Condition2);
        g0_7Condition2.SetNextCondition(LogicConnector.AND, g0_7Condition3);
        g0_7Condition3.SetNextCondition(LogicConnector.AND, g0_7Condition4);

        GuardMapping g0_7 = new GuardMapping();
        g0_7.condition = g0_7Condition1;

        g0_7.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d1"));
        g0_7.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d2"));
        g0_7.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d3"));
        g0_7.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_7);


        Condition g0_8Condition1 = new Condition(t0, "f1", TransitionCondition.Equal, "PL");
        Condition g0_8Condition2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "PL");
        Condition g0_8Condition3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "PL");
        Condition g0_8Condition4 = new Condition(t0, "f4", TransitionCondition.Equal, "PL");

        g0_8Condition1.SetNextCondition(LogicConnector.AND, g0_8Condition2);
        g0_8Condition2.SetNextCondition(LogicConnector.AND, g0_8Condition3);
        g0_8Condition3.SetNextCondition(LogicConnector.AND, g0_8Condition4);

        GuardMapping g0_8 = new GuardMapping();
        g0_8.condition = g0_8Condition1;

        g0_8.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d1"));
        g0_8.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d2"));
        g0_8.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d3"));
        g0_8.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_8);


        Condition g0_9Condition1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "PL");
        Condition g0_9Condition2 = new Condition(t0, "f2", TransitionCondition.Equal, "PL");
        Condition g0_9Condition3 = new Condition(t0, "f3", TransitionCondition.Equal, "PL");
        Condition g0_9Condition4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "PL");

        g0_9Condition1.SetNextCondition(LogicConnector.AND, g0_9Condition2);
        g0_9Condition2.SetNextCondition(LogicConnector.AND, g0_9Condition3);
        g0_9Condition3.SetNextCondition(LogicConnector.AND, g0_9Condition4);

        GuardMapping g0_9 = new GuardMapping();
        g0_9.condition = g0_9Condition1;

        g0_9.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d1"));
        g0_9.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d2"));
        g0_9.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d3"));
        g0_9.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_9);


        Condition g0_10Condition1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "PL");
        Condition g0_10Condition2 = new Condition(t0, "f2", TransitionCondition.Equal, "PL");
        Condition g0_10Condition3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "PL");
        Condition g0_10Condition4 = new Condition(t0, "f4", TransitionCondition.Equal, "PL");

        g0_10Condition1.SetNextCondition(LogicConnector.AND, g0_10Condition2);
        g0_10Condition2.SetNextCondition(LogicConnector.AND, g0_10Condition3);
        g0_10Condition3.SetNextCondition(LogicConnector.AND, g0_10Condition4);

        GuardMapping g0_10 = new GuardMapping();
        g0_10.condition = g0_10Condition1;

        g0_10.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d1"));
        g0_10.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d2"));
        g0_10.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d3"));
        g0_10.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_10);


        Condition g0_11Condition1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "PL");
        Condition g0_11Condition2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "PL");
        Condition g0_11Condition3 = new Condition(t0, "f3", TransitionCondition.Equal, "PL");
        Condition g0_11Condition4 = new Condition(t0, "f4", TransitionCondition.Equal, "PL");

        g0_11Condition1.SetNextCondition(LogicConnector.AND, g0_11Condition2);
        g0_11Condition2.SetNextCondition(LogicConnector.AND, g0_11Condition3);
        g0_11Condition3.SetNextCondition(LogicConnector.AND, g0_11Condition4);

        GuardMapping g0_11 = new GuardMapping();
        g0_11.condition = g0_11Condition1;

        g0_11.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d1"));
        g0_11.Activations.add(new Activation(t0, "c4", TransitionOperation.Move, "d2"));
        g0_11.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d3"));
        g0_11.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_11);


        Condition g0_12Condition1 = new Condition(t0, "f1", TransitionCondition.Equal, "PL");
        Condition g0_12Condition2 = new Condition(t0, "f2", TransitionCondition.Equal, "PL");
        Condition g0_12Condition3 = new Condition(t0, "f3", TransitionCondition.Equal, "PL");
        Condition g0_12Condition4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "PL");

        g0_12Condition1.SetNextCondition(LogicConnector.AND, g0_12Condition2);
        g0_12Condition2.SetNextCondition(LogicConnector.AND, g0_12Condition3);
        g0_12Condition3.SetNextCondition(LogicConnector.AND, g0_12Condition4);

        GuardMapping g0_12 = new GuardMapping();
        g0_12.condition = g0_12Condition1;

        g0_12.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d1"));
        g0_12.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d2"));
        g0_12.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d3"));
        g0_12.Activations.add(new Activation(t0, "c2", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_12);


        Condition g0_13Condition1 = new Condition(t0, "f1", TransitionCondition.Equal, "PL");
        Condition g0_13Condition2 = new Condition(t0, "f2", TransitionCondition.Equal, "PL");
        Condition g0_13Condition3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "PL");
        Condition g0_13Condition4 = new Condition(t0, "f4", TransitionCondition.Equal, "PL");

        g0_13Condition1.SetNextCondition(LogicConnector.AND, g0_13Condition2);
        g0_13Condition2.SetNextCondition(LogicConnector.AND, g0_13Condition3);
        g0_13Condition3.SetNextCondition(LogicConnector.AND, g0_13Condition4);

        GuardMapping g0_13 = new GuardMapping();
        g0_13.condition = g0_13Condition1;

        g0_13.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d1"));
        g0_13.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d2"));
        g0_13.Activations.add(new Activation(t0, "c2", TransitionOperation.Move, "d3"));
        g0_13.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_13);


        Condition g0_14Condition1 = new Condition(t0, "f1", TransitionCondition.Equal, "PL");
        Condition g0_14Condition2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "PL");
        Condition g0_14Condition3 = new Condition(t0, "f3", TransitionCondition.Equal, "PL");
        Condition g0_14Condition4 = new Condition(t0, "f4", TransitionCondition.Equal, "PL");

        g0_14Condition1.SetNextCondition(LogicConnector.AND, g0_14Condition2);
        g0_14Condition2.SetNextCondition(LogicConnector.AND, g0_14Condition3);
        g0_14Condition3.SetNextCondition(LogicConnector.AND, g0_14Condition4);

        GuardMapping g0_14 = new GuardMapping();
        g0_14.condition = g0_14Condition1;

        g0_14.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d1"));
        g0_14.Activations.add(new Activation(t0, "c2", TransitionOperation.Move, "d2"));
        g0_14.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d3"));
        g0_14.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_14);


        Condition g0_15Condition1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "PL");
        Condition g0_15Condition2 = new Condition(t0, "f2", TransitionCondition.Equal, "PL");
        Condition g0_15Condition3 = new Condition(t0, "f3", TransitionCondition.Equal, "PL");
        Condition g0_15Condition4 = new Condition(t0, "f4", TransitionCondition.Equal, "PL");

        g0_15Condition1.SetNextCondition(LogicConnector.AND, g0_15Condition2);
        g0_15Condition2.SetNextCondition(LogicConnector.AND, g0_15Condition3);
        g0_15Condition3.SetNextCondition(LogicConnector.AND, g0_15Condition4);

        GuardMapping g0_15 = new GuardMapping();
        g0_15.condition = g0_15Condition1;

        g0_15.Activations.add(new Activation(t0, "c2", TransitionOperation.Move, "d1"));
        g0_15.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d2"));
        g0_15.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d3"));
        g0_15.Activations.add(new Activation(t0, "c6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_15);


        Condition g0_16Condition1 = new Condition(t0, "f1", TransitionCondition.Equal, "PL");
        Condition g0_16Condition2 = new Condition(t0, "f2", TransitionCondition.Equal, "PL");
        Condition g0_16Condition3 = new Condition(t0, "f3", TransitionCondition.Equal, "PL");
        Condition g0_16Condition4 = new Condition(t0, "f4", TransitionCondition.Equal, "PL");

        g0_16Condition1.SetNextCondition(LogicConnector.AND, g0_16Condition2);
        g0_16Condition2.SetNextCondition(LogicConnector.AND, g0_16Condition3);
        g0_16Condition3.SetNextCondition(LogicConnector.AND, g0_16Condition4);

        GuardMapping g0_16 = new GuardMapping();
        g0_16.condition = g0_16Condition1;

        g0_16.Activations.add(new Activation(t0, "c5", TransitionOperation.Move, "d1"));
        g0_16.Activations.add(new Activation(t0, "c5", TransitionOperation.Move, "d2"));
        g0_16.Activations.add(new Activation(t0, "c5", TransitionOperation.Move, "d3"));
        g0_16.Activations.add(new Activation(t0, "c5", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(g0_16);

        t0.Delay = 0;
        pn.Transitions.add(t0);


        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "T1";
        t1.InputPlaceName.add("d1");

        GuardMapping g1 = new GuardMapping();
        g1.condition = new Condition(t1, "d1", TransitionCondition.NotNull);

        g1.Activations.add(new Activation(t1, "d1", TransitionOperation.SendOverNetwork, "op1"));

        t1.GuardMappingList.add(g1);
        t1.Delay = 0;
        pn.Transitions.add(t1);


        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "T2";
        t2.InputPlaceName.add("d2");

        GuardMapping g2 = new GuardMapping();
        g2.condition = new Condition(t2, "d2", TransitionCondition.NotNull);

        g2.Activations.add(new Activation(t2, "d2", TransitionOperation.SendOverNetwork, "op2"));

        t2.GuardMappingList.add(g2);
        t2.Delay = 0;
        pn.Transitions.add(t2);


        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "T3";
        t3.InputPlaceName.add("d3");

        GuardMapping g3 = new GuardMapping();
        g3.condition = new Condition(t3, "d3", TransitionCondition.NotNull);

        g3.Activations.add(new Activation(t3, "d3", TransitionOperation.SendOverNetwork, "op3"));

        t3.GuardMappingList.add(g3);
        t3.Delay = 0;
        pn.Transitions.add(t3);


        PetriTransition t4 = new PetriTransition(pn);
        t4.TransitionName = "T4";
        t4.InputPlaceName.add("d4");

        GuardMapping g4 = new GuardMapping();
        g4.condition = new Condition(t4, "d4", TransitionCondition.NotNull);

        g4.Activations.add(new Activation(t4, "d4", TransitionOperation.SendOverNetwork, "op4"));

        t4.GuardMappingList.add(g4);
        t4.Delay = 0;
        pn.Transitions.add(t4);


        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}