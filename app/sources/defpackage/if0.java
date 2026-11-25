package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v21 if0[], still in use, count: 1, list:
  (r0v21 if0[]) from 0x0133: CONSTRUCTOR (r0v21 if0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:308) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class if0 {
    Unknown("unknown"),
    Connect("connect"),
    Feed("feed"),
    FirstPartyProfile("first party profile"),
    FirstPartyProfileActivities("first party profile activities"),
    FirstPartyProfileCompleted("first party profile completed"),
    FirstPartyProfileFollows("first party profile follows"),
    FirstPartyProfilePhotos("first party profile photos"),
    FirstPartyProfileReviews("first party profile reviews"),
    FirstPartyProfileStats("first party profile stats"),
    LocationFeed("location feed"),
    MyPosts("my posts"),
    Notifications("notifications"),
    ThirdPartyProfile("third party profile"),
    ThirdPartyProfileActivities("third party profile activities"),
    ThirdPartyProfileCompleted("third party profile completed"),
    ThirdPartyProfileFollows("third party profile follows"),
    ThirdPartyProfilePhotos("third party profile photos"),
    ThirdPartyProfilePosts("third party profile posts"),
    ThirdPartyProfileReviews("third party profile reviews"),
    ThirdPartyProfileStats("third party profile stats");

    public static final hf0 Companion = new hf0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new if0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1});
    }

    public if0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final if0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (if0 if0Var : values()) {
                if (Intrinsics.f(if0Var.getAnalyticsValue(), str)) {
                    if (if0Var == null) {
                        return Unknown;
                    }
                    return if0Var;
                }
            }
            if0Var = null;
            if (if0Var == null) {
                return Unknown;
            }
            return if0Var;
        }
    }

    public static if0 valueOf(String str) {
        return (if0) Enum.valueOf(if0.class, str);
    }

    public static if0[] values() {
        return (if0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
