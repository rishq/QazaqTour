package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kpt[], still in use, count: 1, list:
  (r0v1 kpt[]) from 0x0061: CONSTRUCTOR (r0v1 kpt[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:98) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kpt {
    ONE_STAR(1.0f, R.string.save_flow_one_star_message),
    TWO_STARS(2.0f, R.string.save_flow_two_star_message),
    THREE_STARS(3.0f, R.string.save_flow_three_star_message),
    FOUR_STARS(4.0f, R.string.save_flow_four_star_message),
    FIVE_STARS(5.0f, R.string.save_flow_five_star_message),
    NOT_SET(0.0f, R.string.save_flow_no_rating_message);

    public static final jpt Companion = new jpt();
    public static final /* synthetic */ yra e;
    public final float b;
    public final int c;

    static {
        e = new yra(new kpt[]{r0, r1, r2, r3, r4, r5});
    }

    public kpt(float f, int i) {
        super(str, i);
        this.b = f;
        this.c = i;
    }

    public static wra getEntries() {
        return e;
    }

    public static kpt valueOf(String str) {
        return (kpt) Enum.valueOf(kpt.class, str);
    }

    public static kpt[] values() {
        return (kpt[]) d.clone();
    }

    public final float getFloatValue() {
        return this.b;
    }

    public final int getRatingMeaningStringRes() {
        return this.c;
    }
}
