package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z0o {
    public final String a;
    public final tfg b;
    public final String c;
    public final tfg d;
    public final int e;
    public final tfg f;
    public final tfg g;
    public final tfg h;
    public final tfg i;
    public final tfg j;
    public final tfg k;
    public final String l;

    public z0o(String str, tfg tfgVar, String str2, tfg tfgVar2, int i, tfg tfgVar3, tfg tfgVar4, tfg tfgVar5, tfg tfgVar6, tfg tfgVar7, tfg tfgVar8, String str3) {
        this.a = str;
        this.b = tfgVar;
        this.c = str2;
        this.d = tfgVar2;
        this.e = i;
        this.f = tfgVar3;
        this.g = tfgVar4;
        this.h = tfgVar5;
        this.i = tfgVar6;
        this.j = tfgVar7;
        this.k = tfgVar8;
        this.l = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0o)) {
            return false;
        }
        z0o z0oVar = (z0o) obj;
        return this.a.equals(z0oVar.a) && this.b.equals(z0oVar.b) && this.c.equals(z0oVar.c) && this.d.equals(z0oVar.d) && this.e == z0oVar.e && this.f.equals(z0oVar.f) && this.g.equals(z0oVar.g) && this.h.equals(z0oVar.h) && this.i.equals(z0oVar.i) && this.j.equals(z0oVar.j) && this.k.equals(z0oVar.k) && this.l.equals(z0oVar.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(d6e.a(this.e, fbu.b(fbu.a(fbu.b(this.a.hashCode() * 31, 31, this.b.b), 31, this.c), 31, this.d.b), 31), 31, this.f.b), 31, this.g.b), 31, this.h.b), 31, this.i.b), 31, this.j.b), 31, this.k.b);
    }

    public final String toString() {
        return "Snapshot(capturedAt=" + this.a + ", summary=" + this.b + ", disclaimer=" + this.c + ", regions=" + this.d + ", truncatedRegionCount=" + this.e + ", stylePacks=" + this.f + ", storage=" + this.g + ", mapboxOnlyRegionIds=" + this.h + ", dbOnlyRegionKeys=" + this.i + ", failures=" + this.j + ", readErrors=" + this.k + ", plainTextReport=" + this.l + ")";
    }
}
