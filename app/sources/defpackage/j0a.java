package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 j0a[], still in use, count: 1, list:
  (r0v1 j0a[]) from 0x0034: CONSTRUCTOR (r0v1 j0a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:53) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class j0a implements rau {
    NoPreference(R.string.custom_routes_routing_options_elevation_gain_none, null),
    More(R.string.custom_routes_routing_options_elevation_gain_more, hbu.More),
    Less(R.string.custom_routes_routing_options_elevation_gain_less, hbu.Less);

    public static final /* synthetic */ yra e;
    public final int b;
    public final hbu c;

    static {
        e = new yra(j0aVarArr);
    }

    public j0a(int i, hbu hbuVar) {
        super(str, i);
        this.b = i;
        this.c = hbuVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static j0a valueOf(String str) {
        return (j0a) Enum.valueOf(j0a.class, str);
    }

    public static j0a[] values() {
        return (j0a[]) d.clone();
    }

    @Override // defpackage.rau
    public int getLabel() {
        return this.b;
    }

    public final hbu getPreference() {
        return this.c;
    }
}
