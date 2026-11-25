package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ibo[], still in use, count: 1, list:
  (r0v1 ibo[]) from 0x006e: CONSTRUCTOR (r0v1 ibo[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:111) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes5.dex */
public final class ibo {
    CRASH("io.embrace.crashnumber", null),
    NATIVE_CRASH("io.embrace.nativecrashnumber", null),
    AEI_CRASH("io.embrace.aeicrashnumber", null),
    SESSION("io.embrace.sessionnumber", null),
    BACKGROUND_ACTIVITY("io.embrace.bgactivitynumber", null),
    USER_SESSION("io.embrace.usersessionnumber", null),
    SESSION_PART("io.embrace.sessionpartnumber", null),
    APP_VERSION_STARTUP("io.embrace.appversionstartupcounter", "io.embrace.appversionstartupcounterscope");

    public static final /* synthetic */ yra e;
    public final String b;
    public final String c;

    static {
        e = new yra(iboVarArr);
    }

    public ibo(String str, String str2) {
        super(str, i);
        this.b = str;
        this.c = str2;
    }

    public static wra getEntries() {
        return e;
    }

    public static ibo valueOf(String str) {
        return (ibo) Enum.valueOf(ibo.class, str);
    }

    public static ibo[] values() {
        return (ibo[]) d.clone();
    }

    public final String getKey() {
        return this.b;
    }

    public final String getScopeKey() {
        return this.c;
    }
}
