package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 f8v[], still in use, count: 1, list:
  (r0v1 f8v[]) from 0x0030: CONSTRUCTOR (r0v1 f8v[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class f8v {
    Hidden(0),
    Collapsed(1),
    MidExpanded(2),
    Expanded(3);

    public static final /* synthetic */ yra d;
    public final byte b;

    static {
        d = new yra(f8vVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f8v(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static f8v valueOf(String str) {
        return (f8v) Enum.valueOf(f8v.class, str);
    }

    public static f8v[] values() {
        return (f8v[]) c.clone();
    }

    public final int getOrder$infra_ui_denali() {
        return this.b;
    }

    public final f7w getSheetState() {
        int i = e8v.a[ordinal()];
        if (i == 1) {
            return f7w.Hidden;
        }
        if (i == 2) {
            return f7w.Collapsed;
        }
        if (i == 3) {
            return f7w.MidExpanded;
        }
        if (i == 4) {
            return f7w.Expanded;
        }
        k530.a();
        return null;
    }
}
