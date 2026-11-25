package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eqa {
    public static final eqa Continue;
    public static final eqa End;
    public static final eqa KeepLeft;
    public static final eqa KeepRight;
    public static final eqa Left;
    public static final eqa Right;
    public static final eqa RoundaboutLeft;
    public static final eqa RoundaboutRight;
    public static final eqa RoundaboutStraight;
    public static final eqa SharpLeft;
    public static final eqa SharpRight;
    public static final eqa SlightLeft;
    public static final eqa SlightRight;
    public static final eqa Start;
    public static final eqa UTurnLeft;
    public static final eqa UTurnRight;
    public static final /* synthetic */ eqa[] b;
    public static final /* synthetic */ yra c;

    static {
        eqa eqaVar = new eqa("Start", 0);
        Start = eqaVar;
        eqa eqaVar2 = new eqa("End", 1);
        End = eqaVar2;
        eqa eqaVar3 = new eqa("Continue", 2);
        Continue = eqaVar3;
        eqa eqaVar4 = new eqa("SlightLeft", 3);
        SlightLeft = eqaVar4;
        eqa eqaVar5 = new eqa("Left", 4);
        Left = eqaVar5;
        eqa eqaVar6 = new eqa("SharpLeft", 5);
        SharpLeft = eqaVar6;
        eqa eqaVar7 = new eqa("SlightRight", 6);
        SlightRight = eqaVar7;
        eqa eqaVar8 = new eqa("Right", 7);
        Right = eqaVar8;
        eqa eqaVar9 = new eqa("SharpRight", 8);
        SharpRight = eqaVar9;
        eqa eqaVar10 = new eqa("UTurnLeft", 9);
        UTurnLeft = eqaVar10;
        eqa eqaVar11 = new eqa("UTurnRight", 10);
        UTurnRight = eqaVar11;
        eqa eqaVar12 = new eqa("KeepLeft", 11);
        KeepLeft = eqaVar12;
        eqa eqaVar13 = new eqa("KeepRight", 12);
        KeepRight = eqaVar13;
        eqa eqaVar14 = new eqa("RoundaboutLeft", 13);
        RoundaboutLeft = eqaVar14;
        eqa eqaVar15 = new eqa("RoundaboutRight", 14);
        RoundaboutRight = eqaVar15;
        eqa eqaVar16 = new eqa("RoundaboutStraight", 15);
        RoundaboutStraight = eqaVar16;
        eqa[] eqaVarArr = {eqaVar, eqaVar2, eqaVar3, eqaVar4, eqaVar5, eqaVar6, eqaVar7, eqaVar8, eqaVar9, eqaVar10, eqaVar11, eqaVar12, eqaVar13, eqaVar14, eqaVar15, eqaVar16};
        b = eqaVarArr;
        c = new yra(eqaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static eqa valueOf(String str) {
        return (eqa) Enum.valueOf(eqa.class, str);
    }

    public static eqa[] values() {
        return (eqa[]) b.clone();
    }
}
