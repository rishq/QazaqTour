package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 fux[], still in use, count: 1, list:
  (r0v1 fux[]) from 0x0035: CONSTRUCTOR (r0v1 fux[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:54) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class fux implements rau {
    Paved(R.string.custom_routes_routing_options_surface_type_paved, jbu.Paved),
    Gravel(R.string.custom_routes_routing_options_surface_type_gravel, jbu.Gravel),
    Natural(R.string.custom_routes_routing_options_surface_type_natural, jbu.Natural);

    public static final /* synthetic */ yra e;
    public final int b;
    public final jbu c;

    static {
        e = new yra(fuxVarArr);
    }

    public fux(int i, jbu jbuVar) {
        super(str, i);
        this.b = i;
        this.c = jbuVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static fux valueOf(String str) {
        return (fux) Enum.valueOf(fux.class, str);
    }

    public static fux[] values() {
        return (fux[]) d.clone();
    }

    @Override // defpackage.rau
    public int getLabel() {
        return this.b;
    }

    public final jbu getPreference() {
        return this.c;
    }
}
