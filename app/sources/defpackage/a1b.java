package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a1b {
    public static final a1b AUTO;
    public static final a1b MANUAL;
    public static final /* synthetic */ a1b[] b;

    static {
        a1b a1bVar = new a1b("AUTO", 0);
        AUTO = a1bVar;
        a1b a1bVar2 = new a1b("MANUAL", 1);
        MANUAL = a1bVar2;
        b = new a1b[]{a1bVar, a1bVar2};
    }

    public static a1b valueOf(String str) {
        return (a1b) Enum.valueOf(a1b.class, str);
    }

    public static a1b[] values() {
        return (a1b[]) b.clone();
    }
}
