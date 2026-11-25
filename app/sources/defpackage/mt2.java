package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mt2 {
    public static final mt2 g = new mt2("00000000000000000000000000000000", "0000000000000000", fgg.d, s42.c, false, false);
    public final String a;
    public final String b;
    public final fgg c;
    public final tq2 d;
    public final boolean e;
    public final boolean f;

    public mt2(String str, String str2, fgg fggVar, tq2 tq2Var, boolean z, boolean z2) {
        if (str == null) {
            k530.j("Null traceId");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            k530.j("Null spanId");
            throw null;
        }
        this.b = str2;
        if (fggVar == null) {
            k530.j("Null traceFlags");
            throw null;
        }
        this.c = fggVar;
        if (tq2Var == null) {
            k530.j("Null traceState");
            throw null;
        }
        this.d = tq2Var;
        this.e = z;
        this.f = z2;
    }

    public static mt2 a(String str, String str2, fgg fggVar, tq2 tq2Var, boolean z, boolean z2) {
        if (!z2) {
            if (str2 != null && str2.length() == 16 && !"0000000000000000".contentEquals(str2)) {
                char[] cArr = tbo.a;
                int length = str2.length();
                for (int i = 0; i < length; i++) {
                    if (tbo.c[str2.charAt(i)]) {
                    }
                }
                if (str != null && str.length() == 32 && !"00000000000000000000000000000000".contentEquals(str)) {
                    int length2 = str.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (tbo.c[str.charAt(i2)]) {
                        }
                    }
                }
            }
            return new mt2("00000000000000000000000000000000", "0000000000000000", fggVar, tq2Var, z, false);
        }
        return new mt2(str, str2, fggVar, tq2Var, z, true);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mt2)) {
            return false;
        }
        mt2 mt2Var = (mt2) obj;
        return this.a.equals(mt2Var.a) && this.b.equals(mt2Var.b) && this.c.equals(mt2Var.c) && this.d.equals(mt2Var.d) && this.e == mt2Var.e && this.f == mt2Var.f;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ (this.e ? 1231 : 1237)) * 1000003) ^ (this.f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableSpanContext{traceId=");
        sb.append(this.a);
        sb.append(", spanId=");
        sb.append(this.b);
        sb.append(", traceFlags=");
        sb.append(this.c);
        sb.append(", traceState=");
        sb.append(this.d);
        sb.append(", remote=");
        sb.append(this.e);
        sb.append(", valid=");
        return u.m("}", sb, this.f);
    }
}
