package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 q5t[], still in use, count: 1, list:
  (r0v1 q5t[]) from 0x0090: CONSTRUCTOR (r0v1 q5t[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:145) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class q5t {
    Route(R.string.report_issue_type_route, xwt.TYPE),
    TrailInfo(R.string.report_issue_type_trail_info, "trail-info"),
    DirectionsToTrailhead(R.string.report_issue_type_directions_to_trailhead, "directions-trailhead"),
    TrailName(R.string.report_issue_type_trail_name, "trail-name"),
    ClosureOrPrivateProperty(R.string.report_issue_type_closure_or_private_property, "closure-private-property"),
    Activities(R.string.report_issue_type_activities, ggz.ACTIVITY),
    Suitability(R.string.report_issue_type_suitability, "suitability"),
    Obstacles(R.string.report_issue_type_obstacles, "obstacles"),
    Other(R.string.report_issue_type_other, "other");

    public static final /* synthetic */ yra e;
    public final String b;
    public final int c;

    static {
        e = new yra(q5tVarArr);
    }

    public q5t(int i, String str) {
        super(str, i);
        this.b = str;
        this.c = i;
    }

    public static wra getEntries() {
        return e;
    }

    public static q5t valueOf(String str) {
        return (q5t) Enum.valueOf(q5t.class, str);
    }

    public static q5t[] values() {
        return (q5t[]) d.clone();
    }

    public final String getId() {
        return this.b;
    }

    public final int getLabel() {
        return this.c;
    }
}
