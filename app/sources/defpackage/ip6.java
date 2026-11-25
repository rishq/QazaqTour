package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ip6[], still in use, count: 1, list:
  (r0v1 ip6[]) from 0x0044: CONSTRUCTOR (r0v1 ip6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ip6 {
    ARMEABI_V7A("armeabi-v7a", true),
    ARM64_V8A("arm64-v8a", false),
    X86("x86", true),
    X86_64("x86_64", false),
    UNKNOWN("unknown", false);

    public static final hp6 Companion = new hp6();
    public static final /* synthetic */ yra e;
    public final String b;
    public final boolean c;

    static {
        e = new yra(new ip6[]{r0, r1, r3, r4, r5});
    }

    public ip6(String str, boolean z) {
        super(str, i);
        this.b = str;
        this.c = z;
    }

    public static wra getEntries() {
        return e;
    }

    public static ip6 valueOf(String str) {
        return (ip6) Enum.valueOf(ip6.class, str);
    }

    public static ip6[] values() {
        return (ip6[]) d.clone();
    }

    public final String getArchName() {
        return this.b;
    }

    public final boolean is32BitDevice() {
        return this.c;
    }
}
