package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tc8 implements uc8 {
    public final String a;
    public final dd8 b;
    public final long c;

    public tc8(String str, dd8 dd8Var, long j) {
        dd8Var.getClass();
        this.a = str;
        this.b = dd8Var;
        this.c = j;
    }

    @Override // defpackage.uc8
    public final void a(ed8 ed8Var) {
        ed8Var.r("location.permission", this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc8)) {
            return false;
        }
        tc8 tc8Var = (tc8) obj;
        return this.a.equals(tc8Var.a) && this.b == tc8Var.b && this.c == tc8Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + fbu.a(-1678023848, 31, this.a)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetProperty(key=location.permission, value=");
        sb.append(this.a);
        sb.append(", scope=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return d6e.r(sb, ")", this.c);
    }
}
