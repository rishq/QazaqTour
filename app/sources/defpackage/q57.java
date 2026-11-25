package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q57 {
    public final x8g a;
    public final cpy b;
    public final cpy c;

    public q57(x8g x8gVar, cpy cpyVar, cpy cpyVar2) {
        this.a = x8gVar;
        this.b = cpyVar;
        this.c = cpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q57)) {
            return false;
        }
        q57 q57Var = (q57) obj;
        return this.a.equals(q57Var.a) && this.b.equals(q57Var.b) && this.c.equals(q57Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "CustomRouteCardUnavailableData(iconSource=" + this.a + ", title=" + this.b + ", description=" + this.c + ")";
    }
}
