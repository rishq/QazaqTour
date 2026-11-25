package defpackage;

import java.util.LinkedHashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 khi[], still in use, count: 1, list:
  (r0v1 khi[]) from 0x0020: CONSTRUCTOR (r0v1 khi[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class khi {
    LowCellConnectivity("spotty-service"),
    ParkPassRequired("park-pass");

    public static final jhi Companion = new jhi();
    public static final LinkedHashMap c;
    public static final /* synthetic */ yra e;
    public final String b;

    static {
        e = new yra(new khi[]{r0, r1});
        wra entries = getEntries();
        int iA = rjk.a(jz4.q(10, entries));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : entries) {
            linkedHashMap.put(((khi) obj).b, obj);
        }
        c = linkedHashMap;
    }

    public khi(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return e;
    }

    public static khi valueOf(String str) {
        return (khi) Enum.valueOf(khi.class, str);
    }

    public static khi[] values() {
        return (khi[]) d.clone();
    }

    public final String getApiValue() {
        return this.b;
    }
}
