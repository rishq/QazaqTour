package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cd4 extends t230 {
    public final ArrayList k;
    public int l;

    public cd4(w86 w86Var, int i) {
        w86 w86Var2;
        super(w86Var);
        ArrayList<t230> arrayList = new ArrayList();
        this.k = arrayList;
        this.f = i;
        w86 w86Var3 = this.b;
        w86 w86VarO = w86Var3.o(i);
        while (true) {
            w86Var2 = w86Var3;
            w86Var3 = w86VarO;
            if (w86Var3 == null) {
                break;
            } else {
                w86VarO = w86Var3.o(this.f);
            }
        }
        this.b = w86Var2;
        int i2 = this.f;
        arrayList.add(i2 == 0 ? w86Var2.d : i2 == 1 ? w86Var2.e : null);
        w86 w86VarN = w86Var2.n(this.f);
        while (w86VarN != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? w86VarN.d : i3 == 1 ? w86VarN.e : null);
            w86VarN = w86VarN.n(this.f);
        }
        for (t230 t230Var : arrayList) {
            int i4 = this.f;
            if (i4 == 0) {
                t230Var.b.b = this;
            } else if (i4 == 1) {
                t230Var.b.c = this;
            }
        }
        if (this.f == 0 && ((x86) this.b.V).z0 && arrayList.size() > 1) {
            this.b = ((t230) u.f(1, arrayList)).b;
        }
        int i5 = this.f;
        w86 w86Var4 = this.b;
        this.l = i5 == 0 ? w86Var4.l0 : w86Var4.m0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[ADDED_TO_REGION] */
    @Override // defpackage.q39
    public final void a(q39 q39Var) {
        int i;
        int i2;
        boolean z;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f4;
        u39 u39Var = this.h;
        if (u39Var.j) {
            u39 u39Var2 = this.i;
            if (u39Var2.j) {
                w86 w86Var = this.b.V;
                boolean z2 = w86Var instanceof x86 ? ((x86) w86Var).z0 : false;
                int i12 = u39Var2.g - u39Var.g;
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i13 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i13 >= size) {
                        i13 = -1;
                        break;
                    } else if (((t230) arrayList.get(i13)).b.i0 != 8) {
                        break;
                    } else {
                        i13++;
                    }
                }
                int i14 = size - 1;
                for (int i15 = i14; i15 >= 0; i15--) {
                    if (((t230) arrayList.get(i15)).b.i0 != 8) {
                        i = i15;
                        break;
                    }
                }
                int i16 = 0;
                while (true) {
                    if (i16 >= 2) {
                        z = z2;
                        f = 0.0f;
                        f2 = 0.0f;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        break;
                    }
                    f = 0.0f;
                    i4 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    f2 = 0.0f;
                    while (i17 < size) {
                        t230 t230Var = (t230) arrayList.get(i17);
                        w86 w86Var2 = t230Var.b;
                        boolean z3 = z2;
                        if (w86Var2.i0 != i2) {
                            i19++;
                            if (i17 > 0 && i17 >= i13) {
                                i4 += t230Var.h.f;
                            }
                            hg9 hg9Var = t230Var.e;
                            int i20 = hg9Var.g;
                            int i21 = i4;
                            boolean z4 = t230Var.d != v86.MATCH_CONSTRAINT;
                            if (z4) {
                                int i22 = this.f;
                                if (i22 == 0 && !w86Var2.d.e.j) {
                                    return;
                                }
                                if (i22 == 1 && !w86Var2.e.e.j) {
                                    return;
                                }
                            } else {
                                if (t230Var.a == 1 && i16 == 0) {
                                    i11 = hg9Var.m;
                                    i18++;
                                } else {
                                    if (hg9Var.j) {
                                        i11 = i20;
                                    }
                                    if (z4) {
                                        i4 = i21 + i11;
                                    } else {
                                        i18++;
                                        f4 = w86Var2.n0[this.f];
                                        if (f4 >= 0.0f) {
                                            f2 += f4;
                                        }
                                        i4 = i21;
                                    }
                                    if (i17 >= i14 && i17 < i) {
                                        i4 += -t230Var.i.f;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i18++;
                                    f4 = w86Var2.n0[this.f];
                                    if (f4 >= 0.0f) {
                                        f2 += f4;
                                    }
                                    i4 = i21;
                                } else {
                                    i4 = i21 + i11;
                                }
                                if (i17 >= i14) {
                                }
                            }
                            i11 = i20;
                            if (z4) {
                                i18++;
                                f4 = w86Var2.n0[this.f];
                                if (f4 >= 0.0f) {
                                    f2 += f4;
                                }
                                i4 = i21;
                            } else {
                                i4 = i21 + i11;
                            }
                            if (i17 >= i14) {
                            }
                        }
                        i17++;
                        z2 = z3;
                        i2 = 8;
                    }
                    z = z2;
                    if (i4 < i12 || i18 == 0) {
                        i3 = i18;
                        i5 = i19;
                        break;
                    } else {
                        i16++;
                        z2 = z;
                        i2 = 8;
                    }
                }
                int i23 = u39Var.g;
                if (z) {
                    i23 = u39Var2.g;
                }
                float f5 = 0.5f;
                if (i4 > i12) {
                    i23 = z ? i23 + ((int) (((i4 - i12) / 2.0f) + 0.5f)) : i23 - ((int) (((i4 - i12) / 2.0f) + 0.5f));
                }
                if (i3 > 0) {
                    float f6 = i12 - i4;
                    int i24 = (int) ((f6 / i3) + 0.5f);
                    int i25 = 0;
                    int i26 = 0;
                    while (i25 < size) {
                        float f7 = f5;
                        t230 t230Var2 = (t230) arrayList.get(i25);
                        int i27 = i23;
                        w86 w86Var3 = t230Var2.b;
                        int i28 = i3;
                        hg9 hg9Var2 = t230Var2.e;
                        int i29 = i4;
                        float f8 = f6;
                        if (w86Var3.i0 != 8 && t230Var2.d == v86.MATCH_CONSTRAINT && !hg9Var2.j) {
                            int i30 = f2 > f ? (int) (((w86Var3.n0[this.f] * f8) / f2) + f7) : i24;
                            if (this.f == 0) {
                                i9 = w86Var3.w;
                                i10 = w86Var3.v;
                            } else {
                                i9 = w86Var3.z;
                                i10 = w86Var3.y;
                            }
                            int iMax = Math.max(i10, t230Var2.a == 1 ? Math.min(i30, hg9Var2.m) : i30);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != i30) {
                                i26++;
                                i30 = iMax;
                            }
                            hg9Var2.d(i30);
                        }
                        i25++;
                        i23 = i27;
                        f5 = f7;
                        i3 = i28;
                        i4 = i29;
                        f6 = f8;
                        i24 = i24;
                    }
                    i6 = i23;
                    f3 = f5;
                    int i31 = i3;
                    int i32 = i4;
                    if (i26 > 0) {
                        i3 = i31 - i26;
                        i4 = 0;
                        for (int i33 = 0; i33 < size; i33++) {
                            t230 t230Var3 = (t230) arrayList.get(i33);
                            if (t230Var3.b.i0 != 8) {
                                if (i33 > 0 && i33 >= i13) {
                                    i4 += t230Var3.h.f;
                                }
                                i4 += t230Var3.e.g;
                                if (i33 < i14 && i33 < i) {
                                    i4 += -t230Var3.i.f;
                                }
                            }
                        }
                    } else {
                        i3 = i31;
                        i4 = i32;
                    }
                    i8 = 2;
                    if (this.l == 2 && i26 == 0) {
                        i7 = 0;
                        this.l = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    i6 = i23;
                    f3 = 0.5f;
                    i7 = 0;
                    i8 = 2;
                }
                if (i4 > i12) {
                    this.l = i8;
                }
                if (i5 > 0 && i3 == 0 && i13 == i) {
                    this.l = i8;
                }
                int i34 = this.l;
                if (i34 == 1) {
                    int i35 = i5 > 1 ? (i12 - i4) / (i5 - 1) : i5 == 1 ? (i12 - i4) / 2 : i7;
                    if (i3 > 0) {
                        i35 = i7;
                    }
                    int i36 = i6;
                    for (int i37 = i7; i37 < size; i37++) {
                        t230 t230Var4 = (t230) arrayList.get(z ? size - (i37 + 1) : i37);
                        w86 w86Var4 = t230Var4.b;
                        u39 u39Var3 = t230Var4.i;
                        u39 u39Var4 = t230Var4.h;
                        if (w86Var4.i0 == 8) {
                            u39Var4.d(i36);
                            u39Var3.d(i36);
                        } else {
                            if (i37 > 0) {
                                i36 = z ? i36 - i35 : i36 + i35;
                            }
                            if (i37 > 0 && i37 >= i13) {
                                i36 = z ? i36 - u39Var4.f : i36 + u39Var4.f;
                            }
                            if (z) {
                                u39Var3.d(i36);
                            } else {
                                u39Var4.d(i36);
                            }
                            hg9 hg9Var3 = t230Var4.e;
                            int i38 = hg9Var3.g;
                            if (t230Var4.d == v86.MATCH_CONSTRAINT && t230Var4.a == 1) {
                                i38 = hg9Var3.m;
                            }
                            i36 = z ? i36 - i38 : i36 + i38;
                            if (z) {
                                u39Var4.d(i36);
                            } else {
                                u39Var3.d(i36);
                            }
                            t230Var4.g = true;
                            if (i37 < i14 && i37 < i) {
                                i36 = z ? i36 - (-u39Var3.f) : i36 + (-u39Var3.f);
                            }
                        }
                    }
                    return;
                }
                if (i34 == 0) {
                    int i39 = (i12 - i4) / (i5 + 1);
                    if (i3 > 0) {
                        i39 = i7;
                    }
                    int i40 = i6;
                    for (int i41 = i7; i41 < size; i41++) {
                        t230 t230Var5 = (t230) arrayList.get(z ? size - (i41 + 1) : i41);
                        w86 w86Var5 = t230Var5.b;
                        u39 u39Var5 = t230Var5.i;
                        u39 u39Var6 = t230Var5.h;
                        if (w86Var5.i0 == 8) {
                            u39Var6.d(i40);
                            u39Var5.d(i40);
                        } else {
                            int i42 = z ? i40 - i39 : i40 + i39;
                            if (i41 > 0 && i41 >= i13) {
                                i42 = z ? i42 - u39Var6.f : i42 + u39Var6.f;
                            }
                            if (z) {
                                u39Var5.d(i42);
                            } else {
                                u39Var6.d(i42);
                            }
                            hg9 hg9Var4 = t230Var5.e;
                            int iMin = hg9Var4.g;
                            if (t230Var5.d == v86.MATCH_CONSTRAINT && t230Var5.a == 1) {
                                iMin = Math.min(iMin, hg9Var4.m);
                            }
                            i40 = z ? i42 - iMin : i42 + iMin;
                            if (z) {
                                u39Var6.d(i40);
                            } else {
                                u39Var5.d(i40);
                            }
                            if (i41 < i14 && i41 < i) {
                                i40 = z ? i40 - (-u39Var5.f) : i40 + (-u39Var5.f);
                            }
                        }
                    }
                    return;
                }
                if (i34 == 2) {
                    int i43 = this.f;
                    w86 w86Var6 = this.b;
                    float f9 = i43 == 0 ? w86Var6.f0 : w86Var6.g0;
                    if (z) {
                        f9 = 1.0f - f9;
                    }
                    int i44 = (int) (((i12 - i4) * f9) + f3);
                    if (i44 < 0 || i3 > 0) {
                        i44 = i7;
                    }
                    int i45 = z ? i6 - i44 : i6 + i44;
                    for (int i46 = i7; i46 < size; i46++) {
                        t230 t230Var6 = (t230) arrayList.get(z ? size - (i46 + 1) : i46);
                        w86 w86Var7 = t230Var6.b;
                        u39 u39Var7 = t230Var6.i;
                        u39 u39Var8 = t230Var6.h;
                        if (w86Var7.i0 == 8) {
                            u39Var8.d(i45);
                            u39Var7.d(i45);
                        } else {
                            if (i46 > 0 && i46 >= i13) {
                                i45 = z ? i45 - u39Var8.f : i45 + u39Var8.f;
                            }
                            if (z) {
                                u39Var7.d(i45);
                            } else {
                                u39Var8.d(i45);
                            }
                            hg9 hg9Var5 = t230Var6.e;
                            int i47 = hg9Var5.g;
                            if (t230Var6.d == v86.MATCH_CONSTRAINT && t230Var6.a == 1) {
                                i47 = hg9Var5.m;
                            }
                            i45 = z ? i45 - i47 : i45 + i47;
                            if (z) {
                                u39Var8.d(i45);
                            } else {
                                u39Var7.d(i45);
                            }
                            if (i46 < i14 && i46 < i) {
                                i45 = z ? i45 - (-u39Var7.f) : i45 + (-u39Var7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.t230
    public final void d() {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((t230) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        w86 w86Var = ((t230) arrayList.get(0)).b;
        w86 w86Var2 = ((t230) arrayList.get(size - 1)).b;
        int i = this.f;
        u39 u39Var = this.i;
        u39 u39Var2 = this.h;
        if (i == 0) {
            j76 j76Var = w86Var.J;
            j76 j76Var2 = w86Var2.L;
            u39 u39VarI = t230.i(j76Var, 0);
            int iE = j76Var.e();
            w86 w86VarM = m();
            if (w86VarM != null) {
                iE = w86VarM.J.e();
            }
            if (u39VarI != null) {
                t230.b(u39Var2, u39VarI, iE);
            }
            u39 u39VarI2 = t230.i(j76Var2, 0);
            int iE2 = j76Var2.e();
            w86 w86VarN = n();
            if (w86VarN != null) {
                iE2 = w86VarN.L.e();
            }
            if (u39VarI2 != null) {
                t230.b(u39Var, u39VarI2, -iE2);
            }
        } else {
            j76 j76Var3 = w86Var.K;
            j76 j76Var4 = w86Var2.M;
            u39 u39VarI3 = t230.i(j76Var3, 1);
            int iE3 = j76Var3.e();
            w86 w86VarM2 = m();
            if (w86VarM2 != null) {
                iE3 = w86VarM2.K.e();
            }
            if (u39VarI3 != null) {
                t230.b(u39Var2, u39VarI3, iE3);
            }
            u39 u39VarI4 = t230.i(j76Var4, 1);
            int iE4 = j76Var4.e();
            w86 w86VarN2 = n();
            if (w86VarN2 != null) {
                iE4 = w86VarN2.M.e();
            }
            if (u39VarI4 != null) {
                t230.b(u39Var, u39VarI4, -iE4);
            }
        }
        u39Var2.a = this;
        u39Var.a = this;
    }

    @Override // defpackage.t230
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((t230) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // defpackage.t230
    public final void f() {
        this.c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((t230) it.next()).f();
        }
    }

    @Override // defpackage.t230
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            t230 t230Var = (t230) arrayList.get(i);
            j = ((long) t230Var.i.f) + t230Var.j() + j + ((long) t230Var.h.f);
        }
        return j;
    }

    @Override // defpackage.t230
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((t230) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final w86 m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            w86 w86Var = ((t230) arrayList.get(i)).b;
            if (w86Var.i0 != 8) {
                return w86Var;
            }
            i++;
        }
    }

    public final w86 n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w86 w86Var = ((t230) arrayList.get(size)).b;
            if (w86Var.i0 != 8) {
                return w86Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        for (t230 t230Var : this.k) {
            sb.append("<");
            sb.append(t230Var);
            sb.append("> ");
        }
        return sb.toString();
    }
}
