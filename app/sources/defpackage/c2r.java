package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'TrailFlyover' uses external variables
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
public final class c2r {
    public static final c2r AdvancedConditions;
    public static final c2r CustomRoutes;
    public static final c2r PhotoTour;
    public static final c2r TrailFlyover;
    public static final /* synthetic */ c2r[] e;
    public static final /* synthetic */ yra f;
    public final long b;
    public final long c;
    public final b2r d;

    static {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.SECONDS;
        c2r c2rVar = new c2r(0, bb20.G0(3, cv9Var), bb20.F0(0.8d, cv9Var), "TrailFlyover");
        TrailFlyover = c2rVar;
        c2r c2rVar2 = new c2r(1, bb20.G0(2, cv9Var), bb20.G0(2, cv9Var), "PhotoTour");
        PhotoTour = c2rVar2;
        long jG0 = bb20.G0(60, cv9Var);
        wu9.c.getClass();
        c2r c2rVar3 = new c2r(2, jG0, 0L, "CustomRoutes");
        CustomRoutes = c2rVar3;
        c2r c2rVar4 = new c2r(3, bb20.G0(10, cv9Var), 0L, "AdvancedConditions");
        AdvancedConditions = c2rVar4;
        c2r[] c2rVarArr = {c2rVar, c2rVar2, c2rVar3, c2rVar4};
        e = c2rVarArr;
        f = new yra(c2rVarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2r(int i, long j, long j2, String str) {
        super(str, i);
        b2r b2rVar = b2r.AfterInitialDuration;
        this.b = j;
        this.c = j2;
        this.d = b2rVar;
    }

    public static wra getEntries() {
        return f;
    }

    public static c2r valueOf(String str) {
        return (c2r) Enum.valueOf(c2r.class, str);
    }

    public static c2r[] values() {
        return (c2r[]) e.clone();
    }

    /* JADX INFO: renamed from: getInitialDuration-UwyO8pc, reason: not valid java name */
    public final long m42getInitialDurationUwyO8pc() {
        return this.b;
    }

    public final b2r getMarkShownStrategy() {
        return this.d;
    }

    /* JADX INFO: renamed from: getSubsequentDuration-UwyO8pc, reason: not valid java name */
    public final long m43getSubsequentDurationUwyO8pc() {
        return this.c;
    }

    public final boolean isOneTime() {
        wu9.c.getClass();
        return wu9.d(this.b, wu9.d);
    }
}
