package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 y44[], still in use, count: 1, list:
  (r0v1 y44[]) from 0x0024: CONSTRUCTOR (r0v1 y44[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:37) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class y44 {
    CLASSIC(x44.c, b54.c),
    TILT_AND_PERSPECTIVE(x44.d, b54.d);

    public static final /* synthetic */ yra e;
    public final y3e b;
    public final Function2 c;

    static {
        e = new yra(y44VarArr);
    }

    public y44(y3e y3eVar, Function2 function2) {
        super(str, i);
        this.b = y3eVar;
        this.c = function2;
    }

    public static wra getEntries() {
        return e;
    }

    public static y44 valueOf(String str) {
        return (y44) Enum.valueOf(y44.class, str);
    }

    public static y44[] values() {
        return (y44[]) d.clone();
    }

    public final y3e getReducer$ui() {
        return this.b;
    }

    public final Function2<jrj, f44, jrj> getSetter$ui() {
        return this.c;
    }
}
