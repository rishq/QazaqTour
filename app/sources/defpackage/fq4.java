package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fq4 {
    public static final fq4 ANDROID_FIREBASE;
    public static final fq4 UNKNOWN;
    public static final /* synthetic */ fq4[] b;

    static {
        fq4 fq4Var = new fq4("UNKNOWN", 0);
        UNKNOWN = fq4Var;
        fq4 fq4Var2 = new fq4("ANDROID_FIREBASE", 1);
        ANDROID_FIREBASE = fq4Var2;
        b = new fq4[]{fq4Var, fq4Var2};
    }

    public static fq4 valueOf(String str) {
        return (fq4) Enum.valueOf(fq4.class, str);
    }

    public static fq4[] values() {
        return (fq4[]) b.clone();
    }
}
