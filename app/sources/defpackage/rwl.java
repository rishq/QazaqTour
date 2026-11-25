package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rwl {
    public static final rwl Continue;
    public static final rwl End;
    public static final rwl KeepLeft;
    public static final rwl KeepRight;
    public static final rwl Left;
    public static final rwl Right;
    public static final rwl RoundaboutLeft;
    public static final rwl RoundaboutRight;
    public static final rwl RoundaboutStraight;
    public static final rwl SharpLeft;
    public static final rwl SharpRight;
    public static final rwl SlightLeft;
    public static final rwl SlightRight;
    public static final rwl Start;
    public static final rwl UTurnLeft;
    public static final rwl UTurnRight;
    public static final /* synthetic */ rwl[] b;
    public static final /* synthetic */ yra c;

    static {
        rwl rwlVar = new rwl("Start", 0);
        Start = rwlVar;
        rwl rwlVar2 = new rwl("End", 1);
        End = rwlVar2;
        rwl rwlVar3 = new rwl("Continue", 2);
        Continue = rwlVar3;
        rwl rwlVar4 = new rwl("SlightLeft", 3);
        SlightLeft = rwlVar4;
        rwl rwlVar5 = new rwl("Left", 4);
        Left = rwlVar5;
        rwl rwlVar6 = new rwl("SharpLeft", 5);
        SharpLeft = rwlVar6;
        rwl rwlVar7 = new rwl("SlightRight", 6);
        SlightRight = rwlVar7;
        rwl rwlVar8 = new rwl("Right", 7);
        Right = rwlVar8;
        rwl rwlVar9 = new rwl("SharpRight", 8);
        SharpRight = rwlVar9;
        rwl rwlVar10 = new rwl("UTurnLeft", 9);
        UTurnLeft = rwlVar10;
        rwl rwlVar11 = new rwl("UTurnRight", 10);
        UTurnRight = rwlVar11;
        rwl rwlVar12 = new rwl("KeepLeft", 11);
        KeepLeft = rwlVar12;
        rwl rwlVar13 = new rwl("KeepRight", 12);
        KeepRight = rwlVar13;
        rwl rwlVar14 = new rwl("RoundaboutLeft", 13);
        RoundaboutLeft = rwlVar14;
        rwl rwlVar15 = new rwl("RoundaboutRight", 14);
        RoundaboutRight = rwlVar15;
        rwl rwlVar16 = new rwl("RoundaboutStraight", 15);
        RoundaboutStraight = rwlVar16;
        rwl[] rwlVarArr = {rwlVar, rwlVar2, rwlVar3, rwlVar4, rwlVar5, rwlVar6, rwlVar7, rwlVar8, rwlVar9, rwlVar10, rwlVar11, rwlVar12, rwlVar13, rwlVar14, rwlVar15, rwlVar16};
        b = rwlVarArr;
        c = new yra(rwlVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rwl valueOf(String str) {
        return (rwl) Enum.valueOf(rwl.class, str);
    }

    public static rwl[] values() {
        return (rwl[]) b.clone();
    }
}
