package defpackage;

import java.util.LinkedHashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 otp[], still in use, count: 1, list:
  (r0v1 otp[]) from 0x00b0: CONSTRUCTOR (r0v1 otp[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:177) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class otp {
    SESSION("ux.session", "session"),
    LOG("sys.log", "log"),
    JVM_CRASH("sys.android.crash", "crash"),
    NATIVE_CRASH("sys.android.native_crash", "native"),
    REACT_NATIVE_CRASH("sys.android.react_native_crash", "react"),
    FLUTTER_EXCEPTION("sys.flutter_exception", "flutter"),
    AEI("sys.exit", "aei"),
    EXCEPTION("sys.exception", "exception"),
    NETWORK_CAPTURE("sys.network_capture", "network"),
    INTERNAL_ERROR("sys.internal", "internal"),
    ATTACHMENT("attachment", "attachment"),
    UNKNOWN("unknown", "unknown");

    public static final ntp Companion = new ntp();
    public static final LinkedHashMap d;
    public static final /* synthetic */ yra f;
    public final String b;
    public final String c;

    static {
        f = new yra(new otp[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
        wra entries = getEntries();
        int iA = rjk.a(jz4.q(10, entries));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : entries) {
            linkedHashMap.put(((otp) obj).c, obj);
        }
        d = linkedHashMap;
    }

    public otp(String str, String str2) {
        super(str, i);
        this.b = str;
        this.c = str2;
    }

    public static wra getEntries() {
        return f;
    }

    public static otp valueOf(String str) {
        return (otp) Enum.valueOf(otp.class, str);
    }

    public static otp[] values() {
        return (otp[]) e.clone();
    }

    public final String getFilenameComponent() {
        return this.c;
    }

    public final String getValue() {
        return this.b;
    }
}
