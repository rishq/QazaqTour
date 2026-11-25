package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pqo {
    public static final pqo CONFLICT;
    public static final pqo INCOMPATIBLE;
    public static final pqo OVERRIDABLE;
    public static final /* synthetic */ pqo[] b;

    static {
        pqo pqoVar = new pqo("OVERRIDABLE", 0);
        OVERRIDABLE = pqoVar;
        pqo pqoVar2 = new pqo("INCOMPATIBLE", 1);
        INCOMPATIBLE = pqoVar2;
        pqo pqoVar3 = new pqo("CONFLICT", 2);
        CONFLICT = pqoVar3;
        b = new pqo[]{pqoVar, pqoVar2, pqoVar3};
    }

    public static pqo valueOf(String str) {
        return (pqo) Enum.valueOf(pqo.class, str);
    }

    public static pqo[] values() {
        return (pqo[]) b.clone();
    }
}
