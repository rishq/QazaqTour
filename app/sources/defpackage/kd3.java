package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kd3[], still in use, count: 1, list:
  (r0v1 kd3[]) from 0x004c: CONSTRUCTOR (r0v1 kd3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:77) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kd3 {
    SD_LQ(320, 800000, "SD_LQ"),
    SD_HQ(640, 2000000, "SD_HQ"),
    HD_720(1280, 8000000, "HD_720"),
    HD_1080(1920, 10000000, "HD_1080");

    public static final /* synthetic */ yra f;
    public final short b;
    public final short c;
    public final int d;

    static {
        f = new yra(kd3VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kd3(int i, int i2, String str) {
        super(str, i);
        this.b = i;
        this.c = i;
        this.d = i2;
    }

    public static wra getEntries() {
        return f;
    }

    public static kd3 valueOf(String str) {
        return (kd3) Enum.valueOf(kd3.class, str);
    }

    public static kd3[] values() {
        return (kd3[]) e.clone();
    }

    public final int getBitrate() {
        return this.d;
    }

    public final int getMeasure1() {
        return this.b;
    }

    public final int getMeasure2() {
        return this.c;
    }
}
