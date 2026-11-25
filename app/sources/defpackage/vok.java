package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 vok[], still in use, count: 1, list:
  (r0v1 vok[]) from 0x0020: CONSTRUCTOR (r0v1 vok[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class vok {
    Imperial(IntegerTokenConverter.CONVERTER_KEY),
    Metric("m");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(vokVarArr);
    }

    public vok(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static vok valueOf(String str) {
        return (vok) Enum.valueOf(vok.class, str);
    }

    public static vok[] values() {
        return (vok[]) c.clone();
    }

    public final String getKeyString() {
        return this.b;
    }

    public final boolean isImperial() {
        return this == Imperial;
    }

    public final boolean isMetric() {
        return this == Metric;
    }
}
