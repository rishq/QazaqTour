package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zg6 {
    public final long a;
    public final long b;

    public zg6(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final zg6 a(Function1 function1) {
        long j = this.b;
        long j2 = this.a;
        return new zg6(j2, z1o.h(((z1o) function1.invoke(new z1o(z1o.i(j2, j)))).a, j2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zg6)) {
            return false;
        }
        zg6 zg6Var = (zg6) obj;
        return z1o.d(this.a, zg6Var.a) && z1o.d(this.b, zg6Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("ContentOffset(baseOffset=", z1o.k(this.a), ", userOffset=", d6e.B("UserOffset(value=", z1o.k(this.b), ")"), ")");
    }
}
