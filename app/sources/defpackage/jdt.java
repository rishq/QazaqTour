package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jdt {
    public static final idt Companion;
    public static final jdt ExplicitlyIgnorable;
    public static final jdt MustUse;
    public static final jdt Unspecified;
    public static final /* synthetic */ jdt[] b;

    static {
        jdt jdtVar = new jdt("MustUse", 0);
        MustUse = jdtVar;
        jdt jdtVar2 = new jdt("ExplicitlyIgnorable", 1);
        ExplicitlyIgnorable = jdtVar2;
        jdt jdtVar3 = new jdt("Unspecified", 2);
        Unspecified = jdtVar3;
        b = new jdt[]{jdtVar, jdtVar2, jdtVar3};
        Companion = new idt();
    }

    public static jdt valueOf(String str) {
        return (jdt) Enum.valueOf(jdt.class, str);
    }

    public static jdt[] values() {
        return (jdt[]) b.clone();
    }
}
