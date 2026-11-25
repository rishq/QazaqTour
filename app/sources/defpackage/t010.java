package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v17 t010[], still in use, count: 1, list:
  (r0v17 t010[]) from 0x0137: CONSTRUCTOR (r0v17 t010[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:312) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class t010 {
    End(R.drawable.ic_tbt_end, R.drawable.ic_tbt_end_dark),
    Continue(R.drawable.ic_tbt_follow, R.drawable.ic_tbt_follow_dark),
    KeepLeft(R.drawable.ic_tbt_keep_left, R.drawable.ic_tbt_keep_left_dark),
    KeepRight(R.drawable.ic_tbt_keep_right, R.drawable.ic_tbt_keep_right_dark),
    Left(R.drawable.ic_tbt_left, R.drawable.ic_tbt_left_dark),
    ProceedStart(R.drawable.ic_tbt_proceed_start, R.drawable.ic_tbt_proceed_start_dark),
    Right(R.drawable.ic_tbt_right, R.drawable.ic_tbt_right_dark),
    RoundaboutLeft(R.drawable.ic_tbt_roundabout_left, R.drawable.ic_tbt_roundabout_left_dark),
    RoundaboutRight(R.drawable.ic_tbt_roundabout_right, R.drawable.ic_tbt_roundabout_right_dark),
    RoundaboutStraight(R.drawable.ic_tbt_roundabout_straight, R.drawable.ic_tbt_roundabout_straight_dark),
    SharpLeft(R.drawable.ic_tbt_sharp_left, R.drawable.ic_tbt_sharp_left_dark),
    SharpRight(R.drawable.ic_tbt_sharp_right, R.drawable.ic_tbt_sharp_right_dark),
    SlightLeft(R.drawable.ic_tbt_slight_left, R.drawable.ic_tbt_slight_left_dark),
    SlightRight(R.drawable.ic_tbt_slight_right, R.drawable.ic_tbt_slight_right_dark),
    Start(R.drawable.ic_tbt_start, R.drawable.ic_tbt_start_dark),
    UTurnLeft(R.drawable.ic_tbt_uturn_left, R.drawable.ic_tbt_uturn_left_dark),
    UTurnRight(R.drawable.ic_tbt_uturn_right, R.drawable.ic_tbt_uturn_right_dark);

    public static final s010 Companion = new s010();
    public static final /* synthetic */ yra e;
    public final int b;
    public final int c;

    static {
        e = new yra(new t010[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1});
    }

    public t010(int i, int i2) {
        super(str, i);
        this.b = i;
        this.c = i2;
    }

    public static wra getEntries() {
        return e;
    }

    public static t010 valueOf(String str) {
        return (t010) Enum.valueOf(t010.class, str);
    }

    public static t010[] values() {
        return (t010[]) d.clone();
    }

    public final x8g getSource(rk5 rk5Var, int i) {
        return ((Boolean) ((wce) rk5Var).n(b39.g)).booleanValue() ? new w8g(this.c) : new w8g(this.b);
    }

    public final int notificationResId(boolean z) {
        return z ? this.c : this.b;
    }
}
