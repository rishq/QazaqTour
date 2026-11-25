package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qqn[], still in use, count: 1, list:
  (r0v1 qqn[]) from 0x0038: CONSTRUCTOR (r0v1 qqn[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qqn {
    ANGLE(R.string.observation_onboarding_angle, R.string.observation_onboarding_details_angle),
    FOCUS(R.string.observation_onboarding_focus, R.string.observation_onboarding_details_focus),
    SHOW_ALL(R.string.observation_onboarding_show_all, R.string.observation_onboarding_details_show_all);

    public static final /* synthetic */ yra e;
    public final int b;
    public final int c;

    static {
        e = new yra(qqnVarArr);
    }

    public qqn(int i, int i2) {
        super(str, i);
        this.b = i;
        this.c = i2;
    }

    public static wra getEntries() {
        return e;
    }

    public static qqn valueOf(String str) {
        return (qqn) Enum.valueOf(qqn.class, str);
    }

    public static qqn[] values() {
        return (qqn[]) d.clone();
    }

    public final h62 getArrowPosition() {
        return f62.a;
    }

    public final int getDetails() {
        return this.c;
    }

    public final int getTitle() {
        return this.b;
    }
}
