package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Sm' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class na4 {
    public static final na4 Lg;
    public static final na4 Md;
    public static final na4 NoPaddingXl;
    public static final na4 Sm;
    public static final /* synthetic */ na4[] d;
    public static final /* synthetic */ yra e;
    public final float b;
    public final float c;

    static {
        float f = y29.C;
        float f2 = y29.q;
        na4 na4Var = new na4("Sm", 0, f, f2);
        Sm = na4Var;
        na4 na4Var2 = new na4("Md", 1, y29.E, f2);
        Md = na4Var2;
        float f3 = y29.G;
        float f4 = y29.r;
        na4 na4Var3 = new na4("Lg", 2, f3, f4);
        Lg = na4Var3;
        na4 na4Var4 = new na4("NoPaddingXl", 3, 0.0f, f4);
        NoPaddingXl = na4Var4;
        na4[] na4VarArr = {na4Var, na4Var2, na4Var3, na4Var4};
        d = na4VarArr;
        e = new yra(na4VarArr);
    }

    public na4(String str, int i, float f, float f2) {
        super(str, i);
        this.b = f;
        this.c = f2;
    }

    public static wra getEntries() {
        return e;
    }

    public static na4 valueOf(String str) {
        return (na4) Enum.valueOf(na4.class, str);
    }

    public static na4[] values() {
        return (na4[]) d.clone();
    }

    /* JADX INFO: renamed from: getPadding-D9Ej5fM, reason: not valid java name */
    public final float m572getPaddingD9Ej5fM() {
        return this.b;
    }

    /* JADX INFO: renamed from: getRadius-D9Ej5fM, reason: not valid java name */
    public final float m573getRadiusD9Ej5fM() {
        return this.c;
    }
}
