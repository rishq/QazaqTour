package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r03 {
    public static final r03 DropOverlaps;
    public static final r03 EvenDistribution;
    public static final r03 StartMidEnd;
    public static final /* synthetic */ r03[] b;
    public static final /* synthetic */ yra c;

    static {
        r03 r03Var = new r03("EvenDistribution", 0);
        EvenDistribution = r03Var;
        r03 r03Var2 = new r03("DropOverlaps", 1);
        DropOverlaps = r03Var2;
        r03 r03Var3 = new r03("StartMidEnd", 2);
        StartMidEnd = r03Var3;
        r03[] r03VarArr = {r03Var, r03Var2, r03Var3};
        b = r03VarArr;
        c = new yra(r03VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static r03 valueOf(String str) {
        return (r03) Enum.valueOf(r03.class, str);
    }

    public static r03[] values() {
        return (r03[]) b.clone();
    }
}
