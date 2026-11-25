package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kjq extends avy {
    public static final /* synthetic */ int k = 0;
    public final int b;
    public final daw c;
    public final int d;
    public final int e;
    public final int[] f;
    public final int[] g;
    public final avy[] h;
    public final Object[] i;
    public final HashMap j;

    public kjq(avy[] avyVarArr, Object[] objArr, daw dawVar) {
        this.c = dawVar;
        this.b = dawVar.b.length;
        int length = avyVarArr.length;
        this.h = avyVarArr;
        this.f = new int[length];
        this.g = new int[length];
        this.i = objArr;
        this.j = new HashMap();
        int length2 = avyVarArr.length;
        int i = 0;
        int iO = 0;
        int iH = 0;
        int i2 = 0;
        while (i < length2) {
            avy avyVar = avyVarArr[i];
            this.h[i2] = avyVar;
            this.g[i2] = iO;
            this.f[i2] = iH;
            iO += avyVar.o();
            iH += this.h[i2].h();
            this.j.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.d = iO;
        this.e = iH;
    }

    @Override // defpackage.avy
    public final int a(boolean z) {
        if (this.b != 0) {
            int iQ = 0;
            if (z) {
                int[] iArr = this.c.b;
                iQ = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                avy[] avyVarArr = this.h;
                if (!avyVarArr[iQ].p()) {
                    return avyVarArr[iQ].a(z) + this.g[iQ];
                }
                iQ = q(iQ, z);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // defpackage.avy
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.h[iIntValue].b(obj3)) != -1) {
                return this.f[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // defpackage.avy
    public final int c(boolean z) {
        int iR;
        int i = this.b;
        if (i != 0) {
            if (z) {
                int[] iArr = this.c.b;
                iR = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iR = i - 1;
            }
            do {
                avy[] avyVarArr = this.h;
                if (!avyVarArr[iR].p()) {
                    return avyVarArr[iR].c(z) + this.g[iR];
                }
                iR = r(iR, z);
            } while (iR != -1);
        }
        return -1;
    }

    @Override // defpackage.avy
    public final int e(int i, int i2, boolean z) {
        int[] iArr = this.g;
        int iE = va20.e(iArr, i + 1, false, false);
        int i3 = iArr[iE];
        avy[] avyVarArr = this.h;
        int iE2 = avyVarArr[iE].e(i - i3, i2 != 2 ? i2 : 0, z);
        if (iE2 != -1) {
            return i3 + iE2;
        }
        int iQ = q(iE, z);
        while (iQ != -1 && avyVarArr[iQ].p()) {
            iQ = q(iQ, z);
        }
        if (iQ != -1) {
            return avyVarArr[iQ].a(z) + iArr[iQ];
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // defpackage.avy
    public final suy f(int i, suy suyVar, boolean z) {
        int[] iArr = this.f;
        int iE = va20.e(iArr, i + 1, false, false);
        int i2 = this.g[iE];
        this.h[iE].f(i - iArr[iE], suyVar, z);
        suyVar.c += i2;
        if (z) {
            Object obj = this.i[iE];
            Object obj2 = suyVar.b;
            obj2.getClass();
            suyVar.b = Pair.create(obj, obj2);
        }
        return suyVar;
    }

    @Override // defpackage.avy
    public final suy g(Object obj, suy suyVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i = this.g[iIntValue];
        this.h[iIntValue].g(obj3, suyVar);
        suyVar.c += i;
        suyVar.b = obj;
        return suyVar;
    }

    @Override // defpackage.avy
    public final int h() {
        return this.e;
    }

    @Override // defpackage.avy
    public final int k(int i, int i2, boolean z) {
        int[] iArr = this.g;
        int iE = va20.e(iArr, i + 1, false, false);
        int i3 = iArr[iE];
        avy[] avyVarArr = this.h;
        int iK = avyVarArr[iE].k(i - i3, i2 != 2 ? i2 : 0, z);
        if (iK != -1) {
            return i3 + iK;
        }
        int iR = r(iE, z);
        while (iR != -1 && avyVarArr[iR].p()) {
            iR = r(iR, z);
        }
        if (iR != -1) {
            return avyVarArr[iR].c(z) + iArr[iR];
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // defpackage.avy
    public final Object l(int i) {
        int[] iArr = this.f;
        int iE = va20.e(iArr, i + 1, false, false);
        return Pair.create(this.i[iE], this.h[iE].l(i - iArr[iE]));
    }

    @Override // defpackage.avy
    public final tuy m(int i, tuy tuyVar, long j) {
        int[] iArr = this.g;
        int iE = va20.e(iArr, i + 1, false, false);
        int i2 = iArr[iE];
        int i3 = this.f[iE];
        this.h[iE].m(i - i2, tuyVar, j);
        Object objCreate = this.i[iE];
        Object obj = tuy.p;
        Object obj2 = tuyVar.a;
        if (obj != obj2) {
            objCreate = Pair.create(objCreate, obj2);
        }
        tuyVar.a = objCreate;
        tuyVar.m += i3;
        tuyVar.n += i3;
        return tuyVar;
    }

    @Override // defpackage.avy
    public final int o() {
        return this.d;
    }

    public final int q(int i, boolean z) {
        if (!z) {
            if (i < this.b - 1) {
                return i + 1;
            }
            return -1;
        }
        daw dawVar = this.c;
        int i2 = dawVar.c[i] + 1;
        int[] iArr = dawVar.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final int r(int i, boolean z) {
        if (!z) {
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }
        daw dawVar = this.c;
        int i2 = dawVar.c[i] - 1;
        if (i2 >= 0) {
            return dawVar.b[i2];
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public kjq(ArrayList arrayList, daw dawVar) {
        avy[] avyVarArr = new avy[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            avyVarArr[i2] = ((frk) it.next()).a();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i] = ((frk) it2.next()).getUid();
            i++;
        }
        this(avyVarArr, objArr, dawVar);
    }
}
