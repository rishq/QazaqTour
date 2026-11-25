package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p39 {
    public final ftr a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public p39(ftr ftrVar, int i, int i2) {
        eo1.n(ftrVar, "Null dependency anInterface.");
        this.a = ftrVar;
        this.b = i;
        this.c = i2;
    }

    public static p39 a(Class cls) {
        return new p39(0, 1, cls);
    }

    public static p39 b(ftr ftrVar) {
        return new p39(ftrVar, 1, 0);
    }

    public static p39 c(Class cls) {
        return new p39(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p39)) {
            return false;
        }
        p39 p39Var = (p39) obj;
        return this.a.equals(p39Var.a) && this.b == p39Var.b && this.c == p39Var.c;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        if (b == 1) {
            str = "required";
        } else {
            str = b == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        byte b2 = this.c;
        if (b2 == 0) {
            str2 = "direct";
        } else if (b2 == 1) {
            str2 = "provider";
        } else {
            if (b2 != 2) {
                k530.h(fbu.f(b2, "Unsupported injection: "));
                return null;
            }
            str2 = "deferred";
        }
        return u.p(sb, str2, "}");
    }

    public p39(int i, int i2, Class cls) {
        this(ftr.a(cls), i, i2);
    }
}
