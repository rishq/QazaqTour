package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rrb {
    public static final rrb List;
    public static final rrb Map;
    public static final /* synthetic */ rrb[] b;
    public static final /* synthetic */ yra c;

    static {
        rrb rrbVar = new rrb("List", 0);
        List = rrbVar;
        rrb rrbVar2 = new rrb("Map", 1);
        Map = rrbVar2;
        rrb[] rrbVarArr = {rrbVar, rrbVar2};
        b = rrbVarArr;
        c = new yra(rrbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rrb valueOf(String str) {
        return (rrb) Enum.valueOf(rrb.class, str);
    }

    public static rrb[] values() {
        return (rrb[]) b.clone();
    }
}
