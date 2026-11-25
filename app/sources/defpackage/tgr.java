package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tgr {
    public final be8 a;
    public final int b;
    public final int c;
    public final vgr d;
    public final zfr e;

    public tgr(be8 be8Var, int i, int i2, vgr vgrVar) {
        zfr yfrVar;
        be8Var.getClass();
        vgrVar.getClass();
        this.a = be8Var;
        this.b = i;
        this.c = i2;
        this.d = vgrVar;
        int i3 = sgr.a[be8Var.ordinal()];
        if (i3 == 1) {
            yfrVar = wfr.a;
        } else if (i3 == 2) {
            yfrVar = new yfr(i);
        } else {
            if (i3 != 3) {
                k530.a();
                throw null;
            }
            yfrVar = new xfr(i, i2);
        }
        this.e = yfrVar;
    }

    public static tgr a(tgr tgrVar, be8 be8Var, int i, int i2, vgr vgrVar, int i3) {
        if ((i3 & 1) != 0) {
            be8Var = tgrVar.a;
        }
        if ((i3 & 2) != 0) {
            i = tgrVar.b;
        }
        if ((i3 & 4) != 0) {
            i2 = tgrVar.c;
        }
        if ((i3 & 8) != 0) {
            vgrVar = tgrVar.d;
        }
        tgrVar.getClass();
        be8Var.getClass();
        vgrVar.getClass();
        return new tgr(be8Var, i, i2, vgrVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tgr)) {
            return false;
        }
        tgr tgrVar = (tgr) obj;
        return this.a == tgrVar.a && this.b == tgrVar.b && this.c == tgrVar.c && this.d == tgrVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "ProgressSelection(dateSelectionOption=" + this.a + ", year=" + this.b + ", month=" + this.c + ", stat=" + this.d + ")";
    }
}
