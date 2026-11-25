package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dkg implements te1 {
    public final yu9 a;
    public final y2t b;
    public final long c;

    public dkg(yu9 yu9Var, y2t y2tVar, long j) {
        this.a = yu9Var;
        this.b = y2tVar;
        this.c = j;
        if (yu9Var instanceof j210) {
            j210 j210Var = (j210) yu9Var;
            if (j210Var.a != 0 || j210Var.b != 0) {
                return;
            }
        } else if (yu9Var instanceof opw) {
            if (((opw) yu9Var).f() != 0) {
                return;
            }
        } else if (!(yu9Var instanceof oih) || ((oih) yu9Var).a.a != 0) {
            return;
        }
        k530.l("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    @Override // defpackage.te1
    public final wd20 a(o210 o210Var) {
        return new be20(this.a.a(o210Var), this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dkg)) {
            return false;
        }
        dkg dkgVar = (dkg) obj;
        return dkgVar.a.equals(this.a) && dkgVar.b == this.b && dkgVar.c == this.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
