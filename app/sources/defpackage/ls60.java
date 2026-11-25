package defpackage;

import android.os.Looper;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ls60 {
    public final y270 a;
    public final Object b;
    public final o470[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public ns60 g;
    public boolean h;
    public final boolean[] i;
    public final gm60[] j;
    public final z570 k;
    public final ork l;
    public ls60 m;
    public e570 n;
    public zez o;
    public long p;

    public ls60(gm60[] gm60VarArr, long j, z570 z570Var, m670 m670Var, ork orkVar, ns60 ns60Var, zez zezVar) {
        this.j = gm60VarArr;
        this.p = j;
        this.k = z570Var;
        this.l = orkVar;
        z270 z270Var = ns60Var.a;
        Object obj = z270Var.a;
        this.b = obj;
        this.g = ns60Var;
        this.n = e570.d;
        this.o = zezVar;
        this.c = new o470[2];
        this.i = new boolean[2];
        long j2 = ns60Var.b;
        long j3 = ns60Var.d;
        orkVar.getClass();
        int i = ht60.k;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        z270 z270VarA = z270Var.a(pair.second);
        ys60 ys60Var = (ys60) ((HashMap) orkVar.g).get(obj2);
        ys60Var.getClass();
        ((HashSet) orkVar.j).add(ys60Var);
        xs60 xs60Var = (xs60) ((HashMap) orkVar.h).get(ys60Var);
        if (xs60Var != null) {
            xs60Var.a.g(xs60Var.b);
        }
        ys60Var.c.add(z270VarA);
        s270 s270VarB = ys60Var.a.b(z270VarA, m670Var, j2);
        ((IdentityHashMap) orkVar.f).put(s270VarB, ys60Var);
        orkVar.o();
        this.a = j3 != -9223372036854775807L ? new i270(s270VarB, j3) : s270VarB;
    }

    public final long a(zez zezVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        gm60[] gm60VarArr;
        b670[] b670VarArr = (b670[]) zezVar.f;
        int i = 0;
        while (true) {
            int i2 = zezVar.c;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !zezVar.I(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            gm60VarArr = this.j;
            if (i3 >= 2) {
                break;
            }
            gm60VarArr[i3].getClass();
            i3++;
        }
        i();
        this.o = zezVar;
        if (this.m == null) {
            int i4 = 0;
            while (true) {
                zez zezVar2 = this.o;
                if (i4 >= zezVar2.c) {
                    break;
                }
                zezVar2.J(i4);
                b670 b670Var = ((b670[]) this.o.f)[i4];
                i4++;
            }
        }
        y270 y270Var = this.a;
        o470[] o470VarArr = this.c;
        long jB = y270Var.b(b670VarArr, zArr2, o470VarArr, zArr, j);
        for (int i5 = 0; i5 < 2; i5++) {
            gm60VarArr[i5].getClass();
        }
        this.f = false;
        for (int i6 = 0; i6 < 2; i6++) {
            if (o470VarArr[i6] != null) {
                i150.f(zezVar.J(i6));
                gm60VarArr[i6].getClass();
                this.f = true;
            } else {
                i150.f(b670VarArr[i6] == null);
            }
        }
        return jB;
    }

    public final long b() {
        if (!this.e) {
            return this.g.b;
        }
        long jG = this.f ? this.a.g() : Long.MIN_VALUE;
        return jG == Long.MIN_VALUE ? this.g.e : jG;
    }

    public final long c() {
        return this.g.b + this.p;
    }

    public final zez d(ci40 ci40Var) {
        t570 t570Var;
        boolean z;
        String str;
        int i;
        long j;
        g260 g260VarS;
        Pair pairCreate;
        int[] iArr;
        int length;
        g570 g570Var;
        long j2;
        Object obj;
        boolean z2;
        boolean z3;
        g260 g260VarV;
        int i2;
        a670[] a670VarArr;
        a670[] a670VarArr2;
        e570 e570Var;
        u570 u570Var;
        int[] iArr2;
        e570 e570Var2 = this.n;
        z570 z570Var = this.k;
        gm60[] gm60VarArr = this.j;
        z570Var.getClass();
        int[] iArr3 = new int[3];
        ri40[][] ri40VarArr = new ri40[3][];
        int[][][] iArr4 = new int[3][][];
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = e570Var2.a;
            ri40VarArr[i3] = new ri40[i4];
            iArr4[i3] = new int[i4][];
        }
        int i5 = 2;
        int[] iArr5 = new int[2];
        for (int i6 = 0; i6 < 2; i6++) {
            gm60VarArr[i6].getClass();
            iArr5[i6] = 8;
        }
        int i7 = 0;
        while (i7 < e570Var2.a) {
            ri40 ri40VarA = e570Var2.a(i7);
            int i8 = ri40VarA.c;
            r670[] r670VarArr = ri40VarA.d;
            int i9 = ri40VarA.a;
            int i10 = 0;
            int i11 = 0;
            int i12 = i5;
            boolean z4 = true;
            while (i10 < i5) {
                gm60 gm60Var = gm60VarArr[i10];
                gm60[] gm60VarArr2 = gm60VarArr;
                e570 e570Var3 = e570Var2;
                int i13 = 0;
                int iMax = 0;
                while (i13 < i9) {
                    int i14 = i13;
                    iMax = Math.max(iMax, gm60Var.r(r670VarArr[i14]) & 7);
                    i13 = i14 + 1;
                }
                boolean z5 = iArr3[i10] == 0;
                if (iMax > i11) {
                    z4 = z5;
                    i11 = iMax;
                    i12 = i10;
                } else if (iMax == i11 && i8 == 5 && !z4 && z5) {
                    i11 = iMax;
                    i12 = i10;
                    z4 = true;
                }
                i10++;
                gm60VarArr = gm60VarArr2;
                e570Var2 = e570Var3;
                i5 = 2;
            }
            gm60[] gm60VarArr3 = gm60VarArr;
            e570 e570Var4 = e570Var2;
            if (i12 == i5) {
                iArr2 = new int[i9];
            } else {
                gm60 gm60Var2 = gm60VarArr3[i12];
                int[] iArr6 = new int[i9];
                for (int i15 = 0; i15 < i9; i15++) {
                    iArr6[i15] = gm60Var2.r(r670VarArr[i15]);
                }
                iArr2 = iArr6;
            }
            int i16 = iArr3[i12];
            ri40VarArr[i12][i16] = ri40VarA;
            iArr4[i12][i16] = iArr2;
            iArr3[i12] = i16 + 1;
            i7++;
            gm60VarArr = gm60VarArr3;
            e570Var2 = e570Var4;
            i5 = 2;
        }
        gm60[] gm60VarArr4 = gm60VarArr;
        int i17 = i5;
        int i18 = 0;
        byte b = 7;
        e570[] e570VarArr = new e570[i17];
        String[] strArr = new String[i17];
        int[] iArr7 = new int[i17];
        int i19 = 0;
        while (i19 < i17) {
            int i20 = iArr3[i19];
            e570VarArr[i19] = new e570((ri40[]) vi50.g(i20, ri40VarArr[i19]));
            iArr4[i19] = (int[][]) vi50.g(i20, iArr4[i19]);
            strArr[i19] = gm60VarArr4[i19].n();
            iArr7[i19] = gm60VarArr4[i19].c;
            i19++;
            i17 = 2;
        }
        int i21 = i17;
        c670 c670Var = new c670(iArr7, e570VarArr, iArr5, iArr4, new e570((ri40[]) vi50.g(iArr3[i21], ri40VarArr[i21])));
        synchronized (z570Var.c) {
            try {
                t570Var = z570Var.f;
                if (t570Var.o && vi50.a >= 32 && (u570Var = z570Var.g) != null) {
                    Looper looperMyLooper = Looper.myLooper();
                    i150.c(looperMyLooper);
                    u570Var.b(z570Var, looperMyLooper);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i22 = 2;
        a670[] a670VarArr3 = new a670[2];
        int i23 = 0;
        while (true) {
            if (i23 >= i22) {
                z = false;
                break;
            }
            if (c670Var.a[i23] == i22 && c670Var.b[i23].a > 0) {
                z = true;
                break;
            }
            i23++;
            i22 = 2;
        }
        Pair pairD = z570.d(1, c670Var, iArr4, new rc2(z570Var, t570Var, z, iArr5), new yj30((byte) 20));
        if (pairD != null) {
            a670VarArr3[((Integer) pairD.second).intValue()] = (a670) pairD.first;
        }
        if (pairD == null) {
            str = null;
        } else {
            a670 a670Var = (a670) pairD.first;
            str = a670Var.a.d[a670Var.b[0]].d;
        }
        Pair pairD2 = z570.d(2, c670Var, iArr4, new gv50(t570Var, str, iArr5), new yj30((byte) 19));
        int i24 = 4;
        Pair pairD3 = pairD2 == null ? z570.d(4, c670Var, iArr4, new ym60(t570Var, b), new yj30((byte) 18)) : null;
        if (pairD3 != null) {
            a670VarArr3[((Integer) pairD3.second).intValue()] = (a670) pairD3.first;
        } else if (pairD2 != null) {
            a670VarArr3[((Integer) pairD2.second).intValue()] = (a670) pairD2.first;
        }
        Pair pairD4 = z570.d(3, c670Var, iArr4, new f000((Object) t570Var, (Object) str, (byte) 29), new yj30((byte) 21));
        if (pairD4 != null) {
            a670VarArr3[((Integer) pairD4.second).intValue()] = (a670) pairD4.first;
        }
        int i25 = 0;
        while (i25 < 2) {
            int i26 = c670Var.a[i25];
            if (i26 == 2 || i26 == 1 || i26 == 3 || i26 == i24) {
                i2 = i25;
                a670VarArr = a670VarArr3;
            } else {
                e570 e570Var5 = c670Var.b[i25];
                int[][] iArr8 = iArr4[i25];
                ri40 ri40Var = null;
                k570 k570Var = null;
                int i27 = 0;
                int i28 = 0;
                while (i27 < e570Var5.a) {
                    ri40 ri40VarA2 = e570Var5.a(i27);
                    int[] iArr9 = iArr8[i27];
                    k570 k570Var2 = k570Var;
                    ri40 ri40Var2 = ri40Var;
                    int i29 = i28;
                    int i30 = 0;
                    while (i30 < ri40VarA2.a) {
                        int i31 = i25;
                        if (v060.b(iArr9[i30], t570Var.p)) {
                            a670VarArr2 = a670VarArr3;
                            k570 k570Var3 = new k570(ri40VarA2.d[i30], iArr9[i30]);
                            if (k570Var2 != null) {
                                e570Var = e570Var5;
                                if (h160.a.d(k570Var3.c, k570Var2.c).d(k570Var3.b, k570Var2.b).a() > 0) {
                                }
                            } else {
                                e570Var = e570Var5;
                            }
                            k570Var2 = k570Var3;
                            i29 = i30;
                            ri40Var2 = ri40VarA2;
                        } else {
                            a670VarArr2 = a670VarArr3;
                            e570Var = e570Var5;
                        }
                        i30++;
                        i25 = i31;
                        a670VarArr3 = a670VarArr2;
                        e570Var5 = e570Var;
                    }
                    i27++;
                    i28 = i29;
                    ri40Var = ri40Var2;
                    k570Var = k570Var2;
                }
                i2 = i25;
                a670VarArr = a670VarArr3;
                a670VarArr[i2] = ri40Var == null ? null : new a670(ri40Var, new int[]{i28});
            }
            i25 = i2 + 1;
            a670VarArr3 = a670VarArr;
            i24 = 4;
        }
        a670[] a670VarArr4 = a670VarArr3;
        Object obj2 = null;
        HashMap map = new HashMap();
        int i32 = 0;
        loop11: while (true) {
            if (i32 >= 2) {
                e570 e570Var6 = c670Var.d;
                int i33 = 0;
                while (true) {
                    if (i33 >= e570Var6.a) {
                        int i34 = 0;
                        while (true) {
                            int i35 = 2;
                            if (i34 >= 2) {
                                int i36 = 0;
                                while (true) {
                                    if (i36 >= i35) {
                                        int i37 = 0;
                                        while (i37 < i35) {
                                            int i38 = c670Var.a[i37];
                                            if (t570Var.s.get(i37) || t570Var.j.contains(Integer.valueOf(i38))) {
                                                a670VarArr4[i37] = null;
                                            }
                                            i37++;
                                            i35 = 2;
                                        }
                                        i150.c(z570Var.b);
                                        ArrayList arrayList = new ArrayList();
                                        int i39 = 0;
                                        while (true) {
                                            i = 2;
                                            if (i39 >= 2) {
                                                break;
                                            }
                                            a670 a670Var2 = a670VarArr4[i39];
                                            if (a670Var2 == null || a670Var2.b.length <= 1) {
                                                obj = obj2;
                                                arrayList.add(obj);
                                            } else {
                                                m160 m160Var = o160.c;
                                                l160 l160Var = new l160(4);
                                                l160Var.a(new f570(0L, 0L));
                                                arrayList.add(l160Var);
                                                obj = obj2;
                                            }
                                            i39++;
                                            obj2 = obj;
                                        }
                                        long[][] jArr = new long[2][];
                                        int i40 = 0;
                                        while (true) {
                                            j = -1;
                                            if (i40 >= i) {
                                                break;
                                            }
                                            a670 a670Var3 = a670VarArr4[i40];
                                            if (a670Var3 == null) {
                                                jArr[i40] = new long[i18];
                                            } else {
                                                int[] iArr10 = a670Var3.b;
                                                jArr[i40] = new long[iArr10.length];
                                                for (int i41 = 0; i41 < iArr10.length; i41++) {
                                                    long j3 = a670Var3.a.d[iArr10[i41]].i;
                                                    long[] jArr2 = jArr[i40];
                                                    if (j3 == -1) {
                                                        j3 = 0;
                                                    }
                                                    jArr2[i41] = j3;
                                                }
                                                Arrays.sort(jArr[i40]);
                                            }
                                            i40++;
                                            i18 = 0;
                                            i = 2;
                                        }
                                        int[] iArr11 = new int[i];
                                        long[] jArr3 = new long[i];
                                        int i42 = 0;
                                        while (i42 < i) {
                                            long[] jArr4 = jArr[i42];
                                            jArr3[i42] = jArr4.length == 0 ? 0L : jArr4[0];
                                            i42++;
                                            i = 2;
                                        }
                                        g570.c(arrayList, jArr3);
                                        c260 c260Var = new c260(new TreeMap(e260.c), new ph40());
                                        int i43 = 0;
                                        loop31: while (true) {
                                            if (i43 >= 2) {
                                                long[][] jArr5 = jArr;
                                                int[] iArr12 = iArr11;
                                                t4 t4Var = c260Var.c;
                                                if (t4Var == null) {
                                                    t4Var = new t4(c260Var, (byte) 3);
                                                    c260Var.c = t4Var;
                                                }
                                                o160 o160VarT = o160.t(t4Var);
                                                for (int i44 = 0; i44 < o160VarT.size(); i44++) {
                                                    int iIntValue = ((Integer) o160VarT.get(i44)).intValue();
                                                    int i45 = iArr12[iIntValue] + 1;
                                                    iArr12[iIntValue] = i45;
                                                    jArr3[iIntValue] = jArr5[iIntValue][i45];
                                                    g570.c(arrayList, jArr3);
                                                }
                                                for (int i46 = 0; i46 < 2; i46++) {
                                                    if (arrayList.get(i46) != null) {
                                                        long j4 = jArr3[i46];
                                                        jArr3[i46] = j4 + j4;
                                                    }
                                                }
                                                g570.c(arrayList, jArr3);
                                                v060.a(4, "initialCapacity");
                                                Object[] objArrCopyOf = new Object[4];
                                                int i47 = 0;
                                                int i48 = 0;
                                                while (i47 < arrayList.size()) {
                                                    l160 l160Var2 = (l160) arrayList.get(i47);
                                                    g260 g260VarF = l160Var2 == null ? g260.f : l160Var2.f();
                                                    g260VarF.getClass();
                                                    int length2 = objArrCopyOf.length;
                                                    int i49 = i48 + 1;
                                                    int iD = i160.d(length2, i49);
                                                    if (iD > length2) {
                                                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                                                    }
                                                    objArrCopyOf[i48] = g260VarF;
                                                    i47++;
                                                    i48 = i49;
                                                }
                                                g260VarS = o160.s(i48, objArrCopyOf);
                                                break;
                                            }
                                            int length3 = jArr[i43].length;
                                            if (length3 <= 1) {
                                                j2 = j;
                                            } else {
                                                double[] dArr = new double[length3];
                                                int i50 = 0;
                                                while (true) {
                                                    long[] jArr6 = jArr[i43];
                                                    j2 = j;
                                                    double dLog = 0.0d;
                                                    if (i50 >= jArr6.length) {
                                                        break;
                                                    }
                                                    long j5 = jArr6[i50];
                                                    if (j5 != j2) {
                                                        dLog = Math.log(j5);
                                                    }
                                                    dArr[i50] = dLog;
                                                    i50++;
                                                    j = j2;
                                                }
                                                int i51 = length3 - 1;
                                                double d = dArr[i51] - dArr[0];
                                                int i52 = 0;
                                                while (i52 < i51) {
                                                    double d2 = dArr[i52];
                                                    int i53 = i52 + 1;
                                                    Double dValueOf = Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i53]) * 0.5d) - dArr[0]) / d);
                                                    long[][] jArr7 = jArr;
                                                    Integer numValueOf = Integer.valueOf(i43);
                                                    int[] iArr13 = iArr11;
                                                    Map map2 = c260Var.e;
                                                    Collection collection = (Collection) map2.get(dValueOf);
                                                    if (collection == null) {
                                                        List list = (List) c260Var.g.mo550b();
                                                        if (!list.add(numValueOf)) {
                                                            k530.h("New Collection violated the Collection spec");
                                                            g260VarS = null;
                                                            break loop31;
                                                        }
                                                        c260Var.f++;
                                                        map2.put(dValueOf, list);
                                                    } else if (collection.add(numValueOf)) {
                                                        c260Var.f++;
                                                    }
                                                    jArr = jArr7;
                                                    iArr11 = iArr13;
                                                    i52 = i53;
                                                }
                                            }
                                            i43++;
                                            jArr = jArr;
                                            iArr11 = iArr11;
                                            j = j2;
                                        }
                                        int i54 = 2;
                                        b670[] b670VarArr = new b670[2];
                                        int i55 = 0;
                                        while (i55 < i54) {
                                            a670 a670Var4 = a670VarArr4[i55];
                                            if (a670Var4 != null && (length = (iArr = a670Var4.b).length) != 0) {
                                                ri40 ri40Var3 = a670Var4.a;
                                                if (length == 1) {
                                                    g570Var = new g570(ri40Var3, new int[]{iArr[0]});
                                                } else {
                                                    o160 o160Var = (o160) g260VarS.get(i55);
                                                    g570 g570Var2 = new g570(ri40Var3, iArr);
                                                    o160.t(o160Var);
                                                    g570Var = g570Var2;
                                                }
                                                b670VarArr[i55] = g570Var;
                                            }
                                            i55++;
                                            i54 = 2;
                                        }
                                        xt60[] xt60VarArr = new xt60[i54];
                                        int i56 = 0;
                                        while (i56 < i54) {
                                            xt60VarArr[i56] = (t570Var.s.get(i56) || t570Var.j.contains(Integer.valueOf(c670Var.a[i56])) || (c670Var.a[i56] != -2 && b670VarArr[i56] == null)) ? null : xt60.a;
                                            i56++;
                                            i54 = 2;
                                        }
                                        pairCreate = Pair.create(xt60VarArr, b670VarArr);
                                        break;
                                    }
                                    e570 e570Var7 = c670Var.b[i36];
                                    Map map3 = (Map) t570Var.r.get(i36);
                                    if (map3 != null && map3.containsKey(e570Var7)) {
                                        Map map4 = (Map) t570Var.r.get(i36);
                                        if (map4 == null || map4.get(e570Var7) == null) {
                                            a670VarArr4[i36] = null;
                                        } else {
                                            rbc.f();
                                        }
                                    }
                                    i36++;
                                    i35 = 2;
                                }
                            } else if (map.get(Integer.valueOf(c670Var.a[i34])) == null) {
                                i34++;
                            } else {
                                rbc.f();
                            }
                        }
                    } else if (t570Var.i.get(e570Var6.a(i33)) == null) {
                        i33++;
                    } else {
                        rbc.f();
                    }
                }
            } else {
                e570 e570Var8 = c670Var.b[i32];
                int i57 = 0;
                while (true) {
                    if (i57 >= e570Var8.a) {
                        i32++;
                    } else if (t570Var.i.get(e570Var8.a(i57)) == null) {
                        i57++;
                    } else {
                        rbc.f();
                    }
                }
            }
            pairCreate = null;
            break;
        }
        b670[] b670VarArr2 = (b670[]) pairCreate.second;
        List[] listArr = new List[b670VarArr2.length];
        for (int i58 = 0; i58 < b670VarArr2.length; i58++) {
            b670 b670Var = b670VarArr2[i58];
            if (b670Var != null) {
                g260VarV = o160.v(b670Var);
            } else {
                m160 m160Var2 = o160.c;
                g260VarV = g260.f;
            }
            listArr[i58] = g260VarV;
        }
        l160 l160Var3 = new l160(4);
        for (int i59 = 0; i59 < 2; i59++) {
            e570 e570Var9 = e570VarArr[i59];
            List list2 = listArr[i59];
            int i60 = 0;
            while (i60 < e570Var9.a) {
                ri40 ri40VarA3 = e570Var9.a(i60);
                int i61 = ri40VarA3.a;
                int i62 = e570VarArr[i59].a(i60).a;
                int[] iArr14 = new int[i62];
                int i63 = 0;
                int i64 = 0;
                while (i64 < i62) {
                    List[] listArr2 = listArr;
                    e570 e570Var10 = e570Var9;
                    if ((iArr4[i59][i60][i64] & 7) == 4) {
                        iArr14[i63] = i64;
                        i63++;
                    }
                    i64++;
                    e570Var9 = e570Var10;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                e570 e570Var11 = e570Var9;
                int[] iArrCopyOf = Arrays.copyOf(iArr14, i63);
                int iMin = 16;
                e570[] e570VarArr2 = e570VarArr;
                String str2 = null;
                int i65 = 0;
                boolean z6 = false;
                int i66 = 0;
                while (i65 < iArrCopyOf.length) {
                    int[] iArr15 = iArrCopyOf;
                    String str3 = e570VarArr2[i59].a(i60).d[iArrCopyOf[i65]].m;
                    int i67 = i66 + 1;
                    if (i66 == 0) {
                        str2 = str3;
                    } else {
                        int i68 = vi50.a;
                        z6 = (!Objects.equals(str2, str3)) | z6;
                    }
                    iMin = Math.min(iMin, iArr4[i59][i60][i65] & 24);
                    i65++;
                    i66 = i67;
                    iArrCopyOf = iArr15;
                }
                if (z6) {
                    iMin = Math.min(iMin, c670Var.c[i59]);
                }
                boolean z7 = iMin != 0;
                int[] iArr16 = new int[i61];
                boolean[] zArr = new boolean[i61];
                for (int i69 = 0; i69 < i61; i69++) {
                    iArr16[i69] = iArr4[i59][i60][i69] & 7;
                    int i70 = 0;
                    while (true) {
                        if (i70 >= list2.size()) {
                            z3 = false;
                            break;
                        }
                        b670 b670Var2 = (b670) list2.get(i70);
                        if (b670Var2.f().equals(ri40VarA3) && b670Var2.b(i69) != -1) {
                            z3 = true;
                            break;
                        }
                        i70++;
                    }
                    zArr[i69] = z3;
                }
                l160Var3.a(new hm40(ri40VarA3, z7, iArr16, zArr));
                i60++;
                e570Var9 = e570Var11;
                e570VarArr = e570VarArr2;
                listArr = listArr3;
            }
        }
        e570 e570Var12 = c670Var.d;
        for (int i71 = 0; i71 < e570Var12.a; i71++) {
            ri40 ri40VarA4 = e570Var12.a(i71);
            int i72 = ri40VarA4.a;
            int[] iArr17 = new int[i72];
            Arrays.fill(iArr17, 0);
            l160Var3.a(new hm40(ri40VarA4, false, iArr17, new boolean[i72]));
        }
        zez zezVar = new zez((xt60[]) pairCreate.first, (b670[]) pairCreate.second, new zm40(l160Var3.f()), c670Var);
        b670[] b670VarArr3 = (b670[]) zezVar.f;
        for (int i73 = 0; i73 < zezVar.c; i73++) {
            if (zezVar.J(i73)) {
                if (b670VarArr3[i73] == null) {
                    gm60VarArr4[i73].getClass();
                    z2 = false;
                } else {
                    z2 = true;
                }
                i150.f(z2);
            } else {
                i150.f(b670VarArr3[i73] == null);
            }
        }
        for (b670 b670Var3 : b670VarArr3) {
        }
        return zezVar;
    }

    public final void e(ci40 ci40Var) {
        this.e = true;
        this.n = this.a.f();
        zez zezVarD = d(ci40Var);
        ns60 ns60Var = this.g;
        long jMax = ns60Var.b;
        long j = ns60Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(zezVarD, jMax, false, new boolean[2]);
        long j2 = this.p;
        ns60 ns60Var2 = this.g;
        this.p = (ns60Var2.b - jA) + j2;
        this.g = ns60Var2.b(jA);
    }

    public final void f() {
        i();
        y270 y270Var = this.a;
        try {
            boolean z = y270Var instanceof i270;
            ork orkVar = this.l;
            if (z) {
                orkVar.j(((i270) y270Var).b);
            } else {
                orkVar.j(y270Var);
            }
        } catch (RuntimeException e) {
            uwm.R("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.g() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || b() - this.g.b >= -9223372036854775807L;
        }
        return false;
    }

    public final void i() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            zez zezVar = this.o;
            if (i >= zezVar.c) {
                return;
            }
            zezVar.J(i);
            b670 b670Var = ((b670[]) this.o.f)[i];
            i++;
        }
    }
}
