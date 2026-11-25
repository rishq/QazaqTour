package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fq10 {
    public static final fq10 ACTIVE;
    public static final fq10 INACTIVE;
    public static final /* synthetic */ fq10[] b;

    static {
        fq10 fq10Var = new fq10("ACTIVE", 0);
        ACTIVE = fq10Var;
        fq10 fq10Var2 = new fq10("INACTIVE", 1);
        INACTIVE = fq10Var2;
        b = new fq10[]{fq10Var, fq10Var2};
    }

    public static fq10 valueOf(String str) {
        return (fq10) Enum.valueOf(fq10.class, str);
    }

    public static fq10[] values() {
        return (fq10[]) b.clone();
    }
}
