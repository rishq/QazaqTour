package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ConditionsGraph' uses external variables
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
public final class rmo {
    public static final rmo AirQuality;
    public static final rmo ConditionsGraph;
    public static final rmo ConditionsParams;
    public static final rmo Precipitation;
    public static final rmo Reviews;
    public static final rmo SunAndMoon;
    public static final rmo SurfaceType;
    public static final rmo Temperature;
    public static final /* synthetic */ rmo[] c;
    public static final /* synthetic */ yra d;
    public final gv0 b;

    static {
        rmo rmoVar = new rmo("Reviews", 0, gv0.RelatedReviews);
        Reviews = rmoVar;
        gv0 gv0Var = gv0.Unknown;
        rmo rmoVar2 = new rmo("ConditionsGraph", 1, gv0Var);
        ConditionsGraph = rmoVar2;
        rmo rmoVar3 = new rmo("ConditionsParams", 2, gv0Var);
        ConditionsParams = rmoVar3;
        rmo rmoVar4 = new rmo("Precipitation", 3, gv0.Precipitation);
        Precipitation = rmoVar4;
        rmo rmoVar5 = new rmo("Temperature", 4, gv0.Temperature);
        Temperature = rmoVar5;
        rmo rmoVar6 = new rmo("AirQuality", 5, gv0.AirQuality);
        AirQuality = rmoVar6;
        rmo rmoVar7 = new rmo("SunAndMoon", 6, gv0.SunAndMoon);
        SunAndMoon = rmoVar7;
        rmo rmoVar8 = new rmo("SurfaceType", 7, gv0Var);
        SurfaceType = rmoVar8;
        rmo[] rmoVarArr = {rmoVar, rmoVar2, rmoVar3, rmoVar4, rmoVar5, rmoVar6, rmoVar7, rmoVar8};
        c = rmoVarArr;
        d = new yra(rmoVarArr);
    }

    public rmo(String str, int i, gv0 gv0Var) {
        super(str, i);
        this.b = gv0Var;
    }

    public static wra getEntries() {
        return d;
    }

    public static rmo valueOf(String str) {
        return (rmo) Enum.valueOf(rmo.class, str);
    }

    public static rmo[] values() {
        return (rmo[]) c.clone();
    }

    public final gv0 getAnalyticsValue() {
        return this.b;
    }
}
