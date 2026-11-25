package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MD' uses external variables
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
public final class zy4 {
    public static final zy4 EXTRA_LARGE;
    public static final zy4 EXTRA_SMALL;
    public static final zy4 LARGE;
    public static final zy4 MD;
    public static final zy4 MEDIUM;
    public static final zy4 SMALL;
    public static final /* synthetic */ zy4[] g;
    public static final /* synthetic */ yra h;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    static {
        zy4 zy4Var = new zy4("EXTRA_SMALL", 0, 6.0f, 8.0f, 10.0f, 6.0f, 4.0f);
        EXTRA_SMALL = zy4Var;
        zy4 zy4Var2 = new zy4("SMALL", 1, 8.0f, 10.0f, 12.0f, 8.0f, 4.0f);
        SMALL = zy4Var2;
        zfx.b.getClass();
        float f = y29.C;
        float f2 = y29.D;
        float f3 = y29.E;
        zy4 zy4Var3 = new zy4("MD", 2, f, f2, f3, 8.0f, 6.0f);
        MD = zy4Var3;
        float f4 = y29.F;
        zy4 zy4Var4 = new zy4("MEDIUM", 3, f2, f2, f4, 12.0f, 6.0f);
        MEDIUM = zy4Var4;
        zy4 zy4Var5 = new zy4("LARGE", 4, f2, f3, f4, 12.0f, 6.0f);
        LARGE = zy4Var5;
        zy4 zy4Var6 = new zy4("EXTRA_LARGE", 5, f2, f3, y29.G, 12.0f, 8.0f);
        EXTRA_LARGE = zy4Var6;
        zy4[] zy4VarArr = {zy4Var, zy4Var2, zy4Var3, zy4Var4, zy4Var5, zy4Var6};
        g = zy4VarArr;
        h = new yra(zy4VarArr);
    }

    public zy4(String str, int i, float f, float f2, float f3, float f4, float f5) {
        super(str, i);
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
    }

    public static wra getEntries() {
        return h;
    }

    public static zy4 valueOf(String str) {
        return (zy4) Enum.valueOf(zy4.class, str);
    }

    public static zy4[] values() {
        return (zy4[]) g.clone();
    }

    /* JADX INFO: renamed from: getPaddingEnd-D9Ej5fM, reason: not valid java name */
    public final float m679getPaddingEndD9Ej5fM() {
        return this.d;
    }

    /* JADX INFO: renamed from: getPaddingHorizontalCollapsed-D9Ej5fM, reason: not valid java name */
    public final float m680getPaddingHorizontalCollapsedD9Ej5fM() {
        return this.b;
    }

    /* JADX INFO: renamed from: getPaddingStart-D9Ej5fM, reason: not valid java name */
    public final float m681getPaddingStartD9Ej5fM() {
        return this.c;
    }

    /* JADX INFO: renamed from: getPaddingVertical-D9Ej5fM, reason: not valid java name */
    public final float m682getPaddingVerticalD9Ej5fM() {
        return this.e;
    }

    /* JADX INFO: renamed from: getSpaceBetween-D9Ej5fM, reason: not valid java name */
    public final float m683getSpaceBetweenD9Ej5fM() {
        return this.f;
    }
}
