package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class f1 {
    public static final f1 BACKING_FIELD;
    public static final f1 DELEGATE_FIELD;
    public static final f1 PROPERTY;
    public static final /* synthetic */ f1[] b;

    static {
        f1 f1Var = new f1("PROPERTY", 0);
        PROPERTY = f1Var;
        f1 f1Var2 = new f1("BACKING_FIELD", 1);
        BACKING_FIELD = f1Var2;
        f1 f1Var3 = new f1("DELEGATE_FIELD", 2);
        DELEGATE_FIELD = f1Var3;
        b = new f1[]{f1Var, f1Var2, f1Var3};
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) b.clone();
    }
}
