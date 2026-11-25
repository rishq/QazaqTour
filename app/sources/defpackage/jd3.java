package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 jd3[], still in use, count: 1, list:
  (r0v1 jd3[]) from 0x0024: CONSTRUCTOR (r0v1 jd3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:37) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class jd3 {
    Portrait(fd3.b, gd3.b),
    Landscape(hd3.b, id3.b);

    public static final /* synthetic */ yra e;
    public final Function1 b;
    public final Function1 c;

    static {
        e = new yra(jd3VarArr);
    }

    public jd3(Function1 function1, Function1 function2) {
        super(str, i);
        this.b = function1;
        this.c = function2;
    }

    public static wra getEntries() {
        return e;
    }

    public static jd3 valueOf(String str) {
        return (jd3) Enum.valueOf(jd3.class, str);
    }

    public static jd3[] values() {
        return (jd3[]) d.clone();
    }

    public final Function1<kd3, Integer> getHeight$infra_ui_bitmap_video() {
        return this.c;
    }

    public final Function1<kd3, Integer> getWidth$infra_ui_bitmap_video() {
        return this.b;
    }
}
