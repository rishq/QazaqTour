package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class sx20 {
    public static final rx20 Companion;
    public static final sx20 Cue;
    public static final sx20 Loading;
    public static final sx20 ProceedToStart;
    public static final sx20 RouteCompleted;
    public static final sx20 SegmentCompleted;
    public static final xvh b;
    public static final /* synthetic */ sx20[] c;
    public static final /* synthetic */ yra d;

    static {
        sx20 sx20Var = new sx20("Cue", 0);
        Cue = sx20Var;
        sx20 sx20Var2 = new sx20("ProceedToStart", 1);
        ProceedToStart = sx20Var2;
        sx20 sx20Var3 = new sx20("RouteCompleted", 2);
        RouteCompleted = sx20Var3;
        sx20 sx20Var4 = new sx20("SegmentCompleted", 3);
        SegmentCompleted = sx20Var4;
        sx20 sx20Var5 = new sx20("Loading", 4);
        Loading = sx20Var5;
        sx20[] sx20VarArr = {sx20Var, sx20Var2, sx20Var3, sx20Var4, sx20Var5};
        c = sx20VarArr;
        d = new yra(sx20VarArr);
        Companion = new rx20();
        b = myh.a(f2i.PUBLICATION, new wx10((byte) 18));
    }

    public static wra getEntries() {
        return d;
    }

    public static sx20 valueOf(String str) {
        return (sx20) Enum.valueOf(sx20.class, str);
    }

    public static sx20[] values() {
        return (sx20[]) c.clone();
    }
}
