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
public final class qw2 {
    public static final pw2 Companion;
    public static final qw2 Large;
    public static final qw2 Medium;
    public static final qw2 Small;
    public static final qw2 XSmall;
    public static final /* synthetic */ qw2[] f;
    public static final /* synthetic */ yra g;
    public final float b;
    public final float c;
    public final float d;
    public final uiy e;

    static {
        qw2 qw2Var = new qw2("XSmall", 0, 16.0f, 1.0f, 4.0f, uiy.Size50);
        XSmall = qw2Var;
        qw2 qw2Var2 = new qw2("Small", 1, 24.0f, 1.0f, 6.0f, uiy.Size100);
        Small = qw2Var2;
        uiy uiyVar = uiy.Size200;
        qw2 qw2Var3 = new qw2("Medium", 2, 32.0f, 2.0f, 6.0f, uiyVar);
        Medium = qw2Var3;
        qw2 qw2Var4 = new qw2("Large", 3, 48.0f, 2.0f, 6.0f, uiyVar);
        Large = qw2Var4;
        qw2[] qw2VarArr = {qw2Var, qw2Var2, qw2Var3, qw2Var4};
        f = qw2VarArr;
        g = new yra(qw2VarArr);
        Companion = new pw2();
    }

    public qw2(String str, int i, float f2, float f3, float f4, uiy uiyVar) {
        super(str, i);
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = uiyVar;
    }

    public static wra getEntries() {
        return g;
    }

    public static qw2 valueOf(String str) {
        return (qw2) Enum.valueOf(qw2.class, str);
    }

    public static qw2[] values() {
        return (qw2[]) f.clone();
    }

    /* JADX INFO: renamed from: getAvatarOverlapDp-D9Ej5fM, reason: not valid java name */
    public final float m632getAvatarOverlapDpD9Ej5fM() {
        return this.d;
    }

    /* JADX INFO: renamed from: getBorderStroke-D9Ej5fM, reason: not valid java name */
    public final float m633getBorderStrokeD9Ej5fM() {
        return this.c;
    }

    /* JADX INFO: renamed from: getImageSize-D9Ej5fM, reason: not valid java name */
    public final float m634getImageSizeD9Ej5fM() {
        return this.b;
    }

    public final uiy getTextStyle() {
        return this.e;
    }
}
