package defpackage;

import android.graphics.DashPathEffect;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 px8[], still in use, count: 1, list:
  (r0v1 px8[]) from 0x0064: CONSTRUCTOR (r0v1 px8[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:101) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class px8 {
    Current(uq50.b(1292739813), uq50.c(4280045922L), new tdx(4.0f, 0.0f, 0, 0, null, 30)),
    Legacy(uq50.b(1307256184), uq50.c(4288747089L), new tdx(4.0f, 0.0f, 0, 0, new w71(new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f)), 14));

    public static final /* synthetic */ yra f;
    public final long b;
    public final long c;
    public final tdx d;

    static {
        f = new yra(px8VarArr);
    }

    public px8(long j, long j2, tdx tdxVar) {
        super(str, i);
        this.b = j;
        this.c = j2;
        this.d = tdxVar;
    }

    public static wra getEntries() {
        return f;
    }

    public static px8 valueOf(String str) {
        return (px8) Enum.valueOf(px8.class, str);
    }

    public static px8[] values() {
        return (px8[]) e.clone();
    }

    /* JADX INFO: renamed from: getFillColor-0d7_KjU, reason: not valid java name */
    public final long m621getFillColor0d7_KjU() {
        return this.b;
    }

    /* JADX INFO: renamed from: getStrokeColor-0d7_KjU, reason: not valid java name */
    public final long m622getStrokeColor0d7_KjU() {
        return this.c;
    }

    public final tdx getStrokeStyle() {
        return this.d;
    }
}
