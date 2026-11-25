package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cax[], still in use, count: 1, list:
  (r0v1 cax[]) from 0x0075: CONSTRUCTOR (r0v1 cax[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:118) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cax {
    LAST_EVENT_ID("last_event_id"),
    PREVIOUS_SESSION_ID("previous_session_id"),
    LAST_EVENT_TIME("last_event_time"),
    OPT_OUT("opt_out"),
    Events("events"),
    APP_VERSION("app_version"),
    APP_BUILD("app_build"),
    REMOTE_CONFIG("remote_config"),
    REMOTE_CONFIG_TIMESTAMP("remote_config_timestamp");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(caxVarArr);
    }

    public cax(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static cax valueOf(String str) {
        return (cax) Enum.valueOf(cax.class, str);
    }

    public static cax[] values() {
        return (cax[]) c.clone();
    }

    public final String getRawVal() {
        return this.b;
    }
}
