package defpackage;

import java.util.Locale;
import kotlin.ranges.IntRange;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 g600[], still in use, count: 1, list:
  (r0v1 g600[]) from 0x0038: CONSTRUCTOR (r0v1 g600[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class g600 {
    Easy(j600.a),
    Moderate(j600.b),
    Hard(j600.c),
    Strenuous(j600.d);

    public static final a600 Companion = new a600();
    public static final /* synthetic */ yra d;
    public final IntRange b;

    static {
        d = new yra(new g600[]{r0, r1, r2, r3});
    }

    public g600(IntRange intRange) {
        super(str, i);
        this.b = intRange;
    }

    public static wra getEntries() {
        return d;
    }

    public static g600 valueOf(String str) {
        return (g600) Enum.valueOf(g600.class, str);
    }

    public static g600[] values() {
        return (g600[]) c.clone();
    }

    public final IntRange getRating() {
        return this.b;
    }

    public final String toLabel() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }
}
