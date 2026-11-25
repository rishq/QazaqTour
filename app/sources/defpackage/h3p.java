package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h3p {
    public static final h3p ALL;
    public static final h3p NONE;
    public static final h3p ONLY_NON_SYNTHESIZED;
    public static final /* synthetic */ h3p[] b;

    static {
        h3p h3pVar = new h3p("ALL", 0);
        ALL = h3pVar;
        h3p h3pVar2 = new h3p("ONLY_NON_SYNTHESIZED", 1);
        ONLY_NON_SYNTHESIZED = h3pVar2;
        h3p h3pVar3 = new h3p("NONE", 2);
        NONE = h3pVar3;
        b = new h3p[]{h3pVar, h3pVar2, h3pVar3};
    }

    public static h3p valueOf(String str) {
        return (h3p) Enum.valueOf(h3p.class, str);
    }

    public static h3p[] values() {
        return (h3p[]) b.clone();
    }
}
