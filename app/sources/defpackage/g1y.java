package defpackage;

import java.util.Set;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 g1y[], still in use, count: 1, list:
  (r0v1 g1y[]) from 0x0070: CONSTRUCTOR (r0v1 g1y[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:113) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class g1y {
    MAP(w52.a0(new i1y[]{i1y.MAP_PHOTO_UPDATE, i1y.MAP, i1y.MAP_PHOTO})),
    LIST(luv.b(i1y.LIST)),
    REVIEW(luv.b(i1y.REVIEW)),
    LIVE_SHARE(luv.b(i1y.LIVE_SHARE)),
    TRAIL_PHOTO(luv.b(i1y.TRAIL_PHOTO)),
    ME(luv.b(i1y.ME));

    public static final /* synthetic */ yra d;
    public final Set b;

    static {
        d = new yra(g1yVarArr);
    }

    public g1y(Set set) {
        super(str, i);
        this.b = set;
    }

    public static wra getEntries() {
        return d;
    }

    public static g1y valueOf(String str) {
        return (g1y) Enum.valueOf(g1y.class, str);
    }

    public static g1y[] values() {
        return (g1y[]) c.clone();
    }

    public final Set<i1y> getTaskNames() {
        return this.b;
    }
}
