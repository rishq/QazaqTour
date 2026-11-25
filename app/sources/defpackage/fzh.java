package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fzh {
    public final nhl a;
    public b b;
    public int c;
    public final ohl d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public czh j;
    public final o7l k;

    public fzh() {
        long[] jArr = juu.a;
        this.a = new nhl();
        ohl ohlVar = kuu.a;
        this.d = new ohl();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.k = new bzh(this);
    }

    public static void d(nzh nzhVar, int i, dzh dzhVar) {
        int i2 = 0;
        long jI = nzhVar.i(0);
        long jA = nzhVar.d() ? mug.a(0, jI, i, 1) : mug.a(i, jI, 0, 2);
        zyh[] zyhVarArr = dzhVar.a;
        int length = zyhVarArr.length;
        int i3 = 0;
        while (i2 < length) {
            zyh zyhVar = zyhVarArr[i2];
            int i4 = i3 + 1;
            if (zyhVar != null) {
                zyhVar.l = mug.d(jA, mug.c(nzhVar.i(i3), jI));
            }
            i2++;
            i3 = i4;
        }
    }

    public static int j(int[] iArr, nzh nzhVar) {
        int iJ = nzhVar.j();
        int iB = nzhVar.b() + iJ;
        int iMax = 0;
        while (iJ < iB) {
            int iF = nzhVar.f() + iArr[iJ];
            iArr[iJ] = iF;
            iMax = Math.max(iMax, iF);
            iJ++;
        }
        return iMax;
    }

    public final zyh a(int i, Object obj) {
        dzh dzhVar = (dzh) this.a.g(obj);
        if (dzhVar != null) {
            return dzhVar.a[i];
        }
        return null;
    }

    public final long b() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            zyh zyhVar = (zyh) arrayList.get(i);
            m4f m4fVar = zyhVar.n;
            if (m4fVar != null) {
                int iMax = Math.max((int) (jMax >> 32), ((int) (zyhVar.l >> 32)) + ((int) (m4fVar.u >> 32)));
                jMax = (((long) Math.max((int) (jMax & 4294967295L), ((int) (zyhVar.l & 4294967295L)) + ((int) (m4fVar.u & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32);
            }
        }
        return jMax;
    }

    public final o7l c() {
        return this.k;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:182:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:209:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:257:0x00c6 A[EDGE_INSN: B:257:0x00c6->B:48:0x00c6 BREAK  A[LOOP:2: B:35:0x008a->B:47:0x00c1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1 A[LOOP:2: B:35:0x008a->B:47:0x00c1, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v26, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r6v23, types: [zyh[]] */
    /* JADX WARN: Type inference failed for: r6v30, types: [zyh[]] */
    public final void e(int i, int i2, int i3, ArrayList arrayList, b bVar, x0 x0Var, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, to6 to6Var, l4f l4fVar) {
        nhl nhlVar;
        oyh oyhVar;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr;
        ArrayList arrayList5;
        ArrayList arrayList6;
        boolean z4;
        nhl nhlVar2;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ohl ohlVar;
        b bVar2;
        int[] iArr2;
        nhl nhlVar3;
        int i7;
        long[] jArr;
        int i8;
        int i9;
        long[] jArr2;
        ArrayList arrayList9;
        boolean z5;
        nhl nhlVar4;
        int i10;
        int i11;
        ArrayList arrayList10;
        ArrayList arrayList11;
        int[] iArr3;
        ohl ohlVar2;
        zyh[] zyhVarArr;
        czh czhVar;
        byte b;
        int i12;
        int i13;
        int i14;
        int i15;
        b bVar3 = this.b;
        this.b = bVar;
        int size = arrayList.size();
        int i16 = 0;
        loop0: while (true) {
            nhlVar = this.a;
            if (i16 >= size) {
                oyhVar = null;
                if (!nhlVar.i()) {
                    break;
                }
                f();
                return;
            }
            nzh nzhVar = (nzh) arrayList.get(i16);
            int iA = nzhVar.a();
            for (int i17 = 0; i17 < iA; i17++) {
                oyhVar = null;
                Object objG = nzhVar.g(i17);
                if ((objG instanceof oyh ? (oyh) objG : null) != null) {
                    break loop0;
                }
            }
            i16++;
        }
        int i18 = this.c;
        nzh nzhVar2 = (nzh) CollectionsKt.firstOrNull(arrayList);
        this.c = nzhVar2 != null ? nzhVar2.getIndex() : 0;
        long j = z ? ((long) i) & 4294967295L : ((long) i) << 32;
        boolean z6 = z2 || !z3;
        Object[] objArr = nhlVar.b;
        long[] jArr3 = nhlVar.a;
        int length = jArr3.length - 2;
        ohl ohlVar3 = this.d;
        if (length >= 0) {
            int i19 = 0;
            while (true) {
                long j2 = jArr3[i19];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i19 != length) {
                        break;
                        break;
                    }
                    i19++;
                } else {
                    int i20 = 8 - ((~(i19 - length)) >>> 31);
                    for (int i21 = 0; i21 < i20; i21++) {
                        if ((j2 & 255) < 128) {
                            ohlVar3.a(objArr[(i19 << 3) + i21]);
                        }
                        j2 >>= 8;
                    }
                    if (i20 != 8) {
                        break;
                    } else if (i19 != length) {
                        break;
                    } else {
                        i19++;
                    }
                }
            }
        }
        int size2 = arrayList.size();
        int i22 = 0;
        while (true) {
            arrayList2 = this.i;
            arrayList3 = this.f;
            arrayList4 = this.e;
            if (i22 >= size2) {
                break;
            }
            nzh nzhVar3 = (nzh) arrayList.get(i22);
            ohlVar3.l(nzhVar3.getKey());
            int iA2 = nzhVar3.a();
            int i23 = size2;
            int i24 = 0;
            while (true) {
                if (i24 >= iA2) {
                    i12 = i22;
                    i13 = i18;
                    g(nzhVar3.getKey());
                    Unit unit = Unit.a;
                    break;
                }
                i12 = i22;
                Object objG2 = nzhVar3.g(i24);
                int i25 = i24;
                if ((objG2 instanceof oyh ? (oyh) objG2 : oyhVar) != null) {
                    dzh dzhVar = (dzh) nhlVar.g(nzhVar3.getKey());
                    int iA3 = bVar3 != null ? bVar3.a(nzhVar3.getKey()) : -1;
                    boolean z7 = iA3 == -1 && bVar3 != null;
                    if (dzhVar != null) {
                        if (z6) {
                            dzh.b(dzhVar, nzhVar3, to6Var, l4fVar, i5, i6);
                            zyh[] zyhVarArr2 = dzhVar.a;
                            int length2 = zyhVarArr2.length;
                            int i26 = 0;
                            while (i26 < length2) {
                                boolean z8 = z7;
                                zyh zyhVar = zyhVarArr2[i26];
                                zyh[] zyhVarArr3 = zyhVarArr2;
                                int i27 = length2;
                                if (zyhVar != null) {
                                    i14 = i18;
                                    i15 = i26;
                                    if (!mug.b(zyhVar.l, 9223372034707292159L)) {
                                        zyhVar.l = mug.d(zyhVar.l, j);
                                    }
                                } else {
                                    i14 = i18;
                                    i15 = i26;
                                }
                                i26 = i15 + 1;
                                z7 = z8;
                                zyhVarArr2 = zyhVarArr3;
                                length2 = i27;
                                i18 = i14;
                            }
                            i13 = i18;
                            if (z7) {
                                for (zyh zyhVar2 : dzhVar.a) {
                                    if (zyhVar2 != null) {
                                        if (zyhVar2.g()) {
                                            arrayList2.remove(zyhVar2);
                                            czh czhVar2 = this.j;
                                            if (czhVar2 != null) {
                                                hzg.y(czhVar2);
                                                Unit unit2 = Unit.a;
                                            }
                                        }
                                        zyhVar2.a();
                                    }
                                }
                            }
                            i(nzhVar3, false);
                        } else {
                            i13 = i18;
                        }
                        Unit unit3 = Unit.a;
                        break;
                    }
                    dzh dzhVar2 = new dzh(this);
                    dzh.b(dzhVar2, nzhVar3, to6Var, l4fVar, i5, i6);
                    nhlVar.l(nzhVar3.getKey(), dzhVar2);
                    if (nzhVar3.getIndex() == iA3 || iA3 == -1) {
                        long jI = nzhVar3.i(0);
                        d(nzhVar3, (int) (nzhVar3.d() ? jI & 4294967295L : jI >> 32), dzhVar2);
                        if (z7) {
                            zyh[] zyhVarArr4 = dzhVar2.a;
                            for (zyh zyhVar3 : zyhVarArr4) {
                                if (zyhVar3 != null) {
                                    zyhVar3.a();
                                    Unit unit4 = Unit.a;
                                }
                            }
                        }
                        Unit unit5 = Unit.a;
                    } else if (iA3 < i18) {
                        arrayList4.add(nzhVar3);
                    } else {
                        arrayList3.add(nzhVar3);
                    }
                    i13 = i18;
                    break;
                }
                i24 = i25 + 1;
                i22 = i12;
            }
            i22 = i12 + 1;
            i18 = i13;
            size2 = i23;
        }
        int i28 = i4;
        int[] iArr4 = new int[i28];
        if (z6 && bVar3 != null) {
            if (arrayList4.isEmpty()) {
                b = 0;
            } else {
                if (arrayList4.size() > 1) {
                    nz4.u(new ezh(bVar3, (byte) 2), arrayList4);
                }
                int size3 = arrayList4.size();
                for (int i29 = 0; i29 < size3; i29++) {
                    nzh nzhVar4 = (nzh) arrayList4.get(i29);
                    int iJ = i5 - j(iArr4, nzhVar4);
                    Object objG3 = nhlVar.g(nzhVar4.getKey());
                    objG3.getClass();
                    d(nzhVar4, iJ, (dzh) objG3);
                    i(nzhVar4, false);
                }
                b = 0;
                Arrays.fill(iArr4, 0, i28, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    nz4.u(new ezh(bVar3, b), arrayList3);
                }
                int size4 = arrayList3.size();
                for (int i30 = 0; i30 < size4; i30++) {
                    nzh nzhVar5 = (nzh) arrayList3.get(i30);
                    int iJ2 = (j(iArr4, nzhVar5) + i6) - nzhVar5.f();
                    Object objG4 = nhlVar.g(nzhVar5.getKey());
                    objG4.getClass();
                    d(nzhVar5, iJ2, (dzh) objG4);
                    i(nzhVar5, false);
                }
                Arrays.fill(iArr4, 0, i28, 0);
            }
        }
        Object[] objArr2 = ohlVar3.b;
        long[] jArr4 = ohlVar3.a;
        int length3 = jArr4.length - 2;
        ArrayList arrayList12 = this.h;
        ohl ohlVar4 = ohlVar3;
        ArrayList arrayList13 = this.g;
        if (length3 >= 0) {
            ArrayList arrayList14 = arrayList12;
            ArrayList arrayList15 = arrayList13;
            int i31 = 0;
            oyh oyhVar2 = oyhVar;
            while (true) {
                long j3 = jArr4[i31];
                Object[] objArr3 = objArr2;
                arrayList5 = arrayList3;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i32 = 8 - ((~(i31 - length3)) >>> 31);
                    long j4 = j3;
                    int i33 = 0;
                    oyh oyhVar3 = oyhVar2;
                    while (i33 < i32) {
                        if ((j4 & 255) < 128) {
                            Object obj = objArr3[(i31 << 3) + i33];
                            dzh dzhVar3 = (dzh) nhlVar.g(obj);
                            if (dzhVar3 == null) {
                                i9 = i33;
                                jArr2 = jArr4;
                                arrayList9 = arrayList4;
                                z5 = z6;
                                nhlVar4 = nhlVar;
                                i10 = length3;
                                i11 = i31;
                                arrayList10 = arrayList15;
                                arrayList11 = arrayList14;
                                iArr3 = iArr4;
                                ohlVar2 = ohlVar4;
                            } else {
                                i9 = i33;
                                int i34 = i31;
                                int iA4 = bVar.a(obj);
                                jArr2 = jArr4;
                                int iMin = Math.min(i28, dzhVar3.e);
                                dzhVar3.e = iMin;
                                arrayList9 = arrayList4;
                                dzhVar3.d = Math.min(i28 - iMin, dzhVar3.d);
                                if (iA4 == -1) {
                                    zyh[] zyhVarArr5 = dzhVar3.a;
                                    int length4 = zyhVarArr5.length;
                                    int i35 = 0;
                                    boolean z9 = false;
                                    int i36 = 0;
                                    ?? r16 = oyhVar3;
                                    while (i35 < length4) {
                                        int i37 = length3;
                                        zyh zyhVar4 = zyhVarArr5[i35];
                                        int i38 = i36 + 1;
                                        if (zyhVar4 != null) {
                                            if (zyhVar4.g()) {
                                                Unit unit6 = Unit.a;
                                                zyhVarArr = zyhVarArr5;
                                                z9 = true;
                                                ohlVar4 = ohlVar4;
                                                length4 = length4;
                                                arrayList15 = arrayList15;
                                                iArr4 = iArr4;
                                            } else {
                                                zyhVarArr = zyhVarArr5;
                                                if (((Boolean) ((nqw) zyhVar4.k).getValue()).booleanValue()) {
                                                    zyhVar4.h();
                                                    dzhVar3.a[i36] = r16;
                                                    arrayList2.remove(zyhVar4);
                                                    czh czhVar3 = this.j;
                                                    if (czhVar3 != null) {
                                                        hzg.y(czhVar3);
                                                        Unit unit7 = Unit.a;
                                                    }
                                                } else {
                                                    dzhVar3 = dzhVar3;
                                                    m4f m4fVar = zyhVar4.n;
                                                    if (m4fVar != null) {
                                                        Object obj2 = obj;
                                                        u2d u2dVar = zyhVar4.f;
                                                        if (zyhVar4.g() || u2dVar == null) {
                                                            obj = obj2;
                                                        } else {
                                                            i35 = i35;
                                                            ((nqw) zyhVar4.j).setValue(Boolean.TRUE);
                                                            ?? r15 = r16;
                                                            nhlVar = nhlVar;
                                                            z6 = z6;
                                                            arrayList14 = arrayList14;
                                                            i34 = i34;
                                                            i37 = i37;
                                                            obj = obj2;
                                                            dzhVar3 = dzhVar3;
                                                            ln1.f0(zyhVar4.a, r15, r15, new z1c((Object) zyhVar4, (Object) u2dVar, (Object) m4fVar, (Continuation) r15, (byte) 23), 3);
                                                            r16 = r15;
                                                        }
                                                        if (zyhVar4.g()) {
                                                            arrayList2.add(zyhVar4);
                                                            czhVar = this.j;
                                                            if (czhVar != null) {
                                                                hzg.y(czhVar);
                                                                Unit unit8 = Unit.a;
                                                            }
                                                            z9 = true;
                                                        } else {
                                                            zyhVar4.h();
                                                            dzhVar3.a[i36] = r16;
                                                        }
                                                        Unit unit9 = Unit.a;
                                                    } else {
                                                        obj = obj;
                                                    }
                                                    r16 = r16;
                                                    if (zyhVar4.g()) {
                                                        arrayList2.add(zyhVar4);
                                                        czhVar = this.j;
                                                        if (czhVar != null) {
                                                            hzg.y(czhVar);
                                                            Unit unit10 = Unit.a;
                                                        }
                                                        z9 = true;
                                                    } else {
                                                        zyhVar4.h();
                                                        dzhVar3.a[i36] = r16;
                                                    }
                                                    Unit unit11 = Unit.a;
                                                }
                                            }
                                            dzhVar3 = dzhVar3;
                                            obj = obj;
                                            r16 = r16;
                                            iArr4 = iArr4;
                                            length3 = i37;
                                            i36 = i38;
                                            nhlVar = nhlVar;
                                            arrayList15 = arrayList15;
                                            i34 = i34;
                                            length4 = length4;
                                            ohlVar4 = ohlVar4;
                                            z6 = z6;
                                            arrayList14 = arrayList14;
                                            i35++;
                                            zyhVarArr5 = zyhVarArr;
                                        } else {
                                            zyhVarArr = zyhVarArr5;
                                        }
                                        ohlVar4 = ohlVar4;
                                        length4 = length4;
                                        arrayList15 = arrayList15;
                                        iArr4 = iArr4;
                                        dzhVar3 = dzhVar3;
                                        obj = obj;
                                        r16 = r16;
                                        iArr4 = iArr4;
                                        length3 = i37;
                                        i36 = i38;
                                        nhlVar = nhlVar;
                                        arrayList15 = arrayList15;
                                        i34 = i34;
                                        length4 = length4;
                                        ohlVar4 = ohlVar4;
                                        z6 = z6;
                                        arrayList14 = arrayList14;
                                        i35++;
                                        zyhVarArr5 = zyhVarArr;
                                    }
                                    z5 = z6;
                                    nhlVar4 = nhlVar;
                                    Object obj3 = obj;
                                    arrayList10 = arrayList15;
                                    arrayList11 = arrayList14;
                                    i11 = i34;
                                    iArr3 = iArr4;
                                    i10 = length3;
                                    ohlVar2 = ohlVar4;
                                    if (!z9) {
                                        g(obj3);
                                    }
                                    Unit unit12 = Unit.a;
                                } else {
                                    z5 = z6;
                                    nhlVar4 = nhlVar;
                                    arrayList10 = arrayList15;
                                    arrayList11 = arrayList14;
                                    i11 = i34;
                                    iArr3 = iArr4;
                                    i10 = length3;
                                    ohlVar2 = ohlVar4;
                                    b96 b96Var = dzhVar3.b;
                                    b96Var.getClass();
                                    nzh nzhVarL1 = x0Var.l1(iA4, b96Var.a, dzhVar3.d, dzhVar3.e);
                                    nzhVarL1.h();
                                    zyh[] zyhVarArr6 = dzhVar3.a;
                                    int length5 = zyhVarArr6.length;
                                    int i39 = 0;
                                    while (true) {
                                        if (i39 < length5) {
                                            zyh zyhVar5 = zyhVarArr6[i39];
                                            if (zyhVar5 == null || !((Boolean) ((nqw) zyhVar5.h).getValue()).booleanValue()) {
                                                i39++;
                                            }
                                        } else if (bVar3 != null && iA4 == bVar3.a(obj)) {
                                            g(obj);
                                            Unit unit13 = Unit.a;
                                        }
                                        dzhVar3.a(nzhVarL1, to6Var, l4fVar, i5, i6, dzhVar3.c);
                                        if (iA4 < this.c) {
                                            arrayList10.add(nzhVarL1);
                                        } else {
                                            arrayList11.add(nzhVarL1);
                                        }
                                    }
                                }
                            }
                        } else {
                            i9 = i33;
                            jArr2 = jArr4;
                            arrayList9 = arrayList4;
                            z5 = z6;
                            nhlVar4 = nhlVar;
                            i10 = length3;
                            i11 = i31;
                            arrayList10 = arrayList15;
                            arrayList11 = arrayList14;
                            iArr3 = iArr4;
                            ohlVar2 = ohlVar4;
                        }
                        j4 >>= 8;
                        i33 = i9 + 1;
                        i28 = i4;
                        i31 = i11;
                        iArr4 = iArr3;
                        ohlVar4 = ohlVar2;
                        length3 = i10;
                        nhlVar = nhlVar4;
                        oyhVar3 = null;
                        z6 = z5;
                        arrayList14 = arrayList11;
                        arrayList15 = arrayList10;
                        jArr4 = jArr2;
                        arrayList4 = arrayList9;
                    }
                    jArr = jArr4;
                    arrayList6 = arrayList4;
                    z4 = z6;
                    nhlVar2 = nhlVar;
                    int i40 = length3;
                    i8 = i31;
                    arrayList8 = arrayList15;
                    arrayList7 = arrayList14;
                    iArr = iArr4;
                    ohlVar = ohlVar4;
                    if (i32 != 8) {
                        break;
                    } else {
                        length3 = i40;
                    }
                } else {
                    jArr = jArr4;
                    arrayList6 = arrayList4;
                    z4 = z6;
                    nhlVar2 = nhlVar;
                    i8 = i31;
                    arrayList8 = arrayList15;
                    arrayList7 = arrayList14;
                    iArr = iArr4;
                    ohlVar = ohlVar4;
                }
                if (i8 == length3) {
                    break;
                }
                i31 = i8 + 1;
                i28 = i4;
                z6 = z4;
                iArr4 = iArr;
                ohlVar4 = ohlVar;
                arrayList3 = arrayList5;
                objArr2 = objArr3;
                nhlVar = nhlVar2;
                oyhVar2 = null;
                arrayList14 = arrayList7;
                arrayList15 = arrayList8;
                jArr4 = jArr;
                arrayList4 = arrayList6;
            }
        } else {
            iArr = iArr4;
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            z4 = z6;
            nhlVar2 = nhlVar;
            arrayList7 = arrayList12;
            arrayList8 = arrayList13;
            ohlVar = ohlVar4;
        }
        if (arrayList8.isEmpty()) {
            bVar2 = bVar;
            iArr2 = iArr;
            nhlVar3 = nhlVar2;
        } else {
            if (arrayList8.size() > 1) {
                bVar2 = bVar;
                nz4.u(new ezh(bVar2, (byte) 3), arrayList8);
            } else {
                bVar2 = bVar;
            }
            int size5 = arrayList8.size();
            int i41 = 0;
            while (i41 < size5) {
                nzh nzhVar6 = (nzh) arrayList8.get(i41);
                nhl nhlVar5 = nhlVar2;
                Object objG5 = nhlVar5.g(nzhVar6.getKey());
                objG5.getClass();
                dzh dzhVar4 = (dzh) objG5;
                int[] iArr5 = iArr;
                int iJ3 = j(iArr5, nzhVar6);
                if (z2) {
                    nzh nzhVar7 = (nzh) CollectionsKt.U(arrayList);
                    long jI2 = nzhVar7.i(0);
                    i7 = (int) (nzhVar7.d() ? jI2 & 4294967295L : jI2 >> 32);
                } else {
                    i7 = dzhVar4.f;
                }
                nzhVar6.e(i7 - iJ3, dzhVar4.c, i2, i3);
                if (z4) {
                    i(nzhVar6, true);
                }
                i41++;
                nhlVar2 = nhlVar5;
                iArr = iArr5;
            }
            iArr2 = iArr;
            nhlVar3 = nhlVar2;
            Arrays.fill(iArr2, 0, i4, 0);
        }
        if (!arrayList7.isEmpty()) {
            if (arrayList7.size() > 1) {
                nz4.u(new ezh(bVar2, (byte) 1), arrayList7);
            }
            int size6 = arrayList7.size();
            for (int i42 = 0; i42 < size6; i42++) {
                nzh nzhVar8 = (nzh) arrayList7.get(i42);
                Object objG6 = nhlVar3.g(nzhVar8.getKey());
                objG6.getClass();
                dzh dzhVar5 = (dzh) objG6;
                nzhVar8.e((dzhVar5.g - nzhVar8.f()) + j(iArr2, nzhVar8), dzhVar5.c, i2, i3);
                if (z4) {
                    i(nzhVar8, true);
                }
            }
        }
        Collections.reverse(arrayList8);
        Unit unit14 = Unit.a;
        arrayList.addAll(0, arrayList8);
        arrayList.addAll(arrayList7);
        arrayList6.clear();
        arrayList5.clear();
        arrayList8.clear();
        arrayList7.clear();
        ohlVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[LOOP:0: B:7:0x0011->B:22:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[EDGE_INSN: B:26:0x0058->B:23:0x0058 BREAK  A[LOOP:0: B:7:0x0011->B:22:0x0055], SYNTHETIC] */
    public final void f() {
        nhl nhlVar = this.a;
        if (nhlVar.e != 0) {
            Object[] objArr = nhlVar.c;
            long[] jArr = nhlVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                for (zyh zyhVar : ((dzh) objArr[(i << 3) + i3]).a) {
                                    if (zyhVar != null) {
                                        zyhVar.h();
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            nhlVar.a();
        }
    }

    public final void g(Object obj) {
        dzh dzhVar = (dzh) this.a.j(obj);
        if (dzhVar != null) {
            for (zyh zyhVar : dzhVar.a) {
                if (zyhVar != null) {
                    zyhVar.h();
                }
            }
        }
    }

    public final void h() {
        f();
        this.b = null;
        this.c = -1;
    }

    public final void i(nzh nzhVar, boolean z) {
        Object objG = this.a.g(nzhVar.getKey());
        objG.getClass();
        zyh[] zyhVarArr = ((dzh) objG).a;
        int length = zyhVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            zyh zyhVar = zyhVarArr[i];
            int i3 = i2 + 1;
            if (zyhVar != null) {
                long jI = nzhVar.i(i2);
                long j = zyhVar.l;
                if (!mug.b(j, 9223372034707292159L) && !mug.b(j, jI)) {
                    long jC = mug.c(jI, j);
                    u2d u2dVar = zyhVar.e;
                    if (u2dVar != null) {
                        long jC2 = mug.c(zyhVar.e(), jC);
                        zyhVar.k(jC2);
                        ((nqw) zyhVar.h).setValue(Boolean.TRUE);
                        zyhVar.g = z;
                        ln1.f0(zyhVar.a, null, null, new q1((Object) zyhVar, (Object) u2dVar, jC2, (Continuation) null, (byte) 6), 3);
                    }
                }
                zyhVar.l = jI;
            }
            i++;
            i2 = i3;
        }
    }
}
