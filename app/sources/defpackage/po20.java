package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class po20 extends knf {
    public int w0 = 0;
    public int x0 = 0;
    public int y0 = 0;
    public int z0 = 0;
    public boolean A0 = false;
    public int B0 = 0;
    public int C0 = 0;
    public final d83 D0 = new d83();
    public e83 E0 = null;

    public void Y(int i, int i2, int i3, int i4) {
        int iS = this.y0 + this.z0;
        int iM = this.w0 + this.x0;
        if (this.v0 > 0) {
            iS += this.u0[0].s();
            iM += this.u0[0].m();
        }
        int iMax = Math.max(this.d0, iS);
        int iMax2 = Math.max(this.e0, iM);
        if (i != 1073741824) {
            if (i == Integer.MIN_VALUE) {
                i2 = Math.min(iMax, i2);
            } else {
                i2 = i == 0 ? iMax : 0;
            }
        }
        if (i3 != 1073741824) {
            if (i3 == Integer.MIN_VALUE) {
                i4 = Math.min(iMax2, i4);
            } else {
                i4 = i3 == 0 ? iMax2 : 0;
            }
        }
        this.B0 = i2;
        this.C0 = i4;
        T(i2);
        O(i4);
        this.A0 = this.v0 > 0;
    }

    public final void Z(w86 w86Var, v86 v86Var, int i, v86 v86Var2, int i2) {
        e83 e83Var;
        w86 w86Var2;
        while (true) {
            e83Var = this.E0;
            if (e83Var != null || (w86Var2 = this.V) == null) {
                break;
            } else {
                this.E0 = ((x86) w86Var2).y0;
            }
        }
        d83 d83Var = this.D0;
        d83Var.a = v86Var;
        d83Var.b = v86Var2;
        d83Var.c = i;
        d83Var.d = i2;
        e83Var.b(w86Var, d83Var);
        w86Var.T(d83Var.e);
        w86Var.O(d83Var.f);
        w86Var.F = d83Var.h;
        w86Var.K(d83Var.g);
    }
}
