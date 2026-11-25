package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Default' uses external variables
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
public final class yzz {
    public static final yzz Default;
    public static final yzz Peak;
    public static final /* synthetic */ yzz[] f;
    public static final /* synthetic */ yra g;
    public final ufx b;
    public final cso c;
    public final float d;
    public final float e;

    static {
        mx8 mx8Var = zfx.a;
        ry8 ry8Var = ry8.d;
        zfx.b.getClass();
        float f2 = y29.D;
        float f3 = y29.C;
        yzz yzzVar = new yzz("Default", 0, ry8Var, new cso(f2, f3, f2, f3), f2, y29.A);
        Default = yzzVar;
        yzz yzzVar2 = new yzz("Peak", 1, ny8.d, new cso(f3, f3, f3, f3), f3, 0.0f);
        Peak = yzzVar2;
        yzz[] yzzVarArr = {yzzVar, yzzVar2};
        f = yzzVarArr;
        g = new yra(yzzVarArr);
    }

    public yzz(String str, int i, ufx ufxVar, cso csoVar, float f2, float f3) {
        super(str, i);
        this.b = ufxVar;
        this.c = csoVar;
        this.d = f2;
        this.e = f3;
    }

    public static wra getEntries() {
        return g;
    }

    public static yzz valueOf(String str) {
        return (yzz) Enum.valueOf(yzz.class, str);
    }

    public static yzz[] values() {
        return (yzz[]) f.clone();
    }

    public final ufx getBackgroundColor() {
        return this.b;
    }

    public final aso getContentPadding() {
        return this.c;
    }

    /* JADX INFO: renamed from: getCopySpacing-D9Ej5fM, reason: not valid java name */
    public final float m675getCopySpacingD9Ej5fM() {
        return this.e;
    }

    /* JADX INFO: renamed from: getIllustrationSpacing-D9Ej5fM, reason: not valid java name */
    public final float m676getIllustrationSpacingD9Ej5fM() {
        return this.d;
    }
}
