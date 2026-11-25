package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 rtj[], still in use, count: 1, list:
  (r0v1 rtj[]) from 0x002c: CONSTRUCTOR (r0v1 rtj[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class rtj {
    StaticContent("content"),
    Recording("recording"),
    Trails("trails");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(rtjVarArr);
    }

    public rtj(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static rtj valueOf(String str) {
        return (rtj) Enum.valueOf(rtj.class, str);
    }

    public static rtj[] values() {
        return (rtj[]) c.clone();
    }

    public final String anchorLayerId() {
        int i = qtj.a[ordinal()];
        if (i == 1) {
            return "content_map_divider";
        }
        if (i == 2) {
            return "recorder_map_divider";
        }
        if (i == 3) {
            return "overlay_map_divider";
        }
        k530.a();
        return null;
    }

    public final String dataSourceId(h98 h98Var) {
        h98Var.getClass();
        return d6e.B(this.b, ".", h98Var.getDatasourceSuffix());
    }

    public final String getMapTypePrefix() {
        return this.b;
    }

    public final String layerId(cuh cuhVar) {
        cuhVar.getClass();
        return d6e.B(this.b, ".", cuhVar.getLayerSuffix());
    }
}
