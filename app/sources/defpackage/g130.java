package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 g130[], still in use, count: 1, list:
  (r0v1 g130[]) from 0x0040: CONSTRUCTOR (r0v1 g130[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:65) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class g130 {
    DownloadInApp("download_in_app", aw0.DownloadInApp),
    OpenInApp("open_in_app", aw0.OpenInApp),
    LiveShare("live_share", aw0.LiveShareInApp),
    Navigate("navigator", aw0.Navigate);

    public static final f130 Companion = new f130();
    public static final /* synthetic */ yra e;
    public final String b;
    public final aw0 c;

    static {
        e = new yra(new g130[]{r0, r1, r2, r3});
    }

    public g130(String str, aw0 aw0Var) {
        super(str, i);
        this.b = str;
        this.c = aw0Var;
    }

    public static wra getEntries() {
        return e;
    }

    public static g130 valueOf(String str) {
        return (g130) Enum.valueOf(g130.class, str);
    }

    public static g130[] values() {
        return (g130[]) d.clone();
    }

    public final aw0 getAnalyticsValue() {
        return this.c;
    }

    public final String getRawValue() {
        return this.b;
    }
}
