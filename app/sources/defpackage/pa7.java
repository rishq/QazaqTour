package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pa7 {
    public final String a;
    public final String b;
    public final boolean c;

    public pa7(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa7)) {
            return false;
        }
        pa7 pa7Var = (pa7) obj;
        return this.a.equals(pa7Var.a) && this.b.equals(pa7Var.b) && this.c == pa7Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.m(")", rr4.w("RenameRouteContent(routeName=", this.a, ", routeDescription=", this.b, ", isDefaultName="), this.c);
    }
}
