package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class t230 implements q39 {
    public int a;
    public w86 b;
    public qdu c;
    public v86 d;
    public final hg9 e = new hg9(this);
    public int f = 0;
    public boolean g = false;
    public final u39 h = new u39(this);
    public final u39 i = new u39(this);
    public s230 j = s230.NONE;

    public t230(w86 w86Var) {
        this.b = w86Var;
    }

    public static void b(u39 u39Var, u39 u39Var2, int i) {
        u39Var.l.add(u39Var2);
        u39Var.f = i;
        u39Var2.k.add(u39Var);
    }

    public static u39 h(j76 j76Var) {
        j76 j76Var2 = j76Var.f;
        if (j76Var2 == null) {
            return null;
        }
        w86 w86Var = j76Var2.d;
        int i = r230.a[j76Var2.e.ordinal()];
        if (i == 1) {
            return w86Var.d.h;
        }
        if (i == 2) {
            return w86Var.d.i;
        }
        if (i == 3) {
            return w86Var.e.h;
        }
        if (i == 4) {
            return w86Var.e.k;
        }
        if (i != 5) {
            return null;
        }
        return w86Var.e.i;
    }

    public static u39 i(j76 j76Var, int i) {
        j76 j76Var2 = j76Var.f;
        if (j76Var2 == null) {
            return null;
        }
        w86 w86Var = j76Var2.d;
        t230 t230Var = i == 0 ? w86Var.d : w86Var.e;
        int i2 = r230.a[j76Var2.e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return t230Var.i;
        }
        return t230Var.h;
    }

    public final void c(u39 u39Var, u39 u39Var2, int i, hg9 hg9Var) {
        u39Var.l.add(u39Var2);
        u39Var.l.add(this.e);
        u39Var.h = i;
        u39Var.i = hg9Var;
        u39Var2.k.add(u39Var);
        hg9Var.k.add(u39Var);
    }

    public void d() {
        w86 w86Var;
        w86 w86Var2;
        v86 v86Var;
        w86 w86Var3;
        w86 w86Var4;
        v86 v86Var2;
        w86 w86Var5 = this.b;
        boolean z = w86Var5.a;
        hg9 hg9Var = this.e;
        if (z) {
            hg9Var.d(w86Var5.s());
        }
        boolean z2 = hg9Var.j;
        ArrayList arrayList = hg9Var.k;
        ArrayList arrayList2 = hg9Var.l;
        u39 u39Var = this.i;
        u39 u39Var2 = this.h;
        if (z2) {
            v86 v86Var3 = this.d;
            v86 v86Var4 = v86.MATCH_PARENT;
            if (v86Var3 == v86Var4 && (w86Var2 = (w86Var = this.b).V) != null && ((v86Var = w86Var2.U[0]) == v86.FIXED || v86Var == v86Var4)) {
                b(u39Var2, w86Var2.d.h, w86Var.J.e());
                b(u39Var, w86Var2.d.i, -this.b.L.e());
                return;
            }
        } else {
            w86 w86Var6 = this.b;
            v86 v86Var5 = w86Var6.U[0];
            this.d = v86Var5;
            if (v86Var5 != v86.MATCH_CONSTRAINT) {
                v86 v86Var6 = v86.MATCH_PARENT;
                if (v86Var5 == v86Var6 && (w86Var4 = w86Var6.V) != null && ((v86Var2 = w86Var4.U[0]) == v86.FIXED || v86Var2 == v86Var6)) {
                    int iS = (w86Var4.s() - this.b.J.e()) - this.b.L.e();
                    b(u39Var2, w86Var4.d.h, this.b.J.e());
                    b(u39Var, w86Var4.d.i, -this.b.L.e());
                    hg9Var.d(iS);
                    return;
                }
                if (v86Var5 == v86.FIXED) {
                    hg9Var.d(w86Var6.s());
                }
            }
        }
        if (hg9Var.j) {
            w86 w86Var7 = this.b;
            if (w86Var7.a) {
                j76[] j76VarArr = w86Var7.R;
                j76 j76Var = j76VarArr[0];
                j76 j76Var2 = j76Var.f;
                if (j76Var2 != null && j76VarArr[1].f != null) {
                    boolean z3 = w86Var7.z();
                    w86 w86Var8 = this.b;
                    if (z3) {
                        u39Var2.f = w86Var8.R[0].e();
                        u39Var.f = -this.b.R[1].e();
                        return;
                    }
                    u39 u39VarH = h(w86Var8.R[0]);
                    if (u39VarH != null) {
                        b(u39Var2, u39VarH, this.b.R[0].e());
                    }
                    u39 u39VarH2 = h(this.b.R[1]);
                    if (u39VarH2 != null) {
                        b(u39Var, u39VarH2, -this.b.R[1].e());
                    }
                    u39Var2.b = true;
                    u39Var.b = true;
                    return;
                }
                if (j76Var2 != null) {
                    u39 u39VarH3 = h(j76Var);
                    if (u39VarH3 != null) {
                        b(u39Var2, u39VarH3, this.b.R[0].e());
                        b(u39Var, u39Var2, hg9Var.g);
                        return;
                    }
                    return;
                }
                j76 j76Var3 = j76VarArr[1];
                if (j76Var3.f != null) {
                    u39 u39VarH4 = h(j76Var3);
                    if (u39VarH4 != null) {
                        b(u39Var, u39VarH4, -this.b.R[1].e());
                        b(u39Var2, u39Var, -hg9Var.g);
                        return;
                    }
                    return;
                }
                if ((w86Var7 instanceof knf) || w86Var7.V == null || w86Var7.k(i76.CENTER).f != null) {
                    return;
                }
                w86 w86Var9 = this.b;
                b(u39Var2, w86Var9.V.d.h, w86Var9.t());
                b(u39Var, u39Var2, hg9Var.g);
                return;
            }
        }
        if (this.d == v86.MATCH_CONSTRAINT) {
            w86 w86Var10 = this.b;
            int i = w86Var10.s;
            if (i == 2) {
                w86 w86Var11 = w86Var10.V;
                if (w86Var11 != null) {
                    hg9 hg9Var2 = w86Var11.e.e;
                    arrayList2.add(hg9Var2);
                    hg9Var2.k.add(hg9Var);
                    hg9Var.b = true;
                    arrayList.add(u39Var2);
                    arrayList.add(u39Var);
                }
            } else if (i == 3) {
                if (w86Var10.t == 3) {
                    u39Var2.a = this;
                    u39Var.a = this;
                    fg20 fg20Var = w86Var10.e;
                    fg20Var.h.a = this;
                    fg20Var.i.a = this;
                    hg9Var.a = this;
                    if (w86Var10.A()) {
                        arrayList2.add(this.b.e.e);
                        this.b.e.e.k.add(hg9Var);
                        fg20 fg20Var2 = this.b.e;
                        fg20Var2.e.a = this;
                        arrayList2.add(fg20Var2.h);
                        arrayList2.add(this.b.e.i);
                        this.b.e.h.k.add(hg9Var);
                        this.b.e.i.k.add(hg9Var);
                    } else {
                        boolean z4 = this.b.z();
                        w86 w86Var12 = this.b;
                        if (z4) {
                            w86Var12.e.e.l.add(hg9Var);
                            arrayList.add(this.b.e.e);
                        } else {
                            w86Var12.e.e.l.add(hg9Var);
                        }
                    }
                } else {
                    hg9 hg9Var3 = w86Var10.e.e;
                    arrayList2.add(hg9Var3);
                    hg9Var3.k.add(hg9Var);
                    this.b.e.h.k.add(hg9Var);
                    this.b.e.i.k.add(hg9Var);
                    hg9Var.b = true;
                    arrayList.add(u39Var2);
                    arrayList.add(u39Var);
                    u39Var2.l.add(hg9Var);
                    u39Var.l.add(hg9Var);
                }
            }
        }
        w86 w86Var13 = this.b;
        j76[] j76VarArr2 = w86Var13.R;
        j76 j76Var4 = j76VarArr2[0];
        j76 j76Var5 = j76Var4.f;
        if (j76Var5 != null && j76VarArr2[1].f != null) {
            boolean z5 = w86Var13.z();
            w86 w86Var14 = this.b;
            if (z5) {
                u39Var2.f = w86Var14.R[0].e();
                u39Var.f = -this.b.R[1].e();
                return;
            }
            u39 u39VarH5 = h(w86Var14.R[0]);
            u39 u39VarH6 = h(this.b.R[1]);
            if (u39VarH5 != null) {
                u39VarH5.b(this);
            }
            if (u39VarH6 != null) {
                u39VarH6.b(this);
            }
            this.j = s230.CENTER;
            return;
        }
        if (j76Var5 != null) {
            u39 u39VarH7 = h(j76Var4);
            if (u39VarH7 != null) {
                b(u39Var2, u39VarH7, this.b.R[0].e());
                c(u39Var, u39Var2, 1, hg9Var);
                return;
            }
            return;
        }
        j76 j76Var6 = j76VarArr2[1];
        if (j76Var6.f != null) {
            u39 u39VarH8 = h(j76Var6);
            if (u39VarH8 != null) {
                b(u39Var, u39VarH8, -this.b.R[1].e());
                c(u39Var2, u39Var, -1, hg9Var);
                return;
            }
            return;
        }
        if ((w86Var13 instanceof knf) || (w86Var3 = w86Var13.V) == null) {
            return;
        }
        b(u39Var2, w86Var3.d.h, w86Var13.t());
        c(u39Var, u39Var2, 1, hg9Var);
    }

    public void e() {
        w86 w86Var = this.b;
        int i = ((ldf) w86Var).y0;
        u39 u39Var = this.h;
        if (i == 1) {
            w86Var.a0 = u39Var.g;
        } else {
            w86Var.b0 = u39Var.g;
        }
    }

    public void f() {
        this.h.c();
    }

    public final int g(int i, int i2) {
        w86 w86Var = this.b;
        if (i2 == 0) {
            int i3 = w86Var.w;
            int iMax = Math.max(w86Var.v, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            int i4 = w86Var.z;
            int iMax2 = Math.max(w86Var.y, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public long j() {
        hg9 hg9Var = this.e;
        if (hg9Var.j) {
            return hg9Var.g;
        }
        return 0L;
    }

    public boolean k() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    public final void l(j76 j76Var, j76 j76Var2, int i) {
        hg9 hg9Var;
        float f;
        int i2;
        int i3;
        u39 u39VarH = h(j76Var);
        u39 u39VarH2 = h(j76Var2);
        if (u39VarH.j && u39VarH2.j) {
            int iE = j76Var.e() + u39VarH.g;
            int iE2 = u39VarH2.g - j76Var2.e();
            int i4 = iE2 - iE;
            hg9 hg9Var2 = this.e;
            if (!hg9Var2.j) {
                v86 v86Var = this.d;
                v86 v86Var2 = v86.MATCH_CONSTRAINT;
                if (v86Var == v86Var2) {
                    int i5 = this.a;
                    if (i5 == 0) {
                        hg9Var2.d(g(i4, i));
                    } else if (i5 == 1) {
                        hg9Var2.d(Math.min(g(hg9Var2.m, i), i4));
                    } else if (i5 == 2) {
                        w86 w86Var = this.b;
                        w86 w86Var2 = w86Var.V;
                        if (w86Var2 != null) {
                            hg9 hg9Var3 = (i == 0 ? w86Var2.d : w86Var2.e).e;
                            if (hg9Var3.j) {
                                hg9Var2.d(g((int) ((hg9Var3.g * (i == 0 ? w86Var.x : w86Var.A)) + 0.5f), i));
                            }
                        }
                    } else if (i5 == 3) {
                        w86 w86Var3 = this.b;
                        t230 t230Var = w86Var3.d;
                        if (t230Var.d == v86Var2 && t230Var.a == 3) {
                            fg20 fg20Var = w86Var3.e;
                            if (fg20Var.d != v86Var2 || fg20Var.a != 3) {
                                if (i == 0) {
                                    t230Var = w86Var3.e;
                                }
                                hg9Var = t230Var.e;
                                if (hg9Var.j) {
                                    f = w86Var3.Y;
                                    i2 = hg9Var.g;
                                    if (i == 1) {
                                        i3 = (int) ((i2 / f) + 0.5f);
                                    } else {
                                        i3 = (int) ((f * i2) + 0.5f);
                                    }
                                    hg9Var2.d(i3);
                                }
                            }
                        } else {
                            if (i == 0) {
                                t230Var = w86Var3.e;
                            }
                            hg9Var = t230Var.e;
                            if (hg9Var.j) {
                                f = w86Var3.Y;
                                i2 = hg9Var.g;
                                if (i == 1) {
                                    i3 = (int) ((i2 / f) + 0.5f);
                                } else {
                                    i3 = (int) ((f * i2) + 0.5f);
                                }
                                hg9Var2.d(i3);
                            }
                        }
                    }
                }
            }
            if (hg9Var2.j) {
                int i6 = hg9Var2.g;
                u39 u39Var = this.i;
                u39 u39Var2 = this.h;
                if (i6 == i4) {
                    u39Var2.d(iE);
                    u39Var.d(iE2);
                    return;
                }
                w86 w86Var4 = this.b;
                float f2 = i == 0 ? w86Var4.f0 : w86Var4.g0;
                if (u39VarH == u39VarH2) {
                    iE = u39VarH.g;
                    iE2 = u39VarH2.g;
                    f2 = 0.5f;
                }
                u39Var2.d((int) ((((iE2 - iE) - i6) * f2) + iE + 0.5f));
                u39Var.d(u39Var2.g + hg9Var2.g);
            }
        }
    }
}
