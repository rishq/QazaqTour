package defpackage;

import android.icu.text.DecimalFormat;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 hyr[], still in use, count: 1, list:
  (r0v1 hyr[]) from 0x0081: CONSTRUCTOR (r0v1 hyr[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:130) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class hyr {
    Any(0.0d),
    OverThreePointFive(3.5d),
    OverFour(4.0d),
    OverFourPointFive(4.5d),
    OverFourPointSix(4.6d),
    OverFourPointSeven(4.7d),
    OverFourPointEight(4.8d),
    OverFourPointNine(4.9d),
    Five(5.0d);

    public static final gyr Companion = new gyr();
    public static final /* synthetic */ yra d;
    public final double b;

    static {
        d = new yra(new hyr[]{r0, r1, r2, r3, r4, r5, r6, r7, r8});
    }

    public hyr(double d2) {
        super(str, i);
        this.b = d2;
    }

    public static wra getEntries() {
        return d;
    }

    public static hyr valueOf(String str) {
        return (hyr) Enum.valueOf(hyr.class, str);
    }

    public static hyr[] values() {
        return (hyr[]) c.clone();
    }

    public final double getQueryValue() {
        return this.b;
    }

    @Override // java.lang.Enum
    public String toString() {
        String str = new DecimalFormat("0.0").format(this.b);
        str.getClass();
        return str;
    }
}
