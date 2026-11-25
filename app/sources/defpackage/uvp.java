package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uvp[], still in use, count: 1, list:
  (r0v1 uvp[]) from 0x005c: CONSTRUCTOR (r0v1 uvp[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class uvp {
    ACCESS_FINE_LOCATION("android.permission.ACCESS_FINE_LOCATION"),
    ACCESS_MEDIA_LOCATION("android.permission.ACCESS_MEDIA_LOCATION"),
    ACTIVITY_RECOGNITION("android.permission.ACTIVITY_RECOGNITION"),
    CAMERA("android.permission.CAMERA"),
    POST_NOTIFICATIONS("android.permission.POST_NOTIFICATIONS"),
    READ_EXTERNAL_STORAGE("android.permission.READ_EXTERNAL_STORAGE"),
    READ_MEDIA_IMAGES("android.permission.READ_MEDIA_IMAGES");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(uvpVarArr);
    }

    public uvp(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static uvp valueOf(String str) {
        return (uvp) Enum.valueOf(uvp.class, str);
    }

    public static uvp[] values() {
        return (uvp[]) c.clone();
    }

    public final String getPermissionString() {
        return this.b;
    }
}
