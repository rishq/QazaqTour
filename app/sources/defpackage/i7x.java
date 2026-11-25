package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 i7x[], still in use, count: 1, list:
  (r0v1 i7x[]) from 0x0038: CONSTRUCTOR (r0v1 i7x[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class i7x {
    Loop(R.string.stats_trail_type_loop, R.drawable.ic_denali_loop),
    OutAndBack(R.string.stats_trail_type_out_and_back, R.drawable.ic_denali_out_and_back),
    PointToPoint(R.string.stats_trail_type_point_to_point, R.drawable.ic_denali_point_to_point);

    public static final /* synthetic */ yra e;
    public final int b;
    public final int c;

    static {
        e = new yra(i7xVarArr);
    }

    public i7x(int i, int i2) {
        super(str, i);
        this.b = i;
        this.c = i2;
    }

    public static wra getEntries() {
        return e;
    }

    public static i7x valueOf(String str) {
        return (i7x) Enum.valueOf(i7x.class, str);
    }

    public static i7x[] values() {
        return (i7x[]) d.clone();
    }

    public final int getIconId() {
        return this.c;
    }

    public final int getLabelId() {
        return this.b;
    }
}
