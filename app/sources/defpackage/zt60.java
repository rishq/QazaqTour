package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zt60 {
    public static final zt60 c;
    public final long a;
    public final long b;

    static {
        zt60 zt60Var = new zt60(0L, 0L);
        new zt60(Long.MAX_VALUE, Long.MAX_VALUE);
        new zt60(Long.MAX_VALUE, 0L);
        new zt60(0L, Long.MAX_VALUE);
        c = zt60Var;
    }

    public zt60(long j, long j2) {
        i150.d(j >= 0);
        i150.d(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zt60.class == obj.getClass()) {
            zt60 zt60Var = (zt60) obj;
            if (this.a == zt60Var.a && this.b == zt60Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
