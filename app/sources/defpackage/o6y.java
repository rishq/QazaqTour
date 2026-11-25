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
public final class o6y {
    public static final o6y Medium;
    public static final o6y Small;
    public static final /* synthetic */ o6y[] e;
    public static final /* synthetic */ yra f;
    public final uiy b;
    public final float c;
    public final float d;

    static {
        uiy uiyVar = uiy.Size200;
        zfx.b.getClass();
        float f2 = y29.A;
        o6y o6yVar = new o6y("Medium", 0, uiyVar, 12.0f, f2);
        Medium = o6yVar;
        o6y o6yVar2 = new o6y("Small", 1, uiy.Size100, 8.0f, f2);
        Small = o6yVar2;
        o6y[] o6yVarArr = {o6yVar, o6yVar2};
        e = o6yVarArr;
        f = new yra(o6yVarArr);
    }

    public o6y(String str, int i, uiy uiyVar, float f2, float f3) {
        super(str, i);
        this.b = uiyVar;
        this.c = f2;
        this.d = f3;
    }

    public static wra getEntries() {
        return f;
    }

    public static o6y valueOf(String str) {
        return (o6y) Enum.valueOf(o6y.class, str);
    }

    public static o6y[] values() {
        return (o6y[]) e.clone();
    }

    /* JADX INFO: renamed from: getHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m577getHorizontalPaddingD9Ej5fM() {
        return this.c;
    }

    public final uiy getTextStyle() {
        return this.b;
    }

    /* JADX INFO: renamed from: getVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m578getVerticalPaddingD9Ej5fM() {
        return this.d;
    }
}
