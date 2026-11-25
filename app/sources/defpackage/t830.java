package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t830 {
    public static final t830 BLOCKED;
    public static final t830 CANCELLED;
    public static final t830 ENQUEUED;
    public static final t830 FAILED;
    public static final t830 RUNNING;
    public static final t830 SUCCEEDED;
    public static final /* synthetic */ t830[] b;

    static {
        t830 t830Var = new t830("ENQUEUED", 0);
        ENQUEUED = t830Var;
        t830 t830Var2 = new t830("RUNNING", 1);
        RUNNING = t830Var2;
        t830 t830Var3 = new t830("SUCCEEDED", 2);
        SUCCEEDED = t830Var3;
        t830 t830Var4 = new t830("FAILED", 3);
        FAILED = t830Var4;
        t830 t830Var5 = new t830("BLOCKED", 4);
        BLOCKED = t830Var5;
        t830 t830Var6 = new t830("CANCELLED", 5);
        CANCELLED = t830Var6;
        b = new t830[]{t830Var, t830Var2, t830Var3, t830Var4, t830Var5, t830Var6};
    }

    public static t830 valueOf(String str) {
        return (t830) Enum.valueOf(t830.class, str);
    }

    public static t830[] values() {
        return (t830[]) b.clone();
    }

    public final boolean isFinished() {
        return this == SUCCEEDED || this == FAILED || this == CANCELLED;
    }
}
