package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uyh extends n7l implements suh, ea3 {
    public static final ryh s = new ryh();
    public vyh p;
    public il3 q;
    public lbo r;

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(j);
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 15));
    }

    public final boolean c1(pyh pyhVar, int i) {
        if (i == 5 || i == 6) {
            if (this.r == lbo.Horizontal) {
                return false;
            }
        } else if (i == 3 || i == 4) {
            if (this.r == lbo.Vertical) {
                return false;
            }
        } else if (i != 1 && i != 2) {
            k530.f("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        if (d1(i)) {
            if (pyhVar.b >= this.p.a() - 1) {
                return false;
            }
        } else if (pyhVar.a <= 0) {
            return false;
        }
        return true;
    }

    public final boolean d1(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 5) {
            return false;
        }
        if (i == 6) {
            return true;
        }
        if (i == 3) {
            int i2 = syh.a[ln1.y0(this).A.ordinal()];
            if (i2 == 1) {
                return false;
            }
            if (i2 == 2) {
                return true;
            }
            k530.a();
            return false;
        }
        if (i != 4) {
            k530.f("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int i3 = syh.a[ln1.y0(this).A.ordinal()];
        if (i3 == 1) {
            return true;
        }
        if (i3 == 2) {
            return false;
        }
        k530.a();
        return false;
    }
}
