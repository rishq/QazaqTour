package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 hk9[], still in use, count: 1, list:
  (r0v1 hk9[]) from 0x002a: CONSTRUCTOR (r0v1 hk9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:43) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class hk9 {
    Horizontal(new ij((byte) 24)),
    Vertical(new ij((byte) 25));

    public static final /* synthetic */ yra d;
    public final Function1 b;

    static {
        d = new yra(hk9VarArr);
    }

    public hk9(Function1 function1) {
        super(str, i);
        this.b = function1;
    }

    public static wra getEntries() {
        return d;
    }

    public static hk9 valueOf(String str) {
        return (hk9) Enum.valueOf(hk9.class, str);
    }

    public static hk9[] values() {
        return (hk9[]) c.clone();
    }

    public final Function1<fp9, o7l> getModifier() {
        return this.b;
    }
}
