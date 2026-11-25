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
/* JADX INFO: loaded from: classes3.dex */
public final class v7x {
    public static final v7x Compact;
    public static final v7x Default;
    public static final /* synthetic */ v7x[] j;
    public static final /* synthetic */ yra k;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final m8g g;
    public final uiy h;
    public final byte i;

    static {
        zfx.b.getClass();
        float f = y29.G;
        float f2 = y29.E;
        float f3 = y29.D;
        m8g m8gVar = m8g.Medium;
        uiy uiyVar = uiy.Size100;
        v7x v7xVar = new v7x("Default", 0, f, f2, f3, f2, f, m8gVar, uiyVar, 2);
        Default = v7xVar;
        float f4 = y29.A;
        v7x v7xVar2 = new v7x("Compact", 1, f4, f3, 0.0f, f4, f3, m8g.ExtraSmall, uiyVar, 1);
        Compact = v7xVar2;
        v7x[] v7xVarArr = {v7xVar, v7xVar2};
        j = v7xVarArr;
        k = new yra(v7xVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v7x(String str, int i, float f, float f2, float f3, float f4, float f5, m8g m8gVar, uiy uiyVar, int i2) {
        super(str, i);
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = m8gVar;
        this.h = uiyVar;
        this.i = i2;
    }

    public static wra getEntries() {
        return k;
    }

    public static v7x valueOf(String str) {
        return (v7x) Enum.valueOf(v7x.class, str);
    }

    public static v7x[] values() {
        return (v7x[]) j.clone();
    }

    /* JADX INFO: renamed from: getBottomPadding-D9Ej5fM$shared_details_ui_stats, reason: not valid java name */
    public final float m652getBottomPaddingD9Ej5fM$shared_details_ui_stats() {
        return this.d;
    }

    /* JADX INFO: renamed from: getDividerEndPadding-D9Ej5fM$shared_details_ui_stats, reason: not valid java name */
    public final float m653getDividerEndPaddingD9Ej5fM$shared_details_ui_stats() {
        return this.e;
    }

    /* JADX INFO: renamed from: getHorizontalSpacing-D9Ej5fM$shared_details_ui_stats, reason: not valid java name */
    public final float m654getHorizontalSpacingD9Ej5fM$shared_details_ui_stats() {
        return this.b;
    }

    public final m8g getIconSize$shared_details_ui_stats() {
        return this.g;
    }

    public final int getLabelMaxLines$shared_details_ui_stats() {
        return this.i;
    }

    public final uiy getLabelTextStyle$shared_details_ui_stats() {
        return this.h;
    }

    /* JADX INFO: renamed from: getValueMinHeight-D9Ej5fM$shared_details_ui_stats, reason: not valid java name */
    public final float m655getValueMinHeightD9Ej5fM$shared_details_ui_stats() {
        return this.f;
    }

    /* JADX INFO: renamed from: getVerticalSpacing-D9Ej5fM$shared_details_ui_stats, reason: not valid java name */
    public final float m656getVerticalSpacingD9Ej5fM$shared_details_ui_stats() {
        return this.c;
    }
}
