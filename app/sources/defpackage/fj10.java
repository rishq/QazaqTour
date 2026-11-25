package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SecondPageView' uses external variables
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
public final class fj10 {
    public static final fj10 BackOnlineUpsell;
    public static final fj10 BackpackingTrailDownloaded;
    public static final fj10 BackpackingTrailSaved;
    public static final fj10 MultipleDistinctTrailsViewed;
    public static final fj10 NavigatorTrailScreenshot;
    public static final fj10 PostNavCachedOfflineMap;
    public static final fj10 SecondPageView;
    public static final fj10 SingleTrailViewedMultipleTimes;
    public static final fj10 TrailAddedToSaved;
    public static final fj10 TrailAddedToSavedTDP;
    public static final fj10 TrailDirectionsTapped;
    public static final /* synthetic */ fj10[] d;
    public static final /* synthetic */ yra e;
    public final long b;
    public final long c;

    static {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.DAYS;
        fj10 fj10Var = new fj10(0, bb20.G0(7, cv9Var), bb20.G0(7, cv9Var), "SecondPageView");
        SecondPageView = fj10Var;
        wu9.c.getClass();
        fj10 fj10Var2 = new fj10("NavigatorTrailScreenshot", 1, 0L);
        NavigatorTrailScreenshot = fj10Var2;
        fj10 fj10Var3 = new fj10("MultipleDistinctTrailsViewed", 2, bb20.G0(14, cv9Var));
        MultipleDistinctTrailsViewed = fj10Var3;
        fj10 fj10Var4 = new fj10(3, bb20.G0(14, cv9Var), bb20.G0(14, cv9Var), "SingleTrailViewedMultipleTimes");
        SingleTrailViewedMultipleTimes = fj10Var4;
        fj10 fj10Var5 = new fj10(4, bb20.G0(14, cv9Var), bb20.G0(14, cv9Var), "TrailAddedToSaved");
        TrailAddedToSaved = fj10Var5;
        fj10 fj10Var6 = new fj10("TrailAddedToSavedTDP", 5, bb20.G0(24, cv9.HOURS));
        TrailAddedToSavedTDP = fj10Var6;
        fj10 fj10Var7 = new fj10("BackpackingTrailSaved", 6, bb20.G0(7, cv9Var));
        BackpackingTrailSaved = fj10Var7;
        fj10 fj10Var8 = new fj10("BackpackingTrailDownloaded", 7, bb20.G0(7, cv9Var));
        BackpackingTrailDownloaded = fj10Var8;
        fj10 fj10Var9 = new fj10(8, bb20.G0(14, cv9Var), bb20.G0(14, cv9Var), "TrailDirectionsTapped");
        TrailDirectionsTapped = fj10Var9;
        fj10 fj10Var10 = new fj10(9, bb20.G0(365, cv9Var), bb20.G0(365, cv9Var), "BackOnlineUpsell");
        BackOnlineUpsell = fj10Var10;
        fj10 fj10Var11 = new fj10(10, bb20.G0(365, cv9Var), bb20.G0(365, cv9Var), "PostNavCachedOfflineMap");
        PostNavCachedOfflineMap = fj10Var11;
        fj10[] fj10VarArr = {fj10Var, fj10Var2, fj10Var3, fj10Var4, fj10Var5, fj10Var6, fj10Var7, fj10Var8, fj10Var9, fj10Var10, fj10Var11};
        d = fj10VarArr;
        e = new yra(fj10VarArr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fj10(String str, int i, long j) {
        this(i, j, 0L, str);
        wu9.c.getClass();
    }

    public static wra getEntries() {
        return e;
    }

    public static fj10 valueOf(String str) {
        return (fj10) Enum.valueOf(fj10.class, str);
    }

    public static fj10[] values() {
        return (fj10[]) d.clone();
    }

    /* JADX INFO: renamed from: getSelfCooloff-UwyO8pc, reason: not valid java name */
    public final long m415getSelfCooloffUwyO8pc() {
        return this.b;
    }

    /* JADX INFO: renamed from: getSnoozeDuration-UwyO8pc, reason: not valid java name */
    public final long m416getSnoozeDurationUwyO8pc() {
        return this.c;
    }

    public fj10(int i, long j, long j2, String str) {
        super(str, i);
        this.b = j;
        this.c = j2;
    }
}
