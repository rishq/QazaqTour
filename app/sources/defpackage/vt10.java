package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 vt10[], still in use, count: 1, list:
  (r0v1 vt10[]) from 0x0063: CONSTRUCTOR (r0v1 vt10[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:100) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class vt10 {
    STATS(R.string.user_stats),
    PHOTOS(R.string.user_photos),
    REVIEWS(R.string.user_reviews),
    ACTIVITIES(R.string.user_recorded),
    COMPLETED(R.string.user_completed),
    LISTS(R.string.user_lists),
    MAPS(R.string.user_maps);

    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(vt10VarArr);
    }

    public vt10(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static vt10 valueOf(String str) {
        return (vt10) Enum.valueOf(vt10.class, str);
    }

    public static vt10[] values() {
        return (vt10[]) c.clone();
    }

    public final int getLabelResId() {
        return this.b;
    }
}
