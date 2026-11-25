package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 s000[], still in use, count: 1, list:
  (r0v1 s000[]) from 0x003e: CONSTRUCTOR (r0v1 s000[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:63) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s000 {
    AboutTheRoute(new bpy(R.string.trail_details_category_about_the_route)),
    WeatherAndTrailConditions(new bpy(R.string.trail_details_category_weather_and_trail_conditions)),
    PlanYourVisit(new bpy(R.string.trail_details_category_plan_your_visit));

    public static final /* synthetic */ yra d;
    public final bpy b;

    static {
        d = new yra(s000VarArr);
    }

    public s000(bpy bpyVar) {
        super(str, i);
        this.b = bpyVar;
    }

    public static wra getEntries() {
        return d;
    }

    public static s000 valueOf(String str) {
        return (s000) Enum.valueOf(s000.class, str);
    }

    public static s000[] values() {
        return (s000[]) c.clone();
    }

    public final cpy getTitle() {
        return this.b;
    }
}
