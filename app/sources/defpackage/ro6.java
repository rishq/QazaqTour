package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ro6 {
    public static final ro6 BLOCKING;
    public static final ro6 CPU_ACQUIRED;
    public static final ro6 DORMANT;
    public static final ro6 PARKING;
    public static final ro6 TERMINATED;
    public static final /* synthetic */ ro6[] b;
    public static final /* synthetic */ yra c;

    static {
        ro6 ro6Var = new ro6("CPU_ACQUIRED", 0);
        CPU_ACQUIRED = ro6Var;
        ro6 ro6Var2 = new ro6("BLOCKING", 1);
        BLOCKING = ro6Var2;
        ro6 ro6Var3 = new ro6("PARKING", 2);
        PARKING = ro6Var3;
        ro6 ro6Var4 = new ro6("DORMANT", 3);
        DORMANT = ro6Var4;
        ro6 ro6Var5 = new ro6("TERMINATED", 4);
        TERMINATED = ro6Var5;
        ro6[] ro6VarArr = {ro6Var, ro6Var2, ro6Var3, ro6Var4, ro6Var5};
        b = ro6VarArr;
        c = new yra(ro6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ro6 valueOf(String str) {
        return (ro6) Enum.valueOf(ro6.class, str);
    }

    public static ro6[] values() {
        return (ro6[]) b.clone();
    }
}
