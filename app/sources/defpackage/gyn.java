package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gyn[], still in use, count: 1, list:
  (r0v1 gyn[]) from 0x0087: CONSTRUCTOR (r0v1 gyn[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:136) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gyn {
    RESET_ONBOARDING_BADGE("Clear Plant ID onboarding badge", byn.b),
    RESET_PLANT_ID_FIRST_TIME_CAMERA_SHOWN("Clear Plant ID camera shown", zxn.b),
    SET_PLANT_ID_FREE_SCAN_CONSUMED("Set Plant ID free scan consumed", eyn.b),
    RESET_PLANT_ID_FREE_SCAN_CONSUMED("Clear Plant ID free scan consumed", ayn.b),
    SET_NOTIFICATION_SCHEDULER_DELAY("Update PN scheduler delay to 10 seconds", cyn.b),
    RESET_NOTIFICATION_SCHEDULER_DELAY("Return PN scheduler delay to 6 hours", wxn.b),
    SET_NOTIFICATION_WINDOW_TIME("Update PN window time to 1 minute", dyn.b),
    RESET_NOTIFICATION_WINDOW_TIME("Return PN window time to 24 hours", xxn.b),
    RESET_ON_TRAIL_NOTIFICATION_SHOWN("Clear Plant ID On Trail Notification shown", yxn.b);

    public static final /* synthetic */ yra e;
    public final String b;
    public final fyn c;

    static {
        e = new yra(gynVarArr);
    }

    public gyn(String str, fyn fynVar) {
        super(str, i);
        this.b = str;
        this.c = fynVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static gyn valueOf(String str) {
        return (gyn) Enum.valueOf(gyn.class, str);
    }

    public static gyn[] values() {
        return (gyn[]) d.clone();
    }

    public final fyn getAction() {
        return this.c;
    }

    public final String getText() {
        return this.b;
    }
}
