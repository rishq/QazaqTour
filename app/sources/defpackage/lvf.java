package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lvf implements uqk, cwf {
    public final in8 b;
    public final mn8 c;
    public final kx50 d;
    public final nl8 e;
    public final nt9 f;
    public final kt9 g;
    public final pv5 h;
    public final kt9 i;
    public final mq50 j;
    public final IdentityHashMap k;
    public final qvy l;
    public final vs5 m;
    public final boolean n;
    public final boolean o;
    public final tiq p;
    public final kvf q = new kvf(this);
    public tqk r;
    public int s;
    public hbz t;
    public jwf[] u;
    public jwf[] v;
    public int w;
    public nl5 x;
    public final long y;

    /* JADX WARN: Multi-variable type inference failed */
    public lvf(in8 in8Var, mn8 mn8Var, kx50 kx50Var, nl8 nl8Var, nt9 nt9Var, kt9 kt9Var, pv5 pv5Var, kt9 kt9Var2, mq50 mq50Var, vs5 vs5Var, boolean z, int i, tiq tiqVar) {
        this.b = in8Var;
        this.c = mn8Var;
        this.d = kx50Var;
        this.e = nl8Var;
        this.f = nt9Var;
        this.g = kt9Var;
        this.h = pv5Var;
        this.i = kt9Var2;
        this.j = mq50Var;
        this.m = vs5Var;
        this.n = z;
        this.o = i;
        this.p = tiqVar;
        vs5Var.getClass();
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        this.x = new nl5(cqsVar, cqsVar);
        this.k = new IdentityHashMap();
        this.l = new qvy((byte) 0);
        this.u = new jwf[0];
        this.v = new jwf[0];
        this.y = Long.MIN_VALUE;
    }

    public static a m(a aVar, a aVar2, boolean z) {
        f2l f2lVar;
        int i;
        String str;
        String str2;
        sfg sfgVar;
        int i2;
        int i3;
        String str3;
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        if (aVar2 != null) {
            str2 = aVar2.l;
            f2lVar = aVar2.m;
            i2 = aVar2.J;
            i = aVar2.e;
            i3 = aVar2.f;
            str = aVar2.d;
            str3 = aVar2.b;
            sfgVar = aVar2.c;
        } else {
            String strV = va20.v(1, aVar.l);
            f2lVar = aVar.m;
            if (z) {
                i2 = aVar.J;
                i = aVar.e;
                i3 = aVar.f;
                str = aVar.d;
                str3 = aVar.b;
                str2 = strV;
                sfgVar = aVar.c;
            } else {
                i = 0;
                str = null;
                str2 = strV;
                sfgVar = cqsVar;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String strD = b4l.d(str2);
        int i4 = z ? aVar.i : -1;
        int i5 = z ? aVar.j : -1;
        nud nudVar = new nud();
        nudVar.a = aVar.a;
        nudVar.b = str3;
        nudVar.c = sfg.u(sfgVar);
        nudVar.n = b4l.n(aVar.o);
        nudVar.o = b4l.n(strD);
        nudVar.k = str2;
        nudVar.l = f2lVar;
        nudVar.i = i4;
        nudVar.j = i5;
        nudVar.I = i2;
        nudVar.e = i;
        nudVar.f = i3;
        nudVar.d = str;
        return new a(nudVar);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:128:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:160:0x032c  */
    /* JADX WARN: Code duplicated, block: B:199:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3, types: [int] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // defpackage.uqk
    public final long a(x2b[] x2bVarArr, boolean[] zArr, rgu[] rguVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        Object[] objArr;
        int[] iArr;
        boolean z;
        gvf gvfVar;
        int i;
        int i2;
        Object[] objArr2;
        int i3;
        int[] iArr2;
        jwf[] jwfVarArr;
        jwf jwfVar;
        boolean z2;
        boolean z3;
        Object[] objArr3;
        int i4;
        int i5;
        Object[] objArr4;
        Object[] objArr5;
        int i6;
        ?? r30;
        int[] iArr3 = new int[x2bVarArr.length];
        int[] iArr4 = new int[x2bVarArr.length];
        int i7 = 0;
        while (true) {
            int length = x2bVarArr.length;
            identityHashMap = this.k;
            if (i7 >= length) {
                break;
            }
            rgu rguVar = rguVarArr[i7];
            iArr3[i7] = rguVar == null ? -1 : ((Integer) identityHashMap.get(rguVar)).intValue();
            iArr4[i7] = -1;
            x2b x2bVar = x2bVarArr[i7];
            if (x2bVar != null) {
                gbz gbzVarN = x2bVar.n();
                int i8 = 0;
                while (true) {
                    jwf[] jwfVarArr2 = this.u;
                    if (i8 >= jwfVarArr2.length) {
                        break;
                    }
                    jwf jwfVar2 = jwfVarArr2[i8];
                    jwfVar2.v();
                    if (jwfVar2.J.b(gbzVarN) != -1) {
                        iArr4[i7] = i8;
                        break;
                    }
                    i8++;
                }
            }
            i7++;
        }
        identityHashMap.clear();
        int length2 = x2bVarArr.length;
        int length3 = x2bVarArr.length;
        rgu[] rguVarArr2 = new rgu[length3];
        int length4 = x2bVarArr.length;
        x2b[] x2bVarArr2 = new x2b[length4];
        boolean z4 = false;
        jwf[] jwfVarArr3 = new jwf[this.u.length];
        int i9 = length3;
        int i10 = 0;
        int i11 = 0;
        boolean z5 = false;
        Object[] objArr6 = new rgu[length2];
        Object[] objArr7 = rguVarArr2;
        while (i10 < this.u.length) {
            int i12 = length2;
            ?? r7 = z4;
            Object[] objArr8 = objArr6;
            while (true) {
                objArr = objArr8;
                if (r7 >= x2bVarArr.length) {
                    break;
                }
                objArr7[r7] = iArr3[r7] == i10 ? rguVarArr[r7] : null;
                x2bVarArr2[r7] = iArr4[r7] == i10 ? x2bVarArr[r7] : null;
                objArr8 = objArr;
                r7++;
            }
            jwf jwfVar3 = this.u[i10];
            mq50 mq50Var = jwfVar3.k;
            int i13 = i10;
            gvf gvfVar2 = jwfVar3.e;
            ewf[] ewfVarArr = gvfVar2.e;
            mn8 mn8Var = gvfVar2.g;
            ArrayList arrayList = jwfVar3.o;
            jwfVar3.v();
            int i14 = jwfVar3.F;
            Object[] objArr9 = objArr7;
            ?? r8 = z4;
            while (r8 < length4) {
                fwf fwfVar = (fwf) objArr9[r8];
                if (fwfVar == null || (x2bVarArr2[r8] != null && zArr[r8])) {
                    r30 = r8;
                } else {
                    r30 = r8;
                    jwfVar3.F--;
                    if (fwfVar.c != -1) {
                        jwf jwfVar4 = fwfVar.b;
                        int i15 = fwfVar.a;
                        jwfVar4.v();
                        jwfVar4.L.getClass();
                        int i16 = jwfVar4.L[i15];
                        if (i16 >= 0) {
                            ln1.F(jwfVar4.O[i16]);
                            jwfVar4.O[i16] = z4;
                        }
                        fwfVar.c = -1;
                    }
                    objArr9[r30 == true ? 1 : 0] = null;
                }
                x2bVarArr2 = x2bVarArr2;
                r8 = r30 + 1;
            }
            x2b[] x2bVarArr3 = x2bVarArr2;
            boolean z6 = true;
            if (z5) {
                iArr = iArr3;
                z = true;
            } else {
                if (jwfVar3.T) {
                    if (i14 != 0) {
                        iArr = iArr3;
                    }
                    iArr = iArr3;
                    z = true;
                } else {
                    iArr = iArr3;
                    if (j != jwfVar3.Q) {
                        z = true;
                    }
                }
                z = z4;
            }
            x2b x2bVar2 = gvfVar2.s;
            boolean z7 = z;
            x2b x2bVar3 = x2bVar2;
            ?? r9 = z4;
            while (r9 < length4) {
                ?? r31 = r9;
                x2b x2bVar4 = x2bVarArr3[r31 == true ? 1 : 0];
                if (x2bVar4 == null) {
                    i6 = length4;
                } else {
                    i6 = length4;
                    boolean z8 = z7;
                    int iB = jwfVar3.J.b(x2bVar4.n());
                    if (iB == jwfVar3.M) {
                        Uri uriB = ewfVarArr[gvfVar2.s.q()].b();
                        ln8 ln8Var = (ln8) mn8Var.e.get(uriB);
                        if (ln8Var != null) {
                            HashMap map = ln8Var.b;
                            ln1.F(map.containsKey(uriB));
                            kn8 kn8Var = (kn8) map.get(uriB);
                            kn8Var.getClass();
                            kn8Var.m = z4;
                        }
                        gvfVar2.s = x2bVar4;
                        x2bVar3 = x2bVar4;
                    }
                    if (objArr9[r31 == true ? 1 : 0] == null) {
                        jwfVar3.F++;
                        fwf fwfVar2 = new fwf(jwfVar3, iB);
                        objArr9[r31 == true ? 1 : 0] = fwfVar2;
                        zArr2[r31 == true ? 1 : 0] = z6;
                        if (jwfVar3.L != null) {
                            fwfVar2.f();
                            int i17 = jwfVar3.L[iB];
                            if (z8 || i17 < 0) {
                                z7 = z8;
                            } else {
                                iwf iwfVar = jwfVar3.w[i17];
                                z7 = (iwfVar.o() == 0 || iwfVar.z(j, z6)) ? false : true;
                            }
                        } else {
                            z7 = z8;
                        }
                    } else {
                        z7 = z8;
                    }
                }
                length4 = i6;
                z4 = false;
                z6 = true;
                r9 = (r31 == true ? 1 : 0) + 1;
            }
            int i18 = length4;
            boolean z9 = z7;
            if (jwfVar3.F == 0) {
                Uri uriB2 = ewfVarArr[gvfVar2.s.q()].b();
                ln8 ln8Var2 = (ln8) mn8Var.e.get(uriB2);
                if (ln8Var2 != null) {
                    HashMap map2 = ln8Var2.b;
                    ln1.F(map2.containsKey(uriB2));
                    kn8 kn8Var2 = (kn8) map2.get(uriB2);
                    kn8Var2.getClass();
                    kn8Var2.m = false;
                }
                gvfVar2.o = null;
                jwfVar3.H = null;
                jwfVar3.S = true;
                arrayList.clear();
                if (mq50Var.v()) {
                    if (jwfVar3.D) {
                        for (iwf iwfVar2 : jwfVar3.w) {
                            iwfVar2.j();
                        }
                    }
                    mq50Var.a();
                } else {
                    jwfVar3.J();
                }
                gvfVar = gvfVar2;
                i4 = i9;
                i2 = i12;
                objArr3 = objArr;
                i3 = i13;
                z3 = z9;
                iArr2 = iArr4;
                jwfVarArr = jwfVarArr3;
                jwfVar = jwfVar3;
            } else {
                boolean z10 = true;
                if (arrayList.isEmpty() || Objects.equals(x2bVar3, x2bVar2)) {
                    gvfVar = gvfVar2;
                    i = i9;
                    i2 = i12;
                    objArr2 = objArr;
                    i3 = i13;
                    iArr2 = iArr4;
                    jwfVarArr = jwfVarArr3;
                    jwfVar = jwfVar3;
                } else {
                    if (jwfVar3.T) {
                        gvfVar = gvfVar2;
                        i = i9;
                        i2 = i12;
                        objArr4 = objArr;
                        i3 = i13;
                        iArr2 = iArr4;
                        jwfVarArr = jwfVarArr3;
                        jwfVar = jwfVar3;
                    } else {
                        long j2 = j < 0 ? -j : 0L;
                        jvf jvfVarB = jwfVar3.B();
                        long j3 = j2;
                        dpk[] dpkVarArrB = gvfVar2.b(jvfVarB, j);
                        gvfVar = gvfVar2;
                        List list = jwfVar3.p;
                        i = i9;
                        i2 = i12;
                        Object[] objArr10 = objArr;
                        i3 = i13;
                        iArr2 = iArr4;
                        jwfVarArr = jwfVarArr3;
                        jwfVar = jwfVar3;
                        x2b x2bVar5 = x2bVar3;
                        x2bVar5.m(j, j3, -9223372036854775807L, list, dpkVarArrB);
                        if (x2bVar5.q() != gvfVar.i.a(jvfVarB.d)) {
                            z10 = true;
                            objArr4 = objArr10;
                        } else {
                            z10 = true;
                            objArr2 = objArr10;
                        }
                    }
                    jwfVar.S = z10;
                    z2 = z10;
                    z3 = z2;
                    objArr3 = objArr4;
                    if (z3) {
                        jwfVar.K(j, z2);
                        i4 = i;
                        i5 = 0;
                        while (i5 < i4) {
                            if (objArr9[i5] != null) {
                                zArr2[i5] = z10;
                            }
                            i5++;
                            z10 = true;
                        }
                    } else {
                        i4 = i;
                    }
                }
                z2 = z5;
                z3 = z9;
                objArr3 = objArr2;
                if (z3) {
                    jwfVar.K(j, z2);
                    i4 = i;
                    i5 = 0;
                    while (i5 < i4) {
                        if (objArr9[i5] != null) {
                            zArr2[i5] = z10;
                        }
                        i5++;
                        z10 = true;
                    }
                } else {
                    i4 = i;
                }
            }
            ArrayList arrayList2 = jwfVar.t;
            arrayList2.clear();
            for (int i19 = 0; i19 < i4; i19++) {
                Object obj = objArr9[i19];
                if (obj != null) {
                    arrayList2.add((fwf) obj);
                }
            }
            jwfVar.T = true;
            int i20 = 0;
            boolean z11 = false;
            Object[] objArr11 = objArr3;
            while (i20 < x2bVarArr.length) {
                Object obj2 = objArr9[i20];
                int i21 = i3;
                if (iArr2[i20] == i21) {
                    obj2.getClass();
                    objArr5 = objArr11;
                    objArr5[i20] = obj2;
                    identityHashMap.put(obj2, Integer.valueOf(i21));
                    z11 = true;
                } else {
                    objArr5 = objArr11;
                    if (iArr[i20] == i21) {
                        ln1.F(obj2 == null);
                    }
                }
                i20++;
                objArr11 = objArr5;
                i3 = i21;
            }
            Object[] objArr12 = objArr11;
            int i22 = i3;
            int i23 = i11;
            if (z11) {
                jwfVarArr[i23] = jwfVar;
                i11 = i23 + 1;
                if (i23 == 0) {
                    gvfVar.m = true;
                    if (z3) {
                        ((SparseArray) this.l.c).clear();
                        z5 = true;
                    } else {
                        jwf[] jwfVarArr4 = this.v;
                        if (jwfVarArr4.length == 0 || jwfVar != jwfVarArr4[0]) {
                            ((SparseArray) this.l.c).clear();
                            z5 = true;
                        }
                    }
                } else {
                    gvfVar.m = i22 < this.w;
                }
            }
            i10 = i22 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            jwfVarArr3 = jwfVarArr;
            objArr7 = objArr9;
            x2bVarArr2 = x2bVarArr3;
            length2 = i2;
            z4 = false;
            i9 = i4;
            objArr6 = objArr12;
            length4 = i18;
        }
        boolean z12 = z4;
        System.arraycopy(objArr6, z12 ? 1 : 0, rguVarArr, z12 ? 1 : 0, length2);
        jwf[] jwfVarArr5 = (jwf[]) va20.S(i11, jwfVarArr3);
        this.v = jwfVarArr5;
        cqs cqsVarV = sfg.v(jwfVarArr5);
        AbstractList abstractListS0 = cn1.s0(cqsVarV, new s4f((byte) 22));
        this.m.getClass();
        this.x = new nl5(cqsVarV, abstractListS0);
        return j;
    }

    @Override // defpackage.cwf
    public final boolean b(Uri uri, kz2 kz2Var, boolean z) {
        int i;
        boolean z2;
        boolean zA;
        wzi wziVarF;
        int iL;
        jwf[] jwfVarArr = this.u;
        int length = jwfVarArr.length;
        int i2 = 0;
        boolean z3 = false;
        while (i2 < length) {
            jwf jwfVar = jwfVarArr[i2];
            gvf gvfVar = jwfVar.e;
            ewf[] ewfVarArr = gvfVar.e;
            HashMap map = gvfVar.g.e;
            int length2 = ewfVarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 < length2) {
                    ewf ewfVar = ewfVarArr[i3];
                    ln8 ln8Var = (ln8) map.get(uri);
                    if (ewfVar.equals(ln8Var != null ? ln8Var.a : null)) {
                        if (z) {
                            wziVarF = null;
                        } else {
                            vzi vziVarA = gvfVar.a(uri);
                            jwfVar.j.getClass();
                            wziVarF = pv5.f(vziVarA, kz2Var);
                        }
                        gvfVar.p = uri;
                        if (wziVarF != null) {
                            byte b = wziVarF.a;
                            ivf ivfVar = gvfVar.h;
                            if (ivfVar == null || !ivfVar.c) {
                                ivfVar = null;
                            }
                            i = i2;
                            boolean z4 = false;
                            long j = wziVarF.b;
                            if (b == 1) {
                                z2 = false;
                                if (ivfVar != null) {
                                    gvfVar.s.c();
                                    zA = ivfVar.a(j);
                                } else {
                                    ln8 ln8Var2 = (ln8) map.get(uri);
                                    if (ln8Var2 != null) {
                                        zA = ln8Var2.a(uri, j, null);
                                    }
                                }
                            } else {
                                if (b != 2) {
                                    k530.f(fbu.f(b, "Invalid fallback selection type: "));
                                    return false;
                                }
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= ewfVarArr.length) {
                                        z2 = z4;
                                        i4 = -1;
                                        break;
                                    }
                                    ewf ewfVar2 = ewfVarArr[i4];
                                    z2 = z4;
                                    ln8 ln8Var3 = (ln8) map.get(uri);
                                    if (ewfVar2.equals(ln8Var3 != null ? ln8Var3.a : null)) {
                                        break;
                                    }
                                    i4++;
                                    z4 = z2;
                                }
                                if (i4 != -1 && (iL = gvfVar.s.l(i4)) != -1 && gvfVar.s.h(iL, j)) {
                                    ln8 ln8Var4 = (ln8) map.get(uri);
                                    if (ln8Var4 != null ? ln8Var4.a(uri, j, null) : z2) {
                                        zA = true;
                                    }
                                }
                            }
                            z3 |= zA;
                            i2 = i + 1;
                        }
                        zA = z2;
                        z3 |= zA;
                        i2 = i + 1;
                    } else {
                        i3++;
                    }
                }
                i = i2;
                z2 = false;
                zA = z2;
                z3 |= zA;
                i2 = i + 1;
            }
        }
        this.r.b(this);
        return z3;
    }

    @Override // defpackage.rlv
    public final long c() {
        return this.x.c();
    }

    @Override // defpackage.uqk
    public final long d(long j, wav wavVar) {
        for (jwf jwfVar : this.v) {
            if (jwfVar.B == 2) {
                gvf gvfVar = jwfVar.e;
                mn8 mn8Var = gvfVar.g;
                int iB = gvfVar.s.b();
                ewf[] ewfVarArr = gvfVar.e;
                uvf uvfVarC = (iB >= ewfVarArr.length || iB == -1) ? null : mn8Var.c(true, ewfVarArr[gvfVar.s.q()].b());
                if (uvfVarC == null) {
                    break;
                }
                sfg sfgVar = uvfVarC.r;
                if (sfgVar.isEmpty()) {
                    break;
                }
                long j2 = uvfVarC.h - mn8Var.w;
                long j3 = j - j2;
                int iD = va20.d(sfgVar, Long.valueOf(j3), true);
                long j4 = ((rvf) sfgVar.get(iD)).f;
                return wavVar.a(j3, j4, (!uvfVarC.c || iD == sfgVar.size() - 1) ? j4 : ((rvf) sfgVar.get(iD + 1)).f) + j2;
            }
        }
        return j;
    }

    @Override // defpackage.uqk
    public final long e(long j) {
        jwf[] jwfVarArr = this.v;
        if (jwfVarArr.length > 0) {
            boolean zK = jwfVarArr[0].K(j, false);
            int i = 1;
            while (true) {
                jwf[] jwfVarArr2 = this.v;
                if (i >= jwfVarArr2.length) {
                    break;
                }
                jwfVarArr2[i].K(j, zK);
                i++;
            }
            if (zK) {
                ((SparseArray) this.l.c).clear();
            }
        }
        return j;
    }

    @Override // defpackage.rlv
    public final boolean f() {
        return this.x.f();
    }

    @Override // defpackage.cwf
    public final void g() {
        for (jwf jwfVar : this.u) {
            mq50 mq50Var = jwfVar.k;
            gvf gvfVar = jwfVar.e;
            ArrayList arrayList = jwfVar.o;
            if (!arrayList.isEmpty()) {
                jvf jvfVar = (jvf) si3.C(arrayList);
                int iC = gvfVar.c(jvfVar);
                int i = jvfVar.o;
                if (iC == 1) {
                    if (!jvfVar.f()) {
                        ln1.F(i != -1);
                        uvf uvfVarC = gvfVar.g.c(false, jvfVar.m);
                        uvfVarC.getClass();
                        sfg sfgVar = uvfVarC.r;
                        int i2 = (int) (jvfVar.j - uvfVarC.k);
                        jvfVar.K = i2 < 0 ? 0L : ((pvf) (i2 < sfgVar.size() ? ((rvf) sfgVar.get(i2)).n : uvfVarC.s).get(i)).d;
                    }
                } else if (iC == 0) {
                    jwfVar.s.post(new om8(jwfVar, jvfVar, (byte) 24));
                } else if (iC == 2 && !jwfVar.U && mq50Var.v()) {
                    mq50Var.a();
                }
            }
        }
        this.r.b(this);
    }

    @Override // defpackage.uqk
    public final long h() {
        return -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0053  */
    public final jwf i(String str, int i, ewf[] ewfVarArr, a[] aVarArr, a aVar, List list, Map map, long j) {
        boolean z;
        jwf jwfVar = new jwf(str, i, this.q, new gvf(this.b, this.c, ewfVarArr, aVarArr, this.d, this.e, this.l, list, this.p), map, this.j, j, aVar, this.f, this.g, this.h, this.i, this.o ? 1 : 0, null);
        boolean z2 = jwfVar.U;
        long j2 = this.y;
        if (z2) {
            long j3 = jwfVar.V;
            if (j3 == Long.MIN_VALUE || (j2 != Long.MIN_VALUE && j2 <= j3)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        jwfVar.V = j2;
        if (jwfVar.D) {
            for (iwf iwfVar : jwfVar.w) {
                iwfVar.A(j2);
            }
        }
        if (z) {
            jwfVar.U = false;
            jwfVar.d.b(jwfVar);
        }
        return jwfVar;
    }

    @Override // defpackage.uqk
    public final void k() throws IOException {
        for (jwf jwfVar : this.u) {
            jwfVar.G();
            if (jwfVar.U && !jwfVar.E) {
                throw ParserException.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // defpackage.uqk
    public final void l(long j) {
        for (jwf jwfVar : this.v) {
            if (jwfVar.D && !jwfVar.D()) {
                int length = jwfVar.w.length;
                for (int i = 0; i < length; i++) {
                    jwfVar.w[i].i(j, jwfVar.O[i]);
                }
            }
        }
    }

    @Override // defpackage.uqk
    public final void n(tqk tqkVar, long j) {
        String str;
        in8 in8Var;
        boolean z;
        Map map;
        jwf[] jwfVarArr;
        int i;
        ArrayList arrayList;
        Map map2;
        sfg sfgVar;
        ArrayList arrayList2;
        int i2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.r = tqkVar;
        mn8 mn8Var = this.c;
        mn8Var.f.add(this);
        yvf yvfVar = mn8Var.l;
        yvfVar.getClass();
        Map map3 = Collections.EMPTY_MAP;
        sfg sfgVarD = mn8Var.d(0);
        sfgVarD.getClass();
        sfg sfgVarD2 = mn8Var.d(2);
        sfgVarD2.getClass();
        sfg sfgVarD3 = mn8Var.d(3);
        sfgVarD3.getClass();
        boolean zIsEmpty = sfgVarD.isEmpty();
        this.s = 0;
        ArrayList arrayList3 = new ArrayList();
        in8 in8Var2 = this.b;
        boolean z4 = this.n;
        if (zIsEmpty) {
            str = "ID3";
            in8Var = in8Var2;
            z = z4;
            map = map3;
        } else {
            a aVar = yvfVar.h;
            List list2 = yvfVar.i;
            int size = sfgVarD.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < sfgVarD.size(); i6++) {
                a aVar2 = ((ewf) sfgVarD.get(i6)).a.a;
                int i7 = aVar2.x;
                String str2 = aVar2.l;
                if (i7 > 0 || va20.v(2, str2) != null) {
                    int i8 = i5;
                    iArr[i6] = 2;
                    i4++;
                    i5 = i8;
                } else if (va20.v(1, str2) != null) {
                    iArr[i6] = 1;
                    i5++;
                } else {
                    iArr[i6] = -1;
                }
            }
            int i9 = i5;
            if (i4 > 0) {
                z3 = false;
                i3 = i4;
                z2 = true;
            } else if (i9 < size) {
                int i10 = size - i9;
                z2 = false;
                i3 = i10;
                z3 = true;
            } else {
                z2 = false;
                z3 = false;
                i3 = size;
            }
            ewf[] ewfVarArr = new ewf[i3];
            a[] aVarArr = new a[i3];
            int i11 = 0;
            boolean z5 = z2;
            int i12 = 0;
            while (i12 < sfgVarD.size()) {
                if (z5) {
                    list = list2;
                    if (iArr[i12] == 2) {
                    }
                    i12++;
                    list2 = list;
                } else {
                    list = list2;
                }
                if (!z3 || iArr[i12] != 1) {
                    ewf ewfVar = (ewf) sfgVarD.get(i12);
                    ewfVarArr[i11] = ewfVar;
                    aVarArr[i11] = ewfVar.a.a;
                    i11++;
                }
                i12++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = aVarArr[0].l;
            int iU = va20.u(2, str3);
            int i13 = 1;
            int iU2 = va20.u(1, str3);
            boolean z6 = (iU2 == 1 || (iU2 == 0 && sfgVarD2.isEmpty())) && iU <= 1 && iU2 + iU > 0;
            if (z5 || iU2 <= 0) {
                i13 = 0;
            }
            in8Var = in8Var2;
            z = z4;
            jwf jwfVarI = i("main", i13, ewfVarArr, aVarArr, aVar, list3, map3, j);
            arrayList3.add(jwfVarI);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (iU > 0) {
                    a[] aVarArr2 = new a[i3];
                    int i14 = 0;
                    while (i14 < i3) {
                        a aVar3 = aVarArr[i14];
                        a[] aVarArr3 = aVarArr;
                        Map map4 = map3;
                        String strV = va20.v(2, aVar3.l);
                        String strD = b4l.d(strV);
                        nud nudVar = new nud();
                        int i15 = i14;
                        nudVar.a = aVar3.a;
                        nudVar.b = aVar3.b;
                        nudVar.c = sfg.u(aVar3.c);
                        nudVar.n = b4l.n(aVar3.o);
                        nudVar.o = b4l.n(strD);
                        nudVar.k = strV;
                        nudVar.l = aVar3.m;
                        nudVar.i = aVar3.i;
                        nudVar.j = aVar3.j;
                        nudVar.v = aVar3.w;
                        nudVar.w = aVar3.x;
                        nudVar.a(aVar3.B);
                        nudVar.e = aVar3.e;
                        nudVar.f = aVar3.f;
                        nudVar.G = aVar3.H;
                        aVarArr2[i15] = new a(nudVar);
                        i14 = i15 + 1;
                        aVarArr = aVarArr3;
                        map3 = map4;
                    }
                    a[] aVarArr4 = aVarArr;
                    map = map3;
                    arrayList4.add(new gbz("main", aVarArr2));
                    if (iU2 > 0 && (aVar != null || sfgVarD2.isEmpty())) {
                        nud nudVarA = m(aVarArr4[0], aVar, false).a();
                        nudVarA.m = "main";
                        arrayList4.add(new gbz("main:audio", new a(nudVarA)));
                    }
                    if (list3 != null) {
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            String strF = fbu.f(i16, "main:cc:");
                            nud nudVarA2 = in8Var.e((a) list3.get(i16)).a();
                            nudVarA2.m = "main";
                            arrayList4.add(new gbz(strF, new a(nudVarA2)));
                        }
                    }
                } else {
                    map = map3;
                    a[] aVarArr5 = new a[i3];
                    for (int i17 = 0; i17 < i3; i17++) {
                        aVarArr5[i17] = m(aVarArr[i17], aVar, true);
                    }
                    arrayList4.add(new gbz("main", aVarArr5));
                }
                nud nudVar2 = new nud();
                str = "ID3";
                nudVar2.a = str;
                nudVar2.o = b4l.n("application/id3");
                nudVar2.m = "main";
                gbz gbzVar = new gbz("main:id3", new a(nudVar2));
                arrayList4.add(gbzVar);
                jwfVarI.H((gbz[]) arrayList4.toArray(new gbz[0]), arrayList4.indexOf(gbzVar));
            } else {
                map = map3;
                str = "ID3";
            }
        }
        ArrayList arrayList5 = new ArrayList(sfgVarD2.size());
        ArrayList arrayList6 = new ArrayList(sfgVarD2.size());
        HashSet hashSet2 = new HashSet();
        int i18 = 0;
        while (i18 < sfgVarD2.size()) {
            String str4 = ((ewf) sfgVarD2.get(i18)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i19 = 0; i19 < sfgVarD2.size(); i19++) {
                    if (str4.equals(((ewf) sfgVarD2.get(i19)).a.c)) {
                        ewf ewfVar2 = (ewf) sfgVarD2.get(i19);
                        a aVar4 = ewfVar2.a.a;
                        arrayList5.add(ewfVar2);
                        arrayList6.add(aVar4);
                        z7 &= va20.u(1, aVar4.l) == 1;
                    }
                }
                String strConcat = "audio:".concat(str4);
                String str5 = va20.a;
                sfg sfgVar2 = sfgVarD2;
                arrayList = arrayList6;
                map2 = map;
                sfgVar = sfgVar2;
                arrayList2 = arrayList5;
                i2 = i18;
                hashSet = hashSet2;
                jwf jwfVarI2 = i(strConcat, 1, (ewf[]) arrayList5.toArray(new ewf[0]), (a[]) arrayList6.toArray(new a[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(jwfVarI2);
                if (z && z7) {
                    String strConcat2 = strConcat.concat(":id3");
                    nud nudVar3 = new nud();
                    nudVar3.a = str;
                    nudVar3.o = b4l.n("application/id3");
                    nudVar3.m = strConcat;
                    jwfVarI2.H(new gbz[]{new gbz(strConcat, (a[]) arrayList.toArray(new a[0])), new gbz(strConcat2, new a(nudVar3))}, 1);
                }
            } else {
                arrayList2 = arrayList5;
                hashSet = hashSet2;
                i2 = i18;
                map2 = map;
                sfgVar = sfgVarD2;
                arrayList = arrayList6;
            }
            i18 = i2 + 1;
            arrayList6 = arrayList;
            arrayList5 = arrayList2;
            sfgVarD2 = sfgVar;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map5 = map;
        this.w = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(sfgVarD3.size());
        ArrayList arrayList8 = new ArrayList(sfgVarD3.size());
        HashSet hashSet3 = new HashSet();
        int i20 = 0;
        while (i20 < sfgVarD3.size()) {
            String str6 = ((ewf) sfgVarD3.get(i20)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i21 = 0; i21 < sfgVarD3.size(); i21++) {
                    if (str6.equals(((ewf) sfgVarD3.get(i21)).a.c)) {
                        ewf ewfVar3 = (ewf) sfgVarD3.get(i21);
                        arrayList7.add(ewfVar3);
                        arrayList8.add(ewfVar3.a.a);
                    }
                }
                String strConcat3 = "subtitle:".concat(str6);
                a[] aVarArr6 = (a[]) arrayList8.toArray(new a[0]);
                String str7 = va20.a;
                ewf[] ewfVarArr2 = (ewf[]) arrayList7.toArray(new ewf[0]);
                ofg ofgVar = sfg.c;
                i = i20;
                jwf jwfVarI3 = i(strConcat3, 3, ewfVarArr2, aVarArr6, null, cqs.f, map5, j);
                arrayList3.add(jwfVarI3);
                int length = aVarArr6.length;
                a[] aVarArr7 = new a[length];
                for (int i22 = 0; i22 < length; i22++) {
                    aVarArr7[i22] = in8Var.e(aVarArr6[i22]);
                }
                jwfVarI3.H(new gbz[]{new gbz(strConcat3, aVarArr7)}, new int[0]);
            } else {
                i = i20;
            }
            i20 = i + 1;
        }
        jwf[] jwfVarArr2 = (jwf[]) arrayList3.toArray(new jwf[0]);
        this.u = jwfVarArr2;
        this.s = jwfVarArr2.length;
        int i23 = 0;
        while (true) {
            int i24 = this.w;
            jwfVarArr = this.u;
            if (i23 >= i24) {
                break;
            }
            jwfVarArr[i23].e.m = true;
            i23++;
        }
        for (jwf jwfVar : jwfVarArr) {
            if (!jwfVar.E) {
                l2j l2jVar = new l2j();
                l2jVar.a = jwfVar.Q;
                jwfVar.q(new m2j(l2jVar));
            }
        }
        this.v = this.u;
    }

    @Override // defpackage.uqk
    public final hbz o() {
        hbz hbzVar = this.t;
        hbzVar.getClass();
        return hbzVar;
    }

    @Override // defpackage.rlv
    public final boolean q(m2j m2jVar) {
        if (this.t != null) {
            return this.x.q(m2jVar);
        }
        for (jwf jwfVar : this.u) {
            if (!jwfVar.E) {
                l2j l2jVar = new l2j();
                l2jVar.a = jwfVar.Q;
                jwfVar.q(new m2j(l2jVar));
            }
        }
        return false;
    }

    @Override // defpackage.rlv
    public final long r() {
        return this.x.r();
    }

    @Override // defpackage.rlv
    public final void t(long j) {
        this.x.t(j);
    }
}
