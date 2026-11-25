package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 siy[], still in use, count: 1, list:
  (r0v1 siy[]) from 0x0026: CONSTRUCTOR (r0v1 siy[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class siy implements yiy {
    Size100(R.dimen.font_size_100, e39.LetterSpacing100),
    Size200(R.dimen.font_size_200, e39.LetterSpacing200);

    public static final /* synthetic */ yra h;
    public final int b;
    public final g39 c;
    public final e39 d;
    public final f39 e;
    public final xiy f;

    static {
        h = new yra(siyVarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public siy(int i, e39 e39Var) {
        super(str, i);
        g39 g39Var = g39.Bold;
        f39 f39Var = f39.LineHeightDefault;
        xiy xiyVar = xiy.None;
        this.b = i;
        this.c = g39Var;
        this.d = e39Var;
        this.e = f39Var;
        this.f = xiyVar;
    }

    public static wra getEntries() {
        return h;
    }

    public static siy valueOf(String str) {
        return (siy) Enum.valueOf(siy.class, str);
    }

    public static siy[] values() {
        return (siy[]) g.clone();
    }

    @Override // defpackage.yiy
    public g39 getFontStyle() {
        return this.c;
    }

    @Override // defpackage.yiy
    public e39 getLetterSpacing() {
        return this.d;
    }

    @Override // defpackage.yiy
    public f39 getLineSpacingMultiplier() {
        return this.e;
    }

    @Override // defpackage.yiy
    public xiy getSemantics() {
        return this.f;
    }

    @Override // defpackage.yiy
    public int getSize() {
        return this.b;
    }
}
