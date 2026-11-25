package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 apw[], still in use, count: 1, list:
  (r0v1 apw[]) from 0x0089: CONSTRUCTOR (r0v1 apw[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:138) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class apw {
    Promotional(2, new m05(R.attr.denaliColorWhite), new m05(R.attr.denaliColorBackgroundInfoBase)),
    Info(1, new m05(R.attr.denaliColorTextPrimaryInverse), new m05(R.attr.denaliColorBackgroundInverse)),
    Success(0, new m05(R.attr.denaliColorWhite), new m05(R.attr.denaliColorBackgroundSuccessBase)),
    Warning(3, new m05(R.attr.denaliColorNeutral800), new m05(R.attr.denaliColorBackgroundCautionBase)),
    Error(4, new m05(R.attr.denaliColorWhite), new m05(R.attr.denaliColorBackgroundErrorBase));

    public static final /* synthetic */ yra f;
    public final byte b;
    public final m05 c;
    public final m05 d;

    static {
        f = new yra(apwVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public apw(int i, m05 m05Var, m05 m05Var2) {
        super(str, i);
        this.b = i;
        this.c = m05Var;
        this.d = m05Var2;
    }

    public static wra getEntries() {
        return f;
    }

    public static apw valueOf(String str) {
        return (apw) Enum.valueOf(apw.class, str);
    }

    public static apw[] values() {
        return (apw[]) e.clone();
    }

    public final p05 getBannerColor() {
        return this.d;
    }

    public final int getLevel() {
        return this.b;
    }

    public final p05 getTextColor() {
        return this.c;
    }
}
