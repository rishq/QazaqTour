package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l77 implements o77 {
    public final bpy a;
    public final bpy b;
    public final bpy c;
    public final pne d;

    public l77(bpy bpyVar, bpy bpyVar2, bpy bpyVar3, pne pneVar) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
        this.d = pneVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l77)) {
            return false;
        }
        l77 l77Var = (l77) obj;
        return this.a.equals(l77Var.a) && this.b.equals(l77Var.b) && this.c.equals(l77Var.c) && this.d.equals(l77Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(this.c.a, d6e.a(this.b.a, d6e.a(this.a.a, hx8.g.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Error(iconSource=" + hx8.g + ", title=" + this.a + ", description=" + this.b + ", actionCtaText=" + this.c + ", errorType=" + this.d + ")";
    }
}
