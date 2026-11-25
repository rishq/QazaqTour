package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zr00 {
    public static final zr00 e = new zr00(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final c56 c;
    public Object[] d;

    public zr00(int i, int i2, Object[] objArr, c56 c56Var) {
        this.a = i;
        this.b = i2;
        this.c = c56Var;
        this.d = objArr;
    }

    public static zr00 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, c56 c56Var) {
        if (i3 > 30) {
            return new zr00(0, 0, new Object[]{obj, obj2, obj3, obj4}, c56Var);
        }
        int iF = ha20.f(i, i3);
        int iF2 = ha20.f(i2, i3);
        if (iF != iF2) {
            return new zr00((1 << iF) | (1 << iF2), 0, iF < iF2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c56Var);
        }
        return new zr00(0, 1 << iF, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, c56Var)}, c56Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, c56 c56Var) {
        Object obj3 = this.d[i];
        zr00 zr00VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, c56Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        t52.h(0, i, 6, objArr, objArr2);
        t52.d(i, i + 2, i5, objArr, objArr2);
        objArr2[iT - 1] = zr00VarJ;
        t52.d(iT, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        a aVarK = ixr.k(2, ixr.l(0, this.d.length));
        int i = aVarK.b;
        int i2 = aVarK.c;
        int i3 = aVarK.d;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!Intrinsics.f(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iF = 1 << ha20.f(i, i2);
        if (h(iF)) {
            return Intrinsics.f(obj, this.d[f(iF)]);
        }
        if (!i(iF)) {
            return false;
        }
        zr00 zr00VarS = s(t(iF));
        return i2 == 30 ? zr00VarS.c(obj) : zr00VarS.d(i, i2 + 5, obj);
    }

    public final boolean e(zr00 zr00Var) {
        if (this == zr00Var) {
            return true;
        }
        if (this.b == zr00Var.b && this.a == zr00Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == zr00Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(int i, int i2, Object obj) {
        int iF = 1 << ha20.f(i, i2);
        if (h(iF)) {
            int iF2 = f(iF);
            if (Intrinsics.f(obj, this.d[iF2])) {
                return x(iF2);
            }
            return null;
        }
        if (!i(iF)) {
            return null;
        }
        zr00 zr00VarS = s(t(iF));
        if (i2 != 30) {
            return zr00VarS.g(i, i2 + 5, obj);
        }
        a aVarK = ixr.k(2, ixr.l(0, zr00VarS.d.length));
        int i3 = aVarK.b;
        int i4 = aVarK.c;
        int i5 = aVarK.d;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!Intrinsics.f(obj, zr00VarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return zr00VarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final zr00 k(int i, t2q t2qVar) {
        t2qVar.i(t2qVar.g - 1);
        t2qVar.e = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != t2qVar.c) {
            return new zr00(0, 0, ha20.h(i, objArr), t2qVar.c);
        }
        this.d = ha20.h(i, objArr);
        return this;
    }

    public final zr00 l(int i, Object obj, Object obj2, int i2, t2q t2qVar) {
        t2q t2qVar2;
        zr00 zr00VarL;
        int iF = 1 << ha20.f(i, i2);
        boolean zH = h(iF);
        c56 c56Var = this.c;
        if (zH) {
            int iF2 = f(iF);
            if (!Intrinsics.f(obj, this.d[iF2])) {
                t2qVar.i(t2qVar.g + 1);
                c56 c56Var2 = t2qVar.c;
                if (c56Var != c56Var2) {
                    return new zr00(this.a ^ iF, this.b | iF, a(iF2, iF, i, obj, obj2, i2, c56Var2), c56Var2);
                }
                this.d = a(iF2, iF, i, obj, obj2, i2, c56Var2);
                this.a ^= iF;
                this.b |= iF;
                return this;
            }
            t2qVar.e = x(iF2);
            if (x(iF2) == obj2) {
                return this;
            }
            if (c56Var == t2qVar.c) {
                this.d[iF2 + 1] = obj2;
                return this;
            }
            t2qVar.f++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF2 + 1] = obj2;
            return new zr00(this.a, this.b, objArrCopyOf, t2qVar.c);
        }
        if (!i(iF)) {
            t2qVar.i(t2qVar.g + 1);
            c56 c56Var3 = t2qVar.c;
            int iF3 = f(iF);
            Object[] objArr2 = this.d;
            if (c56Var != c56Var3) {
                return new zr00(this.a | iF, this.b, ha20.g(objArr2, iF3, obj, obj2), c56Var3);
            }
            this.d = ha20.g(objArr2, iF3, obj, obj2);
            this.a |= iF;
            return this;
        }
        int iT = t(iF);
        zr00 zr00VarS = s(iT);
        if (i2 == 30) {
            a aVarK = ixr.k(2, ixr.l(0, zr00VarS.d.length));
            int i3 = aVarK.b;
            int i4 = aVarK.c;
            int i5 = aVarK.d;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!Intrinsics.f(obj, zr00VarS.d[i3])) {
                        if (i3 == i4) {
                            t2qVar.i(t2qVar.g + 1);
                            zr00VarL = new zr00(0, 0, ha20.g(zr00VarS.d, 0, obj, obj2), t2qVar.c);
                            break;
                        }
                        i3 += i5;
                    } else {
                        t2qVar.e = zr00VarS.x(i3);
                        if (zr00VarS.c != t2qVar.c) {
                            t2qVar.f++;
                            Object[] objArr3 = zr00VarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            zr00VarL = new zr00(0, 0, objArrCopyOf2, t2qVar.c);
                            break;
                        }
                        zr00VarS.d[i3 + 1] = obj2;
                        zr00VarL = zr00VarS;
                        break;
                    }
                }
            } else {
                t2qVar.i(t2qVar.g + 1);
                zr00VarL = new zr00(0, 0, ha20.g(zr00VarS.d, 0, obj, obj2), t2qVar.c);
                break;
            }
            t2qVar2 = t2qVar;
        } else {
            t2qVar2 = t2qVar;
            zr00VarL = zr00VarS.l(i, obj, obj2, i2 + 5, t2qVar2);
        }
        return zr00VarS == zr00VarL ? this : r(iT, zr00VarL, t2qVar2.c);
    }

    public final zr00 m(zr00 zr00Var, int i, zv8 zv8Var, t2q t2qVar) {
        zr00 zr00Var2;
        Object[] objArr;
        zr00 zr00VarJ;
        if (this == zr00Var) {
            zv8Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            c56 c56Var = t2qVar.c;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + zr00Var.d.length);
            int length = this.d.length;
            a aVarK = ixr.k(2, ixr.l(0, zr00Var.d.length));
            int i3 = aVarK.b;
            int i4 = aVarK.c;
            int i5 = aVarK.d;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (c(zr00Var.d[i3])) {
                        zv8Var.a++;
                    } else {
                        Object[] objArr3 = zr00Var.d;
                        objArrCopyOf[length] = objArr3[i3];
                        objArrCopyOf[length + 1] = objArr3[i3 + 1];
                        length += 2;
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
            if (length != this.d.length) {
                if (length != zr00Var.d.length) {
                    return length == objArrCopyOf.length ? new zr00(0, 0, objArrCopyOf, c56Var) : new zr00(0, 0, Arrays.copyOf(objArrCopyOf, length), c56Var);
                }
            }
            return this;
        }
        int i6 = this.b | zr00Var.b;
        int i7 = this.a;
        int i8 = zr00Var.a;
        int i9 = (i7 ^ i8) & (~i6);
        int i10 = i7 & i8;
        int i11 = i9;
        while (i10 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i10);
            if (Intrinsics.f(this.d[f(iLowestOneBit)], zr00Var.d[zr00Var.f(iLowestOneBit)])) {
                i11 |= iLowestOneBit;
            } else {
                i6 |= iLowestOneBit;
            }
            i10 ^= iLowestOneBit;
        }
        if ((i6 & i11) != 0) {
            fyq.b("Check failed.");
        }
        if (Intrinsics.f(this.c, t2qVar.c) && this.a == i11 && this.b == i6) {
            zr00Var2 = this;
        } else {
            zr00Var2 = new zr00(i11, i6, new Object[Integer.bitCount(i6) + (Integer.bitCount(i11) * 2)], null);
        }
        int i12 = i6;
        int i13 = 0;
        while (i12 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i12);
            Object[] objArr4 = zr00Var2.d;
            int length2 = (objArr4.length - 1) - i13;
            if (i(iLowestOneBit2)) {
                zr00VarJ = s(t(iLowestOneBit2));
                if (zr00Var.i(iLowestOneBit2)) {
                    zr00VarJ = zr00VarJ.m(zr00Var.s(zr00Var.t(iLowestOneBit2)), i + 5, zv8Var, t2qVar);
                    objArr = objArr4;
                } else if (zr00Var.h(iLowestOneBit2)) {
                    int iF = zr00Var.f(iLowestOneBit2);
                    Object obj = zr00Var.d[iF];
                    Object objX = zr00Var.x(iF);
                    int i14 = t2qVar.g;
                    objArr = objArr4;
                    zr00VarJ = zr00VarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, t2qVar);
                    if (t2qVar.g == i14) {
                        zv8Var.a++;
                    }
                } else {
                    objArr = objArr4;
                }
            } else {
                objArr = objArr4;
                if (zr00Var.i(iLowestOneBit2)) {
                    zr00 zr00VarS = zr00Var.s(zr00Var.t(iLowestOneBit2));
                    if (h(iLowestOneBit2)) {
                        int iF2 = f(iLowestOneBit2);
                        Object obj2 = this.d[iF2];
                        int i15 = i + 5;
                        if (zr00VarS.d(obj2 != null ? obj2.hashCode() : 0, i15, obj2)) {
                            zv8Var.a++;
                            zr00VarJ = zr00VarS;
                        } else {
                            zr00VarJ = zr00VarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i15, t2qVar);
                        }
                    } else {
                        zr00VarJ = zr00VarS;
                    }
                } else {
                    int iF3 = f(iLowestOneBit2);
                    Object obj3 = this.d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = zr00Var.f(iLowestOneBit2);
                    Object obj4 = zr00Var.d[iF4];
                    zr00VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, zr00Var.x(iF4), i + 5, t2qVar.c);
                }
            }
            objArr[length2] = zr00VarJ;
            i13++;
            i12 ^= iLowestOneBit2;
            i2 = 0;
        }
        int i16 = 0;
        while (i11 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i11);
            int i17 = i16 * 2;
            if (zr00Var.h(iLowestOneBit3)) {
                int iF5 = zr00Var.f(iLowestOneBit3);
                Object[] objArr5 = zr00Var2.d;
                objArr5[i17] = zr00Var.d[iF5];
                objArr5[i17 + 1] = zr00Var.x(iF5);
                if (h(iLowestOneBit3)) {
                    zv8Var.a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = zr00Var2.d;
                objArr6[i17] = this.d[iF6];
                objArr6[i17 + 1] = x(iF6);
            }
            i16++;
            i11 ^= iLowestOneBit3;
        }
        if (!e(zr00Var2)) {
            return zr00Var.e(zr00Var2) ? zr00Var : zr00Var2;
        }
        return this;
    }

    public final zr00 n(int i, Object obj, int i2, t2q t2qVar) {
        zr00 zr00VarN;
        int iF = 1 << ha20.f(i, i2);
        if (h(iF)) {
            int iF2 = f(iF);
            if (Intrinsics.f(obj, this.d[iF2])) {
                return p(iF2, iF, t2qVar);
            }
        } else if (i(iF)) {
            int iT = t(iF);
            zr00 zr00VarS = s(iT);
            if (i2 == 30) {
                a aVarK = ixr.k(2, ixr.l(0, zr00VarS.d.length));
                int i3 = aVarK.b;
                int i4 = aVarK.c;
                int i5 = aVarK.d;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!Intrinsics.f(obj, zr00VarS.d[i3])) {
                            if (i3 == i4) {
                                zr00VarN = zr00VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            zr00VarN = zr00VarS.k(i3, t2qVar);
                            break;
                        }
                    }
                } else {
                    zr00VarN = zr00VarS;
                    break;
                }
            } else {
                zr00VarN = zr00VarS.n(i, obj, i2 + 5, t2qVar);
            }
            return q(zr00VarS, zr00VarN, iT, iF, t2qVar.c);
        }
        return this;
    }

    public final zr00 o(int i, Object obj, Object obj2, int i2, t2q t2qVar) {
        t2q t2qVar2;
        zr00 zr00VarO;
        int iF = 1 << ha20.f(i, i2);
        if (h(iF)) {
            int iF2 = f(iF);
            return (Intrinsics.f(obj, this.d[iF2]) && Intrinsics.f(obj2, x(iF2))) ? p(iF2, iF, t2qVar) : this;
        }
        if (!i(iF)) {
            return this;
        }
        int iT = t(iF);
        zr00 zr00VarS = s(iT);
        if (i2 == 30) {
            a aVarK = ixr.k(2, ixr.l(0, zr00VarS.d.length));
            int i3 = aVarK.b;
            int i4 = aVarK.c;
            int i5 = aVarK.d;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!Intrinsics.f(obj, zr00VarS.d[i3]) || !Intrinsics.f(obj2, zr00VarS.x(i3))) {
                        if (i3 == i4) {
                            zr00VarO = zr00VarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        zr00VarO = zr00VarS.k(i3, t2qVar);
                        break;
                    }
                }
            } else {
                zr00VarO = zr00VarS;
                break;
            }
            t2qVar2 = t2qVar;
        } else {
            t2qVar2 = t2qVar;
            zr00VarO = zr00VarS.o(i, obj, obj2, i2 + 5, t2qVar2);
        }
        return q(zr00VarS, zr00VarO, iT, iF, t2qVar2.c);
    }

    public final zr00 p(int i, int i2, t2q t2qVar) {
        t2qVar.i(t2qVar.g - 1);
        t2qVar.e = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != t2qVar.c) {
            return new zr00(i2 ^ this.a, this.b, ha20.h(i, objArr), t2qVar.c);
        }
        this.d = ha20.h(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final zr00 q(zr00 zr00Var, zr00 zr00Var2, int i, int i2, c56 c56Var) {
        c56 c56Var2 = this.c;
        if (zr00Var2 != null) {
            return (c56Var2 == c56Var || zr00Var != zr00Var2) ? r(i, zr00Var2, c56Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (c56Var2 != c56Var) {
            return new zr00(this.a, this.b ^ i2, ha20.i(i, objArr), c56Var);
        }
        this.d = ha20.i(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final zr00 r(int i, zr00 zr00Var, c56 c56Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && zr00Var.d.length == 2 && zr00Var.b == 0) {
            zr00Var.a = this.b;
            return zr00Var;
        }
        if (this.c == c56Var) {
            objArr[i] = zr00Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = zr00Var;
        return new zr00(this.a, this.b, objArrCopyOf, c56Var);
    }

    public final zr00 s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (zr00) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cf, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
    
        r13.c = w(r11, r4, (defpackage.zr00) r13.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.uf3 u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zr00.u(int, int, java.lang.Object, java.lang.Object):uf3");
    }

    public final zr00 v(int i, int i2, Object obj) {
        zr00 zr00VarV;
        int iF = 1 << ha20.f(i, i2);
        if (h(iF)) {
            int iF2 = f(iF);
            if (!Intrinsics.f(obj, this.d[iF2])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new zr00(this.a ^ iF, this.b, ha20.h(iF2, objArr), null);
            }
        } else {
            if (!i(iF)) {
                return this;
            }
            int iT = t(iF);
            zr00 zr00VarS = s(iT);
            if (i2 == 30) {
                a aVarK = ixr.k(2, ixr.l(0, zr00VarS.d.length));
                int i3 = aVarK.b;
                int i4 = aVarK.c;
                int i5 = aVarK.d;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!Intrinsics.f(obj, zr00VarS.d[i3])) {
                            if (i3 == i4) {
                                zr00VarV = zr00VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = zr00VarS.d;
                            if (objArr2.length != 2) {
                                zr00VarV = new zr00(0, 0, ha20.h(i3, objArr2), null);
                                break;
                            }
                            zr00VarV = null;
                            break;
                        }
                    }
                } else {
                    zr00VarV = zr00VarS;
                    break;
                }
            } else {
                zr00VarV = zr00VarS.v(i, i2 + 5, obj);
            }
            if (zr00VarV != null) {
                return zr00VarS != zr00VarV ? w(iT, iF, zr00VarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new zr00(this.a, this.b ^ iF, ha20.i(iT, objArr3), null);
            }
        }
        return null;
    }

    public final zr00 w(int i, int i2, zr00 zr00Var) {
        Object[] objArr = zr00Var.d;
        if (objArr.length != 2 || zr00Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = zr00Var;
            return new zr00(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            zr00Var.a = this.b;
            return zr00Var;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        t52.d(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        t52.d(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new zr00(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
