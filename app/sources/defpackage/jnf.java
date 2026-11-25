package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jnf extends t230 {
    public jnf(w86 w86Var) {
        super(w86Var);
    }

    @Override // defpackage.q39
    public final void a(q39 q39Var) {
        o13 o13Var = (o13) this.b;
        int i = o13Var.w0;
        u39 u39Var = this.h;
        Iterator it = u39Var.l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((u39) it.next()).g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            u39Var.d(i3 + o13Var.y0);
        } else {
            u39Var.d(i2 + o13Var.y0);
        }
    }

    @Override // defpackage.t230
    public final void d() {
        w86 w86Var = this.b;
        if (w86Var instanceof o13) {
            u39 u39Var = this.h;
            u39Var.b = true;
            ArrayList arrayList = u39Var.l;
            o13 o13Var = (o13) w86Var;
            int i = o13Var.w0;
            boolean z = o13Var.x0;
            int i2 = 0;
            if (i == 0) {
                u39Var.e = t39.LEFT;
                while (i2 < o13Var.v0) {
                    w86 w86Var2 = o13Var.u0[i2];
                    if (z || w86Var2.i0 != 8) {
                        u39 u39Var2 = w86Var2.d.h;
                        u39Var2.k.add(u39Var);
                        arrayList.add(u39Var2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                u39Var.e = t39.RIGHT;
                while (i2 < o13Var.v0) {
                    w86 w86Var3 = o13Var.u0[i2];
                    if (z || w86Var3.i0 != 8) {
                        u39 u39Var3 = w86Var3.d.i;
                        u39Var3.k.add(u39Var);
                        arrayList.add(u39Var3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                u39Var.e = t39.TOP;
                while (i2 < o13Var.v0) {
                    w86 w86Var4 = o13Var.u0[i2];
                    if (z || w86Var4.i0 != 8) {
                        u39 u39Var4 = w86Var4.e.h;
                        u39Var4.k.add(u39Var);
                        arrayList.add(u39Var4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            u39Var.e = t39.BOTTOM;
            while (i2 < o13Var.v0) {
                w86 w86Var5 = o13Var.u0[i2];
                if (z || w86Var5.i0 != 8) {
                    u39 u39Var5 = w86Var5.e.i;
                    u39Var5.k.add(u39Var);
                    arrayList.add(u39Var5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // defpackage.t230
    public final void e() {
        w86 w86Var = this.b;
        if (w86Var instanceof o13) {
            int i = ((o13) w86Var).w0;
            u39 u39Var = this.h;
            if (i == 0 || i == 1) {
                w86Var.a0 = u39Var.g;
            } else {
                w86Var.b0 = u39Var.g;
            }
        }
    }

    @Override // defpackage.t230
    public final void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.t230
    public final boolean k() {
        return false;
    }

    public final void m(u39 u39Var) {
        u39 u39Var2 = this.h;
        u39Var2.k.add(u39Var);
        u39Var.l.add(u39Var2);
    }
}
