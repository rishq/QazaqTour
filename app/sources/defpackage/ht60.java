package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ht60 extends ci40 {
    public static final /* synthetic */ int k = 0;
    public final int b;
    public final q470 c;
    public final int d;
    public final int e;
    public final int[] f;
    public final int[] g;
    public final ci40[] h;
    public final Object[] i;
    public final HashMap j;

    public ht60(ci40[] ci40VarArr, Object[] objArr, q470 q470Var) {
        this.c = q470Var;
        this.b = q470Var.b.length;
        this.h = ci40VarArr;
        int length = ci40VarArr.length;
        this.f = new int[length];
        this.g = new int[length];
        this.i = objArr;
        this.j = new HashMap();
        int i = 0;
        int iC = 0;
        int iB = 0;
        int i2 = 0;
        while (i < ci40VarArr.length) {
            ci40 ci40Var = ci40VarArr[i];
            this.h[i2] = ci40Var;
            this.g[i2] = iC;
            this.f[i2] = iB;
            iC += ci40Var.c();
            iB += this.h[i2].b();
            this.j.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.d = iC;
        this.e = iB;
    }

    @Override // defpackage.ci40
    public final int a(Object obj) {
        int iA;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iA = this.h[iIntValue].a(obj3)) != -1) {
                return this.f[iIntValue] + iA;
            }
        }
        return -1;
    }

    @Override // defpackage.ci40
    public final int b() {
        return this.e;
    }

    @Override // defpackage.ci40
    public final int c() {
        return this.d;
    }

    @Override // defpackage.ci40
    public final tg40 d(int i, tg40 tg40Var, boolean z) {
        int[] iArr = this.f;
        int iJ = vi50.j(iArr, i + 1, false, false);
        int i2 = this.g[iJ];
        this.h[iJ].d(i - iArr[iJ], tg40Var, z);
        tg40Var.c += i2;
        if (z) {
            Object obj = this.i[iJ];
            Object obj2 = tg40Var.b;
            obj2.getClass();
            tg40Var.b = Pair.create(obj, obj2);
        }
        return tg40Var;
    }

    @Override // defpackage.ci40
    public final nh40 e(int i, nh40 nh40Var, long j) {
        int[] iArr = this.g;
        int iJ = vi50.j(iArr, i + 1, false, false);
        int i2 = iArr[iJ];
        int i3 = this.f[iJ];
        this.h[iJ].e(i - i2, nh40Var, j);
        Object objCreate = this.i[iJ];
        Object obj = nh40.m;
        Object obj2 = nh40Var.a;
        if (obj != obj2) {
            objCreate = Pair.create(objCreate, obj2);
        }
        nh40Var.a = objCreate;
        nh40Var.k += i3;
        nh40Var.l += i3;
        return nh40Var;
    }

    @Override // defpackage.ci40
    public final Object f(int i) {
        int[] iArr = this.f;
        int iJ = vi50.j(iArr, i + 1, false, false);
        return Pair.create(this.i[iJ], this.h[iJ].f(i - iArr[iJ]));
    }

    @Override // defpackage.ci40
    public final int g(boolean z) {
        if (this.b != 0) {
            int iP = 0;
            if (z) {
                int[] iArr = this.c.b;
                iP = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                ci40[] ci40VarArr = this.h;
                if (!ci40VarArr[iP].o()) {
                    return ci40VarArr[iP].g(z) + this.g[iP];
                }
                iP = p(iP, z);
            } while (iP != -1);
        }
        return -1;
    }

    @Override // defpackage.ci40
    public final int h(boolean z) {
        int iQ;
        int i = this.b;
        if (i != 0) {
            if (z) {
                int[] iArr = this.c.b;
                int length = iArr.length;
                iQ = length > 0 ? iArr[length - 1] : -1;
            } else {
                iQ = i - 1;
            }
            do {
                ci40[] ci40VarArr = this.h;
                if (!ci40VarArr[iQ].o()) {
                    return ci40VarArr[iQ].h(z) + this.g[iQ];
                }
                iQ = q(iQ, z);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // defpackage.ci40
    public final int j(int i, int i2, boolean z) {
        int[] iArr = this.g;
        int iJ = vi50.j(iArr, i + 1, false, false);
        int i3 = iArr[iJ];
        ci40[] ci40VarArr = this.h;
        int iJ2 = ci40VarArr[iJ].j(i - i3, i2 != 2 ? i2 : 0, z);
        if (iJ2 != -1) {
            return i3 + iJ2;
        }
        int iP = p(iJ, z);
        while (iP != -1 && ci40VarArr[iP].o()) {
            iP = p(iP, z);
        }
        if (iP != -1) {
            return ci40VarArr[iP].g(z) + iArr[iP];
        }
        if (i2 == 2) {
            return g(z);
        }
        return -1;
    }

    @Override // defpackage.ci40
    public final int k(int i) {
        int[] iArr = this.g;
        int iJ = vi50.j(iArr, i + 1, false, false);
        int i2 = iArr[iJ];
        ci40[] ci40VarArr = this.h;
        int iK = ci40VarArr[iJ].k(i - i2);
        if (iK != -1) {
            return i2 + iK;
        }
        int iQ = q(iJ, false);
        while (iQ != -1 && ci40VarArr[iQ].o()) {
            iQ = q(iQ, false);
        }
        if (iQ == -1) {
            return -1;
        }
        return ci40VarArr[iQ].h(false) + iArr[iQ];
    }

    @Override // defpackage.ci40
    public final tg40 n(Object obj, tg40 tg40Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i = this.g[iIntValue];
        this.h[iIntValue].n(obj3, tg40Var);
        tg40Var.c += i;
        tg40Var.b = obj;
        return tg40Var;
    }

    public final int p(int i, boolean z) {
        if (!z) {
            if (i >= this.b - 1) {
                return -1;
            }
            return i + 1;
        }
        q470 q470Var = this.c;
        int i2 = q470Var.c[i] + 1;
        int[] iArr = q470Var.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final int q(int i, boolean z) {
        if (!z) {
            if (i <= 0) {
                return -1;
            }
            return i - 1;
        }
        q470 q470Var = this.c;
        int i2 = q470Var.c[i] - 1;
        if (i2 >= 0) {
            return q470Var.b[i2];
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ht60(ArrayList arrayList, q470 q470Var) {
        ci40[] ci40VarArr = new ci40[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            ci40VarArr[i2] = ((ps60) it.next()).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i] = ((ps60) it2.next()).g();
            i++;
        }
        this(ci40VarArr, objArr, q470Var);
    }
}
