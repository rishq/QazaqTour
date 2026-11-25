package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class i4n {
    public static final i4n INSTANCE;
    public static final /* synthetic */ i4n[] b;

    static {
        i4n i4nVar = new i4n("INSTANCE", 0);
        INSTANCE = i4nVar;
        b = new i4n[]{i4nVar};
    }

    public static i4n valueOf(String str) {
        return (i4n) Enum.valueOf(i4n.class, str);
    }

    public static i4n[] values() {
        return (i4n[]) b.clone();
    }

    public String multiLineDebugString() {
        boolean z = ue8.a;
        return "\tat unknown source\n\t\tTo enable better debugging, run your JVM with -Dotel.experimental.sdk.metrics.debug=true";
    }

    public String shortDebugString() {
        return "unknown source";
    }
}
