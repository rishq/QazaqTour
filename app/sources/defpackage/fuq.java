package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 fuq[], still in use, count: 1, list:
  (r0v1 fuq[]) from 0x004a: CONSTRUCTOR (r0v1 fuq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:75) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class fuq {
    Default(R.drawable.map_directional_chevron, "Default"),
    Forward(R.drawable.map_directional_arrow, "Forward"),
    Backward(R.drawable.map_directional_arrow, "Backward"),
    Both(R.drawable.map_directional_arrow_out_and_back, "Both");

    public static final /* synthetic */ yra e;
    public final int b;
    public final double c;

    static {
        e = new yra(fuqVarArr);
    }

    public fuq(int i, String str) {
        super(str, i);
        this.b = i;
        this.c = d;
    }

    public static wra getEntries() {
        return e;
    }

    public static fuq valueOf(String str) {
        return (fuq) Enum.valueOf(fuq.class, str);
    }

    public static fuq[] values() {
        return (fuq[]) d.clone();
    }

    public final int getIconImageResId() {
        return this.b;
    }

    public final double getRotation() {
        return this.c;
    }
}
