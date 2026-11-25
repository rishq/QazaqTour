package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Medium' uses external variables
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
public final class fu9 {
    public static final fu9 Large;
    public static final fu9 Medium;
    public static final fu9 Small;
    public static final /* synthetic */ fu9[] g;
    public static final /* synthetic */ yra h;
    public final float b;
    public final viy c;
    public final float d;
    public final float e;
    public final float f;

    static {
        zfx.b.getClass();
        fu9 fu9Var = new fu9("Small", 0, y29.t, viy.Size100, y29.C, 10.0f, 2.0f);
        Small = fu9Var;
        viy viyVar = viy.Size150;
        float f = y29.D;
        fu9 fu9Var2 = new fu9("Medium", 1, 40.0f, viyVar, 10.0f, f, 6.0f);
        Medium = fu9Var2;
        fu9 fu9Var3 = new fu9("Large", 2, y29.u, viy.Size200, f, f, 6.0f);
        Large = fu9Var3;
        fu9[] fu9VarArr = {fu9Var, fu9Var2, fu9Var3};
        g = fu9VarArr;
        h = new yra(fu9VarArr);
    }

    public fu9(String str, int i, float f, viy viyVar, float f2, float f3, float f4) {
        super(str, i);
        this.b = f;
        this.c = viyVar;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public static wra getEntries() {
        return h;
    }

    public static fu9 valueOf(String str) {
        return (fu9) Enum.valueOf(fu9.class, str);
    }

    public static fu9[] values() {
        return (fu9[]) g.clone();
    }

    /* JADX INFO: renamed from: getContentSpacing-D9Ej5fM, reason: not valid java name */
    public final float m419getContentSpacingD9Ej5fM() {
        return this.f;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m420getMinHeightD9Ej5fM() {
        return this.b;
    }

    /* JADX INFO: renamed from: getPaddingHorizontal-D9Ej5fM, reason: not valid java name */
    public final float m421getPaddingHorizontalD9Ej5fM() {
        return this.e;
    }

    /* JADX INFO: renamed from: getPaddingVertical-D9Ej5fM, reason: not valid java name */
    public final float m422getPaddingVerticalD9Ej5fM() {
        return this.d;
    }

    public final viy getTextStyle() {
        return this.c;
    }
}
