package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SMALL' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xp3 {
    public static final xp3 EXTRA_LARGE;
    public static final xp3 LARGE;
    public static final xp3 MD;
    public static final xp3 MEDIUM;
    public static final xp3 SMALL;
    public static final /* synthetic */ xp3[] f;
    public static final /* synthetic */ yra g;
    public final float b;
    public final wiy c;
    public final float d;
    public final float e;

    static {
        wiy wiyVar = wiy.Size100;
        zfx.b.getClass();
        float f2 = y29.E;
        xp3 xp3Var = new xp3("SMALL", 0, 36.0f, wiyVar, 8.0f, f2);
        SMALL = xp3Var;
        xp3 xp3Var2 = new xp3("MD", 1, 40.0f, wiy.Size150, 10.0f, f2);
        MD = xp3Var2;
        wiy wiyVar2 = wiy.Size200;
        float f3 = y29.F;
        xp3 xp3Var3 = new xp3("MEDIUM", 2, 48.0f, wiyVar2, 12.0f, f3);
        MEDIUM = xp3Var3;
        xp3 xp3Var4 = new xp3("LARGE", 3, 48.0f, wiyVar2, 12.0f, f3);
        LARGE = xp3Var4;
        xp3 xp3Var5 = new xp3("EXTRA_LARGE", 4, 56.0f, wiy.Size300, 13.0f, y29.G);
        EXTRA_LARGE = xp3Var5;
        xp3[] xp3VarArr = {xp3Var, xp3Var2, xp3Var3, xp3Var4, xp3Var5};
        f = xp3VarArr;
        g = new yra(xp3VarArr);
    }

    public xp3(String str, int i, float f2, wiy wiyVar, float f3, float f4) {
        super(str, i);
        this.b = f2;
        this.c = wiyVar;
        this.d = f3;
        this.e = f4;
    }

    public static wra getEntries() {
        return g;
    }

    public static xp3 valueOf(String str) {
        return (xp3) Enum.valueOf(xp3.class, str);
    }

    public static xp3[] values() {
        return (xp3[]) f.clone();
    }

    /* JADX INFO: renamed from: getAccessibilityHeight-D9Ej5fM, reason: not valid java name */
    public final float m669getAccessibilityHeightD9Ej5fM() {
        return m670getAccessibilityPaddingD9Ej5fM() + this.b;
    }

    /* JADX INFO: renamed from: getAccessibilityPadding-D9Ej5fM, reason: not valid java name */
    public final float m670getAccessibilityPaddingD9Ej5fM() {
        float f2 = 48.0f - this.b;
        if (f2 < 0.0f) {
            return 0.0f;
        }
        return f2;
    }

    /* JADX INFO: renamed from: getButtonVisualHeight-D9Ej5fM, reason: not valid java name */
    public final float m671getButtonVisualHeightD9Ej5fM() {
        return this.b;
    }

    /* JADX INFO: renamed from: getPaddingHorizontal-D9Ej5fM, reason: not valid java name */
    public final float m672getPaddingHorizontalD9Ej5fM() {
        return this.e;
    }

    /* JADX INFO: renamed from: getPaddingVertical-D9Ej5fM, reason: not valid java name */
    public final float m673getPaddingVerticalD9Ej5fM() {
        return this.d;
    }

    public final wiy getTextSize() {
        return this.c;
    }
}
