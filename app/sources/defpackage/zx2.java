package defpackage;

import java.util.LinkedHashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 zx2[], still in use, count: 1, list:
  (r0v1 zx2[]) from 0x0026: CONSTRUCTOR (r0v1 zx2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
@lmv
public final class zx2 {
    DoNotShow(0),
    ShowThisSession(1),
    ShowNextSession(2);

    public static final yx2 Companion = new yx2();
    public static final LinkedHashMap c;
    public static final xvh d;
    public static final /* synthetic */ yra f;
    public final byte b;

    static {
        f = new yra(new zx2[]{r0, r1, r2});
        wra entries = getEntries();
        int iA = rjk.a(jz4.q(10, entries));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : entries) {
            linkedHashMap.put(Integer.valueOf(((zx2) obj).b), obj);
        }
        c = linkedHashMap;
        d = myh.a(f2i.PUBLICATION, new au1((byte) 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zx2(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return f;
    }

    public static zx2 valueOf(String str) {
        return (zx2) Enum.valueOf(zx2.class, str);
    }

    public static zx2[] values() {
        return (zx2[]) e.clone();
    }

    public final int getValue() {
        return this.b;
    }

    public final boolean isNextSession() {
        return this == ShowNextSession;
    }

    public final boolean isThisSession() {
        return this == ShowThisSession;
    }
}
