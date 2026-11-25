package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fg20 extends t230 {
    public u39 k;
    public r73 l;

    @Override // defpackage.q39
    public final void a(q39 q39Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (eg20.a[this.j.ordinal()] == 3) {
            w86 w86Var = this.b;
            l(w86Var.K, w86Var.M, 1);
            return;
        }
        hg9 hg9Var = this.e;
        if (hg9Var.c && !hg9Var.j && this.d == v86.MATCH_CONSTRAINT) {
            w86 w86Var2 = this.b;
            int i2 = w86Var2.t;
            if (i2 == 2) {
                w86 w86Var3 = w86Var2.V;
                if (w86Var3 != null) {
                    hg9 hg9Var2 = w86Var3.e.e;
                    if (hg9Var2.j) {
                        hg9Var.d((int) ((hg9Var2.g * w86Var2.A) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                hg9 hg9Var3 = w86Var2.d.e;
                if (hg9Var3.j) {
                    int i3 = w86Var2.Z;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f3 = hg9Var3.g * w86Var2.Y;
                            i = (int) (f3 + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        } else {
                            f = hg9Var3.g;
                            f2 = w86Var2.Y;
                        }
                        hg9Var.d(i);
                    } else {
                        f = hg9Var3.g;
                        f2 = w86Var2.Y;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    hg9Var.d(i);
                }
            }
        }
        u39 u39Var = this.h;
        boolean z = u39Var.c;
        ArrayList arrayList = u39Var.l;
        if (z) {
            u39 u39Var2 = this.i;
            boolean z2 = u39Var2.c;
            ArrayList arrayList2 = u39Var2.l;
            if (z2) {
                if (u39Var.j && u39Var2.j && hg9Var.j) {
                    return;
                }
                if (!hg9Var.j && this.d == v86.MATCH_CONSTRAINT) {
                    w86 w86Var4 = this.b;
                    if (w86Var4.s == 0 && !w86Var4.A()) {
                        u39 u39Var3 = (u39) arrayList.get(0);
                        u39 u39Var4 = (u39) arrayList2.get(0);
                        int i4 = u39Var3.g + u39Var.f;
                        int i5 = u39Var4.g + u39Var2.f;
                        u39Var.d(i4);
                        u39Var2.d(i5);
                        hg9Var.d(i5 - i4);
                        return;
                    }
                }
                if (!hg9Var.j && this.d == v86.MATCH_CONSTRAINT && this.a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    u39 u39Var5 = (u39) arrayList.get(0);
                    int i6 = (((u39) arrayList2.get(0)).g + u39Var2.f) - (u39Var5.g + u39Var.f);
                    int i7 = hg9Var.m;
                    if (i6 < i7) {
                        hg9Var.d(i6);
                    } else {
                        hg9Var.d(i7);
                    }
                }
                if (hg9Var.j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    u39 u39Var6 = (u39) arrayList.get(0);
                    u39 u39Var7 = (u39) arrayList2.get(0);
                    int i8 = u39Var6.g;
                    int i9 = u39Var.f + i8;
                    int i10 = u39Var7.g;
                    int i11 = u39Var2.f + i10;
                    float f4 = this.b.g0;
                    if (u39Var6 == u39Var7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    u39Var.d((int) ((((i10 - i8) - hg9Var.g) * f4) + i8 + 0.5f));
                    u39Var2.d(u39Var.g + hg9Var.g);
                }
            }
        }
    }

    @Override // defpackage.t230
    public final void d() {
        w86 w86Var;
        w86 w86Var2;
        w86 w86Var3;
        w86 w86Var4;
        u39 u39Var = this.k;
        w86 w86Var5 = this.b;
        boolean z = w86Var5.a;
        hg9 hg9Var = this.e;
        if (z) {
            hg9Var.d(w86Var5.m());
        }
        boolean z2 = hg9Var.j;
        ArrayList arrayList = hg9Var.k;
        ArrayList arrayList2 = hg9Var.l;
        u39 u39Var2 = this.i;
        u39 u39Var3 = this.h;
        if (!z2) {
            w86 w86Var6 = this.b;
            this.d = w86Var6.U[1];
            if (w86Var6.F) {
                this.l = new r73(this);
            }
            v86 v86Var = this.d;
            if (v86Var != v86.MATCH_CONSTRAINT) {
                if (v86Var == v86.MATCH_PARENT && (w86Var4 = this.b.V) != null && w86Var4.U[1] == v86.FIXED) {
                    int iM = (w86Var4.m() - this.b.K.e()) - this.b.M.e();
                    t230.b(u39Var3, w86Var4.e.h, this.b.K.e());
                    t230.b(u39Var2, w86Var4.e.i, -this.b.M.e());
                    hg9Var.d(iM);
                    return;
                }
                if (v86Var == v86.FIXED) {
                    hg9Var.d(this.b.m());
                }
            }
        } else if (this.d == v86.MATCH_PARENT && (w86Var2 = (w86Var = this.b).V) != null && w86Var2.U[1] == v86.FIXED) {
            t230.b(u39Var3, w86Var2.e.h, w86Var.K.e());
            t230.b(u39Var2, w86Var2.e.i, -this.b.M.e());
            return;
        }
        boolean z3 = hg9Var.j;
        if (z3) {
            w86 w86Var7 = this.b;
            if (w86Var7.a) {
                j76[] j76VarArr = w86Var7.R;
                j76 j76Var = j76VarArr[2];
                j76 j76Var2 = j76Var.f;
                if (j76Var2 != null && j76VarArr[3].f != null) {
                    boolean zA = w86Var7.A();
                    w86 w86Var8 = this.b;
                    if (zA) {
                        u39Var3.f = w86Var8.R[2].e();
                        u39Var2.f = -this.b.R[3].e();
                    } else {
                        u39 u39VarH = t230.h(w86Var8.R[2]);
                        if (u39VarH != null) {
                            t230.b(u39Var3, u39VarH, this.b.R[2].e());
                        }
                        u39 u39VarH2 = t230.h(this.b.R[3]);
                        if (u39VarH2 != null) {
                            t230.b(u39Var2, u39VarH2, -this.b.R[3].e());
                        }
                        u39Var3.b = true;
                        u39Var2.b = true;
                    }
                    w86 w86Var9 = this.b;
                    if (w86Var9.F) {
                        t230.b(u39Var, u39Var3, w86Var9.c0);
                        return;
                    }
                    return;
                }
                if (j76Var2 != null) {
                    u39 u39VarH3 = t230.h(j76Var);
                    if (u39VarH3 != null) {
                        t230.b(u39Var3, u39VarH3, this.b.R[2].e());
                        t230.b(u39Var2, u39Var3, hg9Var.g);
                        w86 w86Var10 = this.b;
                        if (w86Var10.F) {
                            t230.b(u39Var, u39Var3, w86Var10.c0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                j76 j76Var3 = j76VarArr[3];
                if (j76Var3.f != null) {
                    u39 u39VarH4 = t230.h(j76Var3);
                    if (u39VarH4 != null) {
                        t230.b(u39Var2, u39VarH4, -this.b.R[3].e());
                        t230.b(u39Var3, u39Var2, -hg9Var.g);
                    }
                    w86 w86Var11 = this.b;
                    if (w86Var11.F) {
                        t230.b(u39Var, u39Var3, w86Var11.c0);
                        return;
                    }
                    return;
                }
                j76 j76Var4 = j76VarArr[4];
                if (j76Var4.f != null) {
                    u39 u39VarH5 = t230.h(j76Var4);
                    if (u39VarH5 != null) {
                        t230.b(u39Var, u39VarH5, 0);
                        t230.b(u39Var3, u39Var, -this.b.c0);
                        t230.b(u39Var2, u39Var3, hg9Var.g);
                        return;
                    }
                    return;
                }
                if ((w86Var7 instanceof knf) || w86Var7.V == null || w86Var7.k(i76.CENTER).f != null) {
                    return;
                }
                w86 w86Var12 = this.b;
                t230.b(u39Var3, w86Var12.V.e.h, w86Var12.u());
                t230.b(u39Var2, u39Var3, hg9Var.g);
                w86 w86Var13 = this.b;
                if (w86Var13.F) {
                    t230.b(u39Var, u39Var3, w86Var13.c0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != v86.MATCH_CONSTRAINT) {
            hg9Var.b(this);
        } else {
            w86 w86Var14 = this.b;
            int i = w86Var14.t;
            if (i == 2) {
                w86 w86Var15 = w86Var14.V;
                if (w86Var15 != null) {
                    hg9 hg9Var2 = w86Var15.e.e;
                    arrayList2.add(hg9Var2);
                    hg9Var2.k.add(hg9Var);
                    hg9Var.b = true;
                    arrayList.add(u39Var3);
                    arrayList.add(u39Var2);
                }
            } else if (i == 3 && !w86Var14.A()) {
                w86 w86Var16 = this.b;
                if (w86Var16.s != 3) {
                    hg9 hg9Var3 = w86Var16.d.e;
                    arrayList2.add(hg9Var3);
                    hg9Var3.k.add(hg9Var);
                    hg9Var.b = true;
                    arrayList.add(u39Var3);
                    arrayList.add(u39Var2);
                }
            }
        }
        w86 w86Var17 = this.b;
        j76[] j76VarArr2 = w86Var17.R;
        j76 j76Var5 = j76VarArr2[2];
        j76 j76Var6 = j76Var5.f;
        if (j76Var6 != null && j76VarArr2[3].f != null) {
            boolean zA2 = w86Var17.A();
            w86 w86Var18 = this.b;
            if (zA2) {
                u39Var3.f = w86Var18.R[2].e();
                u39Var2.f = -this.b.R[3].e();
            } else {
                u39 u39VarH6 = t230.h(w86Var18.R[2]);
                u39 u39VarH7 = t230.h(this.b.R[3]);
                if (u39VarH6 != null) {
                    u39VarH6.b(this);
                }
                if (u39VarH7 != null) {
                    u39VarH7.b(this);
                }
                this.j = s230.CENTER;
            }
            if (this.b.F) {
                c(u39Var, u39Var3, 1, this.l);
            }
        } else if (j76Var6 != null) {
            u39 u39VarH8 = t230.h(j76Var5);
            if (u39VarH8 != null) {
                t230.b(u39Var3, u39VarH8, this.b.R[2].e());
                c(u39Var2, u39Var3, 1, hg9Var);
                if (this.b.F) {
                    c(u39Var, u39Var3, 1, this.l);
                }
                v86 v86Var2 = this.d;
                v86 v86Var3 = v86.MATCH_CONSTRAINT;
                if (v86Var2 == v86Var3) {
                    w86 w86Var19 = this.b;
                    if (w86Var19.Y > 0.0f) {
                        y0g y0gVar = w86Var19.d;
                        if (y0gVar.d == v86Var3) {
                            y0gVar.e.k.add(hg9Var);
                            arrayList2.add(this.b.d.e);
                            hg9Var.a = this;
                        }
                    }
                }
            }
        } else {
            j76 j76Var7 = j76VarArr2[3];
            if (j76Var7.f != null) {
                u39 u39VarH9 = t230.h(j76Var7);
                if (u39VarH9 != null) {
                    t230.b(u39Var2, u39VarH9, -this.b.R[3].e());
                    c(u39Var3, u39Var2, -1, hg9Var);
                    if (this.b.F) {
                        c(u39Var, u39Var3, 1, this.l);
                    }
                }
            } else {
                j76 j76Var8 = j76VarArr2[4];
                if (j76Var8.f != null) {
                    u39 u39VarH10 = t230.h(j76Var8);
                    if (u39VarH10 != null) {
                        t230.b(u39Var, u39VarH10, 0);
                        c(u39Var3, u39Var, -1, this.l);
                        c(u39Var2, u39Var3, 1, hg9Var);
                    }
                } else if (!(w86Var17 instanceof knf) && (w86Var3 = w86Var17.V) != null) {
                    t230.b(u39Var3, w86Var3.e.h, w86Var17.u());
                    c(u39Var2, u39Var3, 1, hg9Var);
                    if (this.b.F) {
                        c(u39Var, u39Var3, 1, this.l);
                    }
                    v86 v86Var4 = this.d;
                    v86 v86Var5 = v86.MATCH_CONSTRAINT;
                    if (v86Var4 == v86Var5) {
                        w86 w86Var20 = this.b;
                        if (w86Var20.Y > 0.0f) {
                            y0g y0gVar2 = w86Var20.d;
                            if (y0gVar2.d == v86Var5) {
                                y0gVar2.e.k.add(hg9Var);
                                arrayList2.add(this.b.d.e);
                                hg9Var.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            hg9Var.c = true;
        }
    }

    @Override // defpackage.t230
    public final void e() {
        u39 u39Var = this.h;
        if (u39Var.j) {
            this.b.b0 = u39Var.g;
        }
    }

    @Override // defpackage.t230
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.t230
    public final boolean k() {
        return this.d != v86.MATCH_CONSTRAINT || this.b.t == 0;
    }

    public final void m() {
        this.g = false;
        u39 u39Var = this.h;
        u39Var.c();
        u39Var.j = false;
        u39 u39Var2 = this.i;
        u39Var2.c();
        u39Var2.j = false;
        u39 u39Var3 = this.k;
        u39Var3.c();
        u39Var3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.k0;
    }
}
