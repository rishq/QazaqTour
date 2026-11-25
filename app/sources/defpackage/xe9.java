package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xe9[], still in use, count: 1, list:
  (r0v1 xe9[]) from 0x004e: CONSTRUCTOR (r0v1 xe9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:79) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class xe9 {
    EASY(R.string.trail_difficulty_easy, dx8.j, "EASY"),
    MODERATE(R.string.trail_difficulty_medium, dx8.l, "MODERATE"),
    HARD(R.string.trail_difficulty_hard, dx8.k, "HARD"),
    STRENUOUS(R.string.trail_difficulty_strenuous, dx8.m, "STRENUOUS");

    public static final te9 Companion;
    public static final /* synthetic */ yra f;
    public final byte b;
    public final int c;
    public final x8g d;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        f = new yra(xe9VarArr);
        Companion = new te9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xe9(int i, x8g x8gVar, String str) {
        super(str, i);
        this.b = i;
        this.c = i;
        this.d = x8gVar;
    }

    public static wra getEntries() {
        return f;
    }

    public static xe9 valueOf(String str) {
        return (xe9) Enum.valueOf(xe9.class, str);
    }

    public static xe9[] values() {
        return (xe9[]) e.clone();
    }

    public final x8g getIconSource() {
        return this.d;
    }

    public final int getServerValue() {
        return this.b;
    }

    public final int getTextRes() {
        return this.c;
    }

    public final gr0 toAnalyticsReviewChipValues() {
        int i = ue9.a[ordinal()];
        if (i == 1) {
            return gr0.Easy;
        }
        if (i == 2) {
            return gr0.Moderate;
        }
        if (i == 3) {
            return gr0.Hard;
        }
        if (i == 4) {
            return gr0.Strenuous;
        }
        k530.a();
        return null;
    }

    public final gng toInputGroup() {
        return new fng(new bpy(this.c));
    }

    public final cpy toTextUnresolved() {
        return new bpy(this.c);
    }
}
