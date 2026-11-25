package defpackage;

import java.util.UUID;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 z8v[], still in use, count: 1, list:
  (r0v1 z8v[]) from 0x0050: CONSTRUCTOR (r0v1 z8v[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:81) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class z8v {
    MY_LISTS(UUID.randomUUID().getLeastSignificantBits()),
    OFFLINE_MAPS(UUID.randomUUID().getLeastSignificantBits()),
    RECENTLY_VIEWED(UUID.randomUUID().getLeastSignificantBits()),
    NEARBY(UUID.randomUUID().getLeastSignificantBits());

    public static final /* synthetic */ yra d;
    public final long b;

    static {
        d = new yra(z8vVarArr);
    }

    public z8v(long j) {
        super(str, i);
        this.b = j;
    }

    public static wra getEntries() {
        return d;
    }

    public static z8v valueOf(String str) {
        return (z8v) Enum.valueOf(z8v.class, str);
    }

    public static z8v[] values() {
        return (z8v[]) c.clone();
    }

    public final long getUniqueId() {
        return this.b;
    }

    public final cn0 toAnalyticsType() {
        int i = y8v.a[ordinal()];
        if (i == 1) {
            return cn0.Lists;
        }
        if (i == 2) {
            return cn0.OfflineMaps;
        }
        if (i == 3) {
            return cn0.RecentlyViewed;
        }
        if (i == 4) {
            return cn0.NearbyTrails;
        }
        k530.a();
        return null;
    }
}
