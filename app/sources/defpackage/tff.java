package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 tff[], still in use, count: 1, list:
  (r0v1 tff[]) from 0x002f: CONSTRUCTOR (r0v1 tff[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:48) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class tff {
    MOST_POPULAR(R.string.most_popular),
    A_Z(R.string.guides_sort_a_z),
    LOCATION(R.string.location);

    public static final sff Companion = new sff();
    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(new tff[]{r0, r1, r2});
    }

    public tff(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static tff valueOf(String str) {
        return (tff) Enum.valueOf(tff.class, str);
    }

    public static tff[] values() {
        return (tff[]) c.clone();
    }

    public final int getTextResId() {
        return this.b;
    }
}
