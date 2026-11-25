package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w89 {
    public static final w89 ElevationGain;
    public static final w89 Length;
    public static final w89 RouteType;
    public static final w89 SegmentCount;
    public static final w89 TimeToComplete;
    public static final /* synthetic */ w89[] b;
    public static final /* synthetic */ yra c;

    static {
        w89 w89Var = new w89("Length", 0);
        Length = w89Var;
        w89 w89Var2 = new w89("ElevationGain", 1);
        ElevationGain = w89Var2;
        w89 w89Var3 = new w89("TimeToComplete", 2);
        TimeToComplete = w89Var3;
        w89 w89Var4 = new w89("RouteType", 3);
        RouteType = w89Var4;
        w89 w89Var5 = new w89("SegmentCount", 4);
        SegmentCount = w89Var5;
        w89[] w89VarArr = {w89Var, w89Var2, w89Var3, w89Var4, w89Var5};
        b = w89VarArr;
        c = new yra(w89VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static w89 valueOf(String str) {
        return (w89) Enum.valueOf(w89.class, str);
    }

    public static w89[] values() {
        return (w89[]) b.clone();
    }
}
