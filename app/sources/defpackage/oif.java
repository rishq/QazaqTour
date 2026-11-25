package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class oif {
    public static final oif Down;
    public static final oif Left;
    public static final oif Right;
    public static final oif Up;
    public static final /* synthetic */ oif[] b;
    public static final /* synthetic */ yra c;

    static {
        oif oifVar = new oif("Up", 0);
        Up = oifVar;
        oif oifVar2 = new oif("Down", 1);
        Down = oifVar2;
        oif oifVar3 = new oif("Left", 2);
        Left = oifVar3;
        oif oifVar4 = new oif("Right", 3);
        Right = oifVar4;
        oif[] oifVarArr = {oifVar, oifVar2, oifVar3, oifVar4};
        b = oifVarArr;
        c = new yra(oifVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static oif valueOf(String str) {
        return (oif) Enum.valueOf(oif.class, str);
    }

    public static oif[] values() {
        return (oif[]) b.clone();
    }
}
