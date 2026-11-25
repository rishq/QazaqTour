package defpackage;

import java.util.List;
import kotlin.collections.a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e030[], still in use, count: 1, list:
  (r0v1 e030[]) from 0x0052: CONSTRUCTOR (r0v1 e030[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:83) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class e030 {
    Standard(a.c("plans/checkout"), a.c("/welcome")),
    Rei(iz4.j("rei/plans", "rei/checkout"), iz4.j("rei/plus", "rei/peak")),
    UpdatePayment(a.c("my/settings/account/payment"), y9a.b);

    public static final /* synthetic */ yra e;
    public final List b;
    public final List c;

    static {
        e = new yra(e030VarArr);
    }

    public e030(List list, List list2) {
        super(str, i);
        this.b = list;
        this.c = list2;
    }

    public static wra getEntries() {
        return e;
    }

    public static e030 valueOf(String str) {
        return (e030) Enum.valueOf(e030.class, str);
    }

    public static e030[] values() {
        return (e030[]) d.clone();
    }

    public final List<String> getPurchasePaths() {
        return this.b;
    }

    public final List<String> getSuccessPaths() {
        return this.c;
    }
}
