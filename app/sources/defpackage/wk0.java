package defpackage;

import com.mapbox.maps.interactions.standard.generated.StandardPoi;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wk0[], still in use, count: 1, list:
  (r0v1 wk0[]) from 0x0050: CONSTRUCTOR (r0v1 wk0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:81) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wk0 {
    Unknown("unknown"),
    City("city"),
    MapArea("map area"),
    Park("park"),
    Poi(StandardPoi.FEATURESET_ID),
    State("state");

    public static final vk0 Companion = new vk0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new wk0[]{r0, r1, r2, r3, r4, r5});
    }

    public wk0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static final wk0 lookup(String str) {
        Companion.getClass();
        return vk0.a(str);
    }

    public static wk0 valueOf(String str) {
        return (wk0) Enum.valueOf(wk0.class, str);
    }

    public static wk0[] values() {
        return (wk0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
