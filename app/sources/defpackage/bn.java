package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bn {
    public static final bn InVehicle;
    public static final bn OnBicycle;
    public static final bn OnFoot;
    public static final bn Running;
    public static final bn Stationary;
    public static final bn Unknown;
    public static final bn Walking;
    public static final /* synthetic */ bn[] b;
    public static final /* synthetic */ yra c;

    static {
        bn bnVar = new bn("Stationary", 0);
        Stationary = bnVar;
        bn bnVar2 = new bn("Walking", 1);
        Walking = bnVar2;
        bn bnVar3 = new bn("Running", 2);
        Running = bnVar3;
        bn bnVar4 = new bn("OnBicycle", 3);
        OnBicycle = bnVar4;
        bn bnVar5 = new bn("OnFoot", 4);
        OnFoot = bnVar5;
        bn bnVar6 = new bn("InVehicle", 5);
        InVehicle = bnVar6;
        bn bnVar7 = new bn("Unknown", 6);
        Unknown = bnVar7;
        bn[] bnVarArr = {bnVar, bnVar2, bnVar3, bnVar4, bnVar5, bnVar6, bnVar7};
        b = bnVarArr;
        c = new yra(bnVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bn valueOf(String str) {
        return (bn) Enum.valueOf(bn.class, str);
    }

    public static bn[] values() {
        return (bn[]) b.clone();
    }
}
