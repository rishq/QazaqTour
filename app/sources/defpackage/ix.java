package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ix {
    public static final ix Danger;
    public static final ix Info;
    public static final ix ParkClosure;
    public static final /* synthetic */ ix[] b;
    public static final /* synthetic */ yra c;

    static {
        ix ixVar = new ix("ParkClosure", 0);
        ParkClosure = ixVar;
        ix ixVar2 = new ix("Danger", 1);
        Danger = ixVar2;
        ix ixVar3 = new ix("Info", 2);
        Info = ixVar3;
        ix[] ixVarArr = {ixVar, ixVar2, ixVar3};
        b = ixVarArr;
        c = new yra(ixVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ix valueOf(String str) {
        return (ix) Enum.valueOf(ix.class, str);
    }

    public static ix[] values() {
        return (ix[]) b.clone();
    }
}
