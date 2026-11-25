package defpackage;

import java.util.Set;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wa3[], still in use, count: 1, list:
  (r0v1 wa3[]) from 0x0044: CONSTRUCTOR (r0v1 wa3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wa3 {
    Trial("freetrial"),
    IntroPrice("introprice"),
    Discount("discount"),
    Retention("retention"),
    ReiMembershipDeal("rei");

    public static final /* synthetic */ yra e;
    public final String b;
    public static final va3 Companion = new va3();
    public static final Set c = w52.a0(new String[]{"introprice", "discount", "retention", "rei"});

    static {
        e = new yra(new wa3[]{r0, r1, r2, r3, r5});
    }

    public wa3(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return e;
    }

    public static wa3 valueOf(String str) {
        return (wa3) Enum.valueOf(wa3.class, str);
    }

    public static wa3[] values() {
        return (wa3[]) d.clone();
    }

    public final String getValue() {
        return this.b;
    }
}
