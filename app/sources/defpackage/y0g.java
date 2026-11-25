package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y0g extends t230 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:117:0x0271  */
    @Override // defpackage.q39
    public final void a(q39 q39Var) {
        int iG;
        int i;
        int iG2;
        float f;
        float f2;
        float f3;
        int i2;
        if (x0g.a[this.j.ordinal()] == 3) {
            w86 w86Var = this.b;
            l(w86Var.J, w86Var.L, 0);
            return;
        }
        hg9 hg9Var = this.e;
        boolean z = hg9Var.j;
        u39 u39Var = this.h;
        u39 u39Var2 = this.i;
        if (!z && this.d == v86.MATCH_CONSTRAINT) {
            w86 w86Var2 = this.b;
            int i3 = w86Var2.s;
            if (i3 == 2) {
                w86 w86Var3 = w86Var2.V;
                if (w86Var3 != null) {
                    hg9 hg9Var2 = w86Var3.d.e;
                    if (hg9Var2.j) {
                        hg9Var.d((int) ((hg9Var2.g * w86Var2.x) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = w86Var2.t;
                if (i4 == 0 || i4 == 3) {
                    fg20 fg20Var = w86Var2.e;
                    u39 u39Var3 = fg20Var.h;
                    u39 u39Var4 = fg20Var.i;
                    boolean z2 = w86Var2.J.f != null;
                    boolean z3 = w86Var2.K.f != null;
                    boolean z4 = w86Var2.L.f != null;
                    boolean z5 = w86Var2.M.f != null;
                    int i5 = w86Var2.Z;
                    if (z2 && z3 && z4 && z5) {
                        float f4 = w86Var2.Y;
                        boolean z6 = u39Var3.j;
                        ArrayList arrayList = u39Var3.l;
                        int[] iArr = k;
                        if (z6 && u39Var4.j) {
                            if (u39Var.c && u39Var2.c) {
                                m(iArr, ((u39) u39Var.l.get(0)).g + u39Var.f, ((u39) u39Var2.l.get(0)).g - u39Var2.f, u39Var3.g + u39Var3.f, u39Var4.g - u39Var4.f, f4, i5);
                                hg9Var.d(iArr[0]);
                                this.b.e.e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (u39Var.j && u39Var2.j) {
                            if (!u39Var3.c || !u39Var4.c) {
                                return;
                            }
                            m(iArr, u39Var.g + u39Var.f, u39Var2.g - u39Var2.f, ((u39) arrayList.get(0)).g + u39Var3.f, ((u39) u39Var4.l.get(0)).g - u39Var4.f, f4, i5);
                            hg9Var.d(iArr[0]);
                            this.b.e.e.d(iArr[1]);
                        }
                        if (!u39Var.c || !u39Var2.c || !u39Var3.c || !u39Var4.c) {
                            return;
                        }
                        m(iArr, ((u39) u39Var.l.get(0)).g + u39Var.f, ((u39) u39Var2.l.get(0)).g - u39Var2.f, ((u39) arrayList.get(0)).g + u39Var3.f, ((u39) u39Var4.l.get(0)).g - u39Var4.f, f4, i5);
                        hg9Var.d(iArr[0]);
                        this.b.e.e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!u39Var.c || !u39Var2.c) {
                            return;
                        }
                        float f5 = w86Var2.Y;
                        int i6 = ((u39) u39Var.l.get(0)).g + u39Var.f;
                        int i7 = ((u39) u39Var2.l.get(0)).g - u39Var2.f;
                        if (i5 == -1 || i5 == 0) {
                            int iG3 = g(i7 - i6, 0);
                            int i8 = (int) ((iG3 * f5) + 0.5f);
                            int iG4 = g(i8, 1);
                            if (i8 != iG4) {
                                iG3 = (int) ((iG4 / f5) + 0.5f);
                            }
                            hg9Var.d(iG3);
                            this.b.e.e.d(iG4);
                        } else if (i5 == 1) {
                            int iG5 = g(i7 - i6, 0);
                            int i9 = (int) ((iG5 / f5) + 0.5f);
                            int iG6 = g(i9, 1);
                            if (i9 != iG6) {
                                iG5 = (int) ((iG6 * f5) + 0.5f);
                            }
                            hg9Var.d(iG5);
                            this.b.e.e.d(iG6);
                        }
                    } else if (z3 && z5) {
                        if (!u39Var3.c || !u39Var4.c) {
                            return;
                        }
                        float f6 = w86Var2.Y;
                        int i10 = ((u39) u39Var3.l.get(0)).g + u39Var3.f;
                        int i11 = ((u39) u39Var4.l.get(0)).g - u39Var4.f;
                        if (i5 == -1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f6) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f6) + 0.5f);
                            }
                            hg9Var.d(iG2);
                            this.b.e.e.d(iG);
                        } else if (i5 == 0) {
                            int iG7 = g(i11 - i10, 1);
                            int i12 = (int) ((iG7 * f6) + 0.5f);
                            int iG8 = g(i12, 0);
                            if (i12 != iG8) {
                                iG7 = (int) ((iG8 / f6) + 0.5f);
                            }
                            hg9Var.d(iG8);
                            this.b.e.e.d(iG7);
                        } else if (i5 == 1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f6) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f6) + 0.5f);
                            }
                            hg9Var.d(iG2);
                            this.b.e.e.d(iG);
                        }
                    }
                } else {
                    int i13 = w86Var2.Z;
                    if (i13 != -1) {
                        if (i13 == 0) {
                            f3 = w86Var2.e.e.g / w86Var2.Y;
                            i2 = (int) (f3 + 0.5f);
                        } else if (i13 != 1) {
                            i2 = 0;
                        } else {
                            f = w86Var2.e.e.g;
                            f2 = w86Var2.Y;
                        }
                        hg9Var.d(i2);
                    } else {
                        f = w86Var2.e.e.g;
                        f2 = w86Var2.Y;
                    }
                    f3 = f * f2;
                    i2 = (int) (f3 + 0.5f);
                    hg9Var.d(i2);
                }
            }
        }
        boolean z7 = u39Var.c;
        ArrayList arrayList2 = u39Var.l;
        if (z7) {
            boolean z8 = u39Var2.c;
            ArrayList arrayList3 = u39Var2.l;
            if (z8) {
                if (u39Var.j && u39Var2.j && hg9Var.j) {
                    return;
                }
                if (!hg9Var.j && this.d == v86.MATCH_CONSTRAINT) {
                    w86 w86Var4 = this.b;
                    if (w86Var4.s == 0 && !w86Var4.z()) {
                        u39 u39Var5 = (u39) arrayList2.get(0);
                        u39 u39Var6 = (u39) arrayList3.get(0);
                        int i14 = u39Var5.g + u39Var.f;
                        int i15 = u39Var6.g + u39Var2.f;
                        u39Var.d(i14);
                        u39Var2.d(i15);
                        hg9Var.d(i15 - i14);
                        return;
                    }
                }
                if (!hg9Var.j && this.d == v86.MATCH_CONSTRAINT && this.a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((u39) arrayList3.get(0)).g + u39Var2.f) - (((u39) arrayList2.get(0)).g + u39Var.f), hg9Var.m);
                    w86 w86Var5 = this.b;
                    int i16 = w86Var5.w;
                    int iMax = Math.max(w86Var5.v, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    hg9Var.d(iMax);
                }
                if (hg9Var.j) {
                    u39 u39Var7 = (u39) arrayList2.get(0);
                    u39 u39Var8 = (u39) arrayList3.get(0);
                    int i17 = u39Var7.g;
                    int i18 = u39Var.f + i17;
                    int i19 = u39Var8.g;
                    int i20 = u39Var2.f + i19;
                    float f7 = this.b.f0;
                    if (u39Var7 == u39Var8) {
                        f7 = 0.5f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    u39Var.d((int) ((((i19 - i17) - hg9Var.g) * f7) + i17 + 0.5f));
                    u39Var2.d(u39Var.g + hg9Var.g);
                }
            }
        }
    }

    @Override // defpackage.t230
    public final void e() {
        u39 u39Var = this.h;
        if (u39Var.j) {
            this.b.a0 = u39Var.g;
        }
    }

    @Override // defpackage.t230
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.t230
    public final boolean k() {
        return this.d != v86.MATCH_CONSTRAINT || this.b.s == 0;
    }

    public final void n() {
        this.g = false;
        u39 u39Var = this.h;
        u39Var.c();
        u39Var.j = false;
        u39 u39Var2 = this.i;
        u39Var2.c();
        u39Var2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.k0;
    }
}
