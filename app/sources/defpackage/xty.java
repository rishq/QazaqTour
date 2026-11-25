package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xty {
    public static final /* synthetic */ int b = 0;
    public final long a;

    static {
        wu9.c.getClass();
    }

    public /* synthetic */ xty(long j) {
        this.a = j;
    }

    public static final /* synthetic */ xty a(long j) {
        return new xty(j);
    }

    public static String b(long j) {
        return d6e.B("Time(sinceEpoch=", wu9.r(j), ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xty) {
            return wu9.d(this.a, ((xty) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
