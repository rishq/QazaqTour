package defpackage;

import android.util.Size;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 etx[], still in use, count: 1, list:
  (r0v5 etx[]) from 0x00f6: CONSTRUCTOR (r0v5 etx[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:247) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class etx {
    VGA(0, new Size(640, 480)),
    X_VGA(1, new Size(1024, 768)),
    S720P_16_9(2, new Size(1280, 720)),
    PREVIEW(3, null),
    S1080P_4_3(4, new Size(1440, 1080)),
    S1080P_16_9(5, new Size(1920, 1080)),
    S1440P_4_3(6, new Size(1920, 1440)),
    S1440P_16_9(7, new Size(2560, 1440)),
    UHD(8, new Size(3840, 2160)),
    RECORD(9, null),
    MAXIMUM(10, null),
    MAXIMUM_4_3(11, null),
    MAXIMUM_16_9(12, null),
    ULTRA_MAXIMUM(13, null),
    NOT_SUPPORT(14, null);

    public static final /* synthetic */ yra e;
    public final byte b;
    public final Size c;

    static {
        e = new yra(etxVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public etx(int i, Size size) {
        super(str, i);
        this.b = i;
        this.c = size;
    }

    public static wra getEntries() {
        return e;
    }

    public static etx valueOf(String str) {
        return (etx) Enum.valueOf(etx.class, str);
    }

    public static etx[] values() {
        return (etx[]) d.clone();
    }

    public final int getId() {
        return this.b;
    }

    public final Size getRelatedFixedSize() {
        return this.c;
    }
}
