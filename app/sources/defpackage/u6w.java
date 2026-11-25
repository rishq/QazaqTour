package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 u6w[], still in use, count: 1, list:
  (r0v1 u6w[]) from 0x0038: CONSTRUCTOR (r0v1 u6w[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class u6w {
    Expand(l8.BottomSheetExpandAction),
    Collapse(l8.BottomSheetCollapseAction),
    HalfExpand(l8.BottomSheetExpandHalfAction),
    Dismiss(l8.BottomSheetDismissAction);

    public static final /* synthetic */ yra d;
    public final l8 b;

    static {
        d = new yra(u6wVarArr);
    }

    public u6w(l8 l8Var) {
        super(str, i);
        this.b = l8Var;
    }

    public static wra getEntries() {
        return d;
    }

    public static u6w valueOf(String str) {
        return (u6w) Enum.valueOf(u6w.class, str);
    }

    public static u6w[] values() {
        return (u6w[]) c.clone();
    }

    public final l8 getAccessibilityString() {
        return this.b;
    }
}
