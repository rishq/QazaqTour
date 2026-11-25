package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ysq {
    public static final ysq Dispatching;
    public static final ysq NotDispatching;
    public static final ysq Unknown;
    public static final /* synthetic */ ysq[] b;
    public static final /* synthetic */ yra c;

    static {
        ysq ysqVar = new ysq("Unknown", 0);
        Unknown = ysqVar;
        ysq ysqVar2 = new ysq("Dispatching", 1);
        Dispatching = ysqVar2;
        ysq ysqVar3 = new ysq("NotDispatching", 2);
        NotDispatching = ysqVar3;
        ysq[] ysqVarArr = {ysqVar, ysqVar2, ysqVar3};
        b = ysqVarArr;
        c = new yra(ysqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ysq valueOf(String str) {
        return (ysq) Enum.valueOf(ysq.class, str);
    }

    public static ysq[] values() {
        return (ysq[]) b.clone();
    }
}
