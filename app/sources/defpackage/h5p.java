package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h5p {
    public static final /* synthetic */ int b = 0;
    public final long a;

    static {
        wu9.c.getClass();
        int i = xty.b;
    }

    public final /* synthetic */ long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h5p)) {
            return false;
        }
        long j = ((h5p) obj).a;
        int i = xty.b;
        return wu9.d(this.a, j);
    }

    public final int hashCode() {
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("UpdatedAtTime(value=", xty.b(this.a), ")");
    }
}
