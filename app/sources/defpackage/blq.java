package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 blq[], still in use, count: 1, list:
  (r0v1 blq[]) from 0x003a: CONSTRUCTOR (r0v1 blq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:59) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class blq {
    Init(false, 0.75f, 0, 0L),
    Grow(false, 0.75f, 3200, 0L),
    Shrink(true, 1.0f, 400, 800L);

    public static final /* synthetic */ yra h;
    public final boolean b;
    public final float c;
    public final short d;
    public final short e;
    public final long f;

    static {
        h = new yra(blqVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public blq(boolean z, float f, int i, long j) {
        super(str, i);
        this.b = z;
        this.c = f;
        this.d = i;
        this.e = (int) j;
        this.f = ((long) i) + j;
    }

    public static wra getEntries() {
        return h;
    }

    public static blq valueOf(String str) {
        return (blq) Enum.valueOf(blq.class, str);
    }

    public static blq[] values() {
        return (blq[]) g.clone();
    }

    public final long getAfterAnimationDelayMillis() {
        return this.e;
    }

    public final int getAnimationDurationMillis() {
        return this.d;
    }

    public final float getTextSizeScale() {
        return this.c;
    }

    public final boolean getTextTargetVisibility() {
        return this.b;
    }

    public final long getTotalStateDurationMillis() {
        return this.f;
    }
}
