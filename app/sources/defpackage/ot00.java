package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ot00[], still in use, count: 1, list:
  (r0v1 ot00[]) from 0x0038: CONSTRUCTOR (r0v1 ot00[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
@lmv
public final class ot00 {
    SearchResult(ae0.SearchResult),
    ExploreTabListView(ae0.ExploreTabListView),
    ParkPage(ae0.ParkPage),
    SharedItinerary(ae0.TripPlannerNonOwnerView);

    public static final /* synthetic */ yra e;
    public final ae0 b;
    public static final nt00 Companion = new nt00();
    public static final xvh c = myh.a(f2i.PUBLICATION, new wi00(HttpConstants.CR));

    static {
        e = new yra(new ot00[]{r0, r1, r2, r3});
    }

    public ot00(ae0 ae0Var) {
        super(str, i);
        this.b = ae0Var;
    }

    public static wra getEntries() {
        return e;
    }

    public static ot00 valueOf(String str) {
        return (ot00) Enum.valueOf(ot00.class, str);
    }

    public static ot00[] values() {
        return (ot00[]) d.clone();
    }

    public final ae0 getAnalyticsEnum() {
        return this.b;
    }
}
