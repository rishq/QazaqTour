package defpackage;

import com.mapbox.common.MapboxServices;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ak0[], still in use, count: 1, list:
  (r0v1 ak0[]) from 0x0044: CONSTRUCTOR (r0v1 ak0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ak0 {
    Unknown("unknown"),
    Completed("completed"),
    Custom("custom"),
    Favorites("favorites"),
    Maps(MapboxServices.MAPS);

    public static final zj0 Companion = new zj0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ak0[]{r0, r1, r2, r3, r4});
    }

    public ak0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ak0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ak0 ak0Var : values()) {
                if (Intrinsics.f(ak0Var.getAnalyticsValue(), str)) {
                    if (ak0Var == null) {
                        return Unknown;
                    }
                    return ak0Var;
                }
            }
            ak0Var = null;
            if (ak0Var == null) {
                return Unknown;
            }
            return ak0Var;
        }
    }

    public static ak0 valueOf(String str) {
        return (ak0) Enum.valueOf(ak0.class, str);
    }

    public static ak0[] values() {
        return (ak0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
