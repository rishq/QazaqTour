package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dqv {
    public static final dqv SESSION_ERROR_SURFACE_NEEDS_RESET;
    public static final dqv SESSION_ERROR_UNKNOWN;
    public static final /* synthetic */ dqv[] b;

    static {
        dqv dqvVar = new dqv("SESSION_ERROR_SURFACE_NEEDS_RESET", 0);
        SESSION_ERROR_SURFACE_NEEDS_RESET = dqvVar;
        dqv dqvVar2 = new dqv("SESSION_ERROR_UNKNOWN", 1);
        SESSION_ERROR_UNKNOWN = dqvVar2;
        b = new dqv[]{dqvVar, dqvVar2};
    }

    public static dqv valueOf(String str) {
        return (dqv) Enum.valueOf(dqv.class, str);
    }

    public static dqv[] values() {
        return (dqv[]) b.clone();
    }
}
