package defpackage;

import java.time.Month;
import java.util.Set;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 y4l[], still in use, count: 1, list:
  (r0v1 y4l[]) from 0x0074: CONSTRUCTOR (r0v1 y4l[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:117) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class y4l {
    Spring(4675310L, w52.a0(new Month[]{Month.MARCH, Month.APRIL, Month.MAY})),
    Summer(4675324L, w52.a0(new Month[]{Month.JUNE, Month.JULY, Month.AUGUST})),
    Fall(4675325L, w52.a0(new Month[]{Month.SEPTEMBER, Month.OCTOBER, Month.NOVEMBER})),
    Winter(4675326L, w52.a0(new Month[]{Month.DECEMBER, Month.JANUARY, Month.FEBRUARY}));

    public static final x4l Companion = new x4l();
    public static final /* synthetic */ yra e;
    public final int b;
    public final Set c;

    static {
        e = new yra(new y4l[]{r0, r1, r2, r3});
    }

    public y4l(long j, Set set) {
        super(str, i);
        this.b = (int) j;
        this.c = set;
    }

    public static wra getEntries() {
        return e;
    }

    public static y4l valueOf(String str) {
        return (y4l) Enum.valueOf(y4l.class, str);
    }

    public static y4l[] values() {
        return (y4l[]) d.clone();
    }

    public final String getApplicationUrl() {
        return d6e.i(this.b, "https://www.recreation.gov/permits/");
    }

    public final Set<Month> getMonths() {
        return this.c;
    }

    public final long getPeriodId() {
        return ((long) ordinal()) + 117;
    }

    public final long getRecGovPermitId() {
        return this.b;
    }
}
