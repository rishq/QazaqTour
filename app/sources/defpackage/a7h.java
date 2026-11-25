package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a7h {
    public static final a7h FLEXIBLE_LOWER_BOUND;
    public static final a7h FLEXIBLE_UPPER_BOUND;
    public static final a7h INFLEXIBLE;
    public static final /* synthetic */ a7h[] b;

    static {
        a7h a7hVar = new a7h("INFLEXIBLE", 0);
        INFLEXIBLE = a7hVar;
        a7h a7hVar2 = new a7h("FLEXIBLE_UPPER_BOUND", 1);
        FLEXIBLE_UPPER_BOUND = a7hVar2;
        a7h a7hVar3 = new a7h("FLEXIBLE_LOWER_BOUND", 2);
        FLEXIBLE_LOWER_BOUND = a7hVar3;
        b = new a7h[]{a7hVar, a7hVar2, a7hVar3};
    }

    public static a7h valueOf(String str) {
        return (a7h) Enum.valueOf(a7h.class, str);
    }

    public static a7h[] values() {
        return (a7h[]) b.clone();
    }
}
