package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Active' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tv1 {
    public static final tv1 Active;
    public static final tv1 Inactive;
    public static final tv1 Static;
    public static final /* synthetic */ tv1[] e;
    public static final /* synthetic */ yra f;
    public final xfx b;
    public final ufx c;
    public final float d;

    static {
        mx8 mx8Var = zfx.a;
        py8 py8Var = py8.d;
        l29 l29Var = l29.d;
        o29 o29Var = o29.d;
        ry8 ry8Var = ry8.d;
        tv1 tv1Var = new tv1("Active", 0, l29Var, l29Var, 4.0f);
        Active = tv1Var;
        tv1 tv1Var2 = new tv1("Static", 1, l29Var, o29Var, 2.0f);
        Static = tv1Var2;
        tv1 tv1Var3 = new tv1("Inactive", 2, o29Var, o29Var, 2.0f);
        Inactive = tv1Var3;
        tv1[] tv1VarArr = {tv1Var, tv1Var2, tv1Var3};
        e = tv1VarArr;
        f = new yra(tv1VarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv1(String str, int i, xfx xfxVar, ufx ufxVar, float f2) {
        super(str, i);
        py8 py8Var = py8.d;
        o29 o29Var = o29.d;
        ry8 ry8Var = ry8.d;
        this.b = xfxVar;
        this.c = ufxVar;
        this.d = f2;
    }

    public static wra getEntries() {
        return f;
    }

    public static tv1 valueOf(String str) {
        return (tv1) Enum.valueOf(tv1.class, str);
    }

    public static tv1[] values() {
        return (tv1[]) e.clone();
    }

    public final vfx getBackgroundColor() {
        return py8.d;
    }

    public final ufx getIconBackgroundColor() {
        return ry8.d;
    }

    public final ufx getIconColor() {
        return this.c;
    }

    public final xfx getLabelColor() {
        return this.b;
    }

    /* JADX INFO: renamed from: getPadding-D9Ej5fM, reason: not valid java name */
    public final float m646getPaddingD9Ej5fM() {
        return this.d;
    }

    public final xfx getSubtextColor() {
        return o29.d;
    }

    public final boolean isActive() {
        return this == Active;
    }
}
