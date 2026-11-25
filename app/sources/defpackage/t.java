package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 t[], still in use, count: 1, list:
  (r0v1 t[]) from 0x0028: CONSTRUCTOR (r0v1 t[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:41) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class t implements lge {
    Poor(2),
    VeryPoor(3),
    ExtremelyPoor(4);

    public static final s Companion = new s();
    public static final /* synthetic */ yra d;
    public final byte b;

    static {
        d = new yra(new t[]{r0, r1, r2});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(int i) {
        super(str, i);
        mx8 mx8Var = zfx.a;
        gy8 gy8Var = gy8.d;
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) c.clone();
    }

    @Override // defpackage.lge
    public int getLevelCount() {
        return 5;
    }

    @Override // defpackage.lge
    public int getStep() {
        int levelCount = getLevelCount();
        if (levelCount > 1) {
            return levelCount - 1;
        }
        return 1;
    }

    @Override // defpackage.lge
    public int getValue() {
        return this.b;
    }

    @Override // defpackage.lge
    public gy8 getColor() {
        return gy8.d;
    }
}
