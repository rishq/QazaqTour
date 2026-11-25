package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 k2j[], still in use, count: 1, list:
  (r0v1 k2j[]) from 0x0037: CONSTRUCTOR (r0v1 k2j[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:56) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class k2j {
    WHITE(R.raw.loading_dots_white, c19.d),
    NEUTRAL_800(R.raw.loading_dots_neutral_800, e19.d),
    NEUTRAL_400(R.raw.loading_dots_neutral_400, py8.d);

    public static final /* synthetic */ yra e;
    public final int b;
    public final ufx c;

    static {
        mx8 mx8Var = zfx.a;
        e = new yra(k2jVarArr);
    }

    public k2j(int i, ufx ufxVar) {
        super(str, i);
        this.b = i;
        this.c = ufxVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static k2j valueOf(String str) {
        return (k2j) Enum.valueOf(k2j.class, str);
    }

    public static k2j[] values() {
        return (k2j[]) d.clone();
    }

    public final ufx getBackgroundColor() {
        return this.c;
    }

    public final int getDotRes() {
        return this.b;
    }
}
