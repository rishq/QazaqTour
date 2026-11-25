package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rq20 {
    public static final rq20 Controls;
    public static final rq20 NearbyTrails;
    public static final rq20 Stats;
    public static final /* synthetic */ rq20[] b;
    public static final /* synthetic */ yra c;

    static {
        rq20 rq20Var = new rq20("Controls", 0);
        Controls = rq20Var;
        rq20 rq20Var2 = new rq20("NearbyTrails", 1);
        NearbyTrails = rq20Var2;
        rq20 rq20Var3 = new rq20("Stats", 2);
        Stats = rq20Var3;
        rq20[] rq20VarArr = {rq20Var, rq20Var2, rq20Var3};
        b = rq20VarArr;
        c = new yra(rq20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rq20 valueOf(String str) {
        return (rq20) Enum.valueOf(rq20.class, str);
    }

    public static rq20[] values() {
        return (rq20[]) b.clone();
    }
}
