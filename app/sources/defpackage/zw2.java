package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zw2 implements c7c {
    public final lop a;
    public final t6 b;
    public final boolean c;
    public final ir5 d;
    public byte e;
    public e7c f;
    public ax2 g;
    public long h;
    public ql4[] i;
    public long j;
    public ql4 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public zw2(int i, ir5 ir5Var) {
        this.d = ir5Var;
        this.c = (i & 1) == 0;
        this.a = new lop(12);
        this.b = new t6();
        this.f = new vs5();
        this.i = new ql4[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x011c  */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        boolean z;
        int i;
        ql4 ql4Var;
        long j;
        int i2;
        ql4 ql4Var2;
        int i3 = 0;
        if (this.j != -1) {
            long position = d7cVar.getPosition();
            long j2 = this.j;
            if (j2 < position || j2 > 262144 + position) {
                s5dVar.b = j2;
                z = true;
            } else {
                d7cVar.H((int) (j2 - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        if (z) {
            return 1;
        }
        byte b = this.e;
        int i4 = 4;
        ql4 ql4Var3 = null;
        t6 t6Var = this.b;
        int i5 = 2;
        lop lopVar = this.a;
        switch (b) {
            case 0:
                if (!b(d7cVar)) {
                    throw ParserException.a("AVI Header List not found", null);
                }
                d7cVar.H(12);
                this.e = (byte) 1;
                return 0;
            case 1:
                d7cVar.readFully(lopVar.a, 0, 12);
                lopVar.M(0);
                t6Var.a = lopVar.o();
                t6Var.b = lopVar.o();
                t6Var.c = 0;
                if (t6Var.a != 1414744396) {
                    throw ParserException.a("LIST expected, found: " + t6Var.a, null);
                }
                int iO = lopVar.o();
                t6Var.c = iO;
                if (iO == 1819436136) {
                    this.l = t6Var.b;
                    this.e = (byte) 2;
                    return 0;
                }
                throw ParserException.a("hdrl expected, found: " + t6Var.c, null);
            case 2:
                int i6 = this.l - 4;
                lop lopVar2 = new lop(i6);
                d7cVar.readFully(lopVar2.a, 0, i6);
                cfi cfiVarB = cfi.b(1819436136, lopVar2);
                int i7 = cfiVarB.b;
                if (i7 != 1819436136) {
                    throw ParserException.a("Unexpected header list type " + i7, null);
                }
                ax2 ax2Var = (ax2) cfiVarB.a(ax2.class);
                if (ax2Var == null) {
                    throw ParserException.a("AviHeader not found", null);
                }
                this.g = ax2Var;
                this.h = ((long) ax2Var.c) * ((long) ax2Var.a);
                ArrayList arrayList = new ArrayList();
                ofg ofgVarListIterator = cfiVarB.a.listIterator(0);
                int i8 = 0;
                while (ofgVarListIterator.hasNext()) {
                    xw2 xw2Var = (xw2) ofgVarListIterator.next();
                    if (xw2Var.getType() == 1819440243) {
                        cfi cfiVar = (cfi) xw2Var;
                        int i9 = i8 + 1;
                        bx2 bx2Var = (bx2) cfiVar.a(bx2.class);
                        bcx bcxVar = (bcx) cfiVar.a(bcx.class);
                        if (bx2Var == null) {
                            sm30.I("AviExtractor", "Missing Stream Header");
                        } else {
                            if (bcxVar == null) {
                                sm30.I("AviExtractor", "Missing Stream Format");
                            } else {
                                long j3 = bx2Var.d;
                                long j4 = ((long) bx2Var.b) * 1000000;
                                i = i9;
                                long j5 = bx2Var.c;
                                String str = va20.a;
                                long jX = va20.X(j3, j4, j5, RoundingMode.DOWN);
                                a aVar = bcxVar.a;
                                nud nudVarA = aVar.a();
                                nudVarA.a = Integer.toString(i8);
                                int i10 = bx2Var.e;
                                if (i10 != 0) {
                                    nudVarA.p = i10;
                                }
                                ecx ecxVar = (ecx) cfiVar.a(ecx.class);
                                if (ecxVar != null) {
                                    nudVarA.b = ecxVar.a;
                                }
                                int iH = b4l.h(aVar.p);
                                if (iH == 1 || iH == i5) {
                                    jbz jbzVarI = this.f.I(i8, iH);
                                    a aVar2 = new a(nudVarA);
                                    jbzVarI.d(aVar2);
                                    jbzVarI.f(jX);
                                    this.h = Math.max(this.h, jX);
                                    ql4Var = new ql4(i8, bx2Var, jbzVarI, b4l.a(aVar2.p, aVar2.l));
                                } else {
                                    ql4Var = null;
                                }
                            }
                            if (ql4Var != null) {
                                arrayList.add(ql4Var);
                            }
                            i8 = i;
                        }
                        i = i9;
                        ql4Var = null;
                        if (ql4Var != null) {
                            arrayList.add(ql4Var);
                        }
                        i8 = i;
                    }
                    i3 = 0;
                    i5 = 2;
                }
                int i11 = i3;
                this.i = (ql4[]) arrayList.toArray(new ql4[i11]);
                this.f.E();
                this.e = (byte) 3;
                return i11;
            case 3:
                if (this.m != -1) {
                    long position2 = d7cVar.getPosition();
                    long j6 = this.m;
                    if (position2 != j6) {
                        this.j = j6;
                        return 0;
                    }
                }
                d7cVar.J(lopVar.a, 0, 12);
                d7cVar.l();
                lopVar.M(0);
                t6Var.a = lopVar.o();
                t6Var.b = lopVar.o();
                t6Var.c = 0;
                int iO2 = lopVar.o();
                int i12 = t6Var.a;
                if (i12 == 1179011410) {
                    d7cVar.H(12);
                    return 0;
                }
                if (i12 != 1414744396 || iO2 != 1769369453) {
                    this.j = d7cVar.getPosition() + ((long) t6Var.b) + 8;
                    return 0;
                }
                long position3 = d7cVar.getPosition();
                this.m = position3;
                this.n = position3 + ((long) t6Var.b) + 8;
                if (!this.p) {
                    ax2 ax2Var2 = this.g;
                    ax2Var2.getClass();
                    if ((ax2Var2.b & 16) == 16) {
                        this.e = (byte) 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.m(new yw2(this.h));
                    this.p = true;
                }
                this.j = d7cVar.getPosition() + 12;
                this.e = (byte) 6;
                return 0;
            case 4:
                d7cVar.readFully(lopVar.a, 0, 8);
                lopVar.M(0);
                int iO3 = lopVar.o();
                int iO4 = lopVar.o();
                if (iO3 != 829973609) {
                    this.j = d7cVar.getPosition() + ((long) iO4);
                    return 0;
                }
                this.e = (byte) 5;
                this.o = iO4;
                return 0;
            case 5:
                lop lopVar3 = new lop(this.o);
                d7cVar.readFully(lopVar3.a, 0, this.o);
                if (lopVar3.a() < 16) {
                    j = 0;
                } else {
                    int i13 = lopVar3.b;
                    lopVar3.N(8);
                    long jO = lopVar3.o();
                    long j7 = this.m;
                    j = jO > j7 ? 0L : j7 + 8;
                    lopVar3.M(i13);
                }
                while (lopVar3.a() >= 16) {
                    int iO5 = lopVar3.o();
                    int iO6 = lopVar3.o();
                    long jO2 = ((long) lopVar3.o()) + j;
                    lopVar3.N(i4);
                    ql4[] ql4VarArr = this.i;
                    int length = ql4VarArr.length;
                    int i14 = 0;
                    while (true) {
                        if (i14 < length) {
                            ql4Var2 = ql4VarArr[i14];
                            if (ql4Var2.c != iO5 && ql4Var2.d != iO5) {
                                i14++;
                            }
                        } else {
                            ql4Var2 = null;
                        }
                    }
                    if (ql4Var2 != null) {
                        boolean z2 = (iO6 & 16) == 16;
                        if (ql4Var2.m == -1) {
                            ql4Var2.m = jO2;
                        }
                        if (z2 || ql4Var2.f) {
                            int i15 = ql4Var2.l;
                            int[] iArrCopyOf = ql4Var2.o;
                            if (i15 == iArrCopyOf.length) {
                                long[] jArr = ql4Var2.n;
                                ql4Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = ql4Var2.o;
                                iArrCopyOf = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                ql4Var2.o = iArrCopyOf;
                            }
                            long[] jArr2 = ql4Var2.n;
                            int i16 = ql4Var2.l;
                            jArr2[i16] = jO2;
                            iArrCopyOf[i16] = ql4Var2.k;
                            ql4Var2.l = i16 + 1;
                        }
                        ql4Var2.k++;
                    }
                    i4 = 4;
                }
                for (ql4 ql4Var4 : this.i) {
                    ql4Var4.n = Arrays.copyOf(ql4Var4.n, ql4Var4.l);
                    ql4Var4.o = Arrays.copyOf(ql4Var4.o, ql4Var4.l);
                    if (ql4Var4.f && ql4Var4.a.f != 0 && (i2 = ql4Var4.l) > 0) {
                        ql4Var4.g = i2;
                    }
                }
                this.p = true;
                int length2 = this.i.length;
                e7c e7cVar = this.f;
                long j8 = this.h;
                if (length2 == 0) {
                    e7cVar.m(new yw2(j8));
                } else {
                    e7cVar.m(new yw2(this, j8, (byte) 0));
                }
                this.e = (byte) 6;
                this.j = this.m;
                return 0;
            case 6:
                if (d7cVar.getPosition() >= this.n) {
                    return -1;
                }
                ql4 ql4Var5 = this.k;
                if (ql4Var5 != null) {
                    jbz jbzVar = ql4Var5.b;
                    int i17 = ql4Var5.i;
                    int iC = i17 - jbzVar.c(d7cVar, i17, false);
                    ql4Var5.i = iC;
                    boolean z3 = iC == 0;
                    if (z3) {
                        if (ql4Var5.h > 0) {
                            int i18 = ql4Var5.j;
                            jbzVar.a((ql4Var5.e * ((long) i18)) / ((long) ql4Var5.g), (ql4Var5.f || Arrays.binarySearch(ql4Var5.o, i18) >= 0) ? 1 : 0, ql4Var5.h, 0, null);
                        }
                        ql4Var5.j++;
                    }
                    if (z3) {
                        this.k = null;
                    }
                    return 0;
                }
                if ((d7cVar.getPosition() & 1) == 1) {
                    d7cVar.H(1);
                }
                d7cVar.J(lopVar.a, 0, 12);
                lopVar.M(0);
                int iO7 = lopVar.o();
                if (iO7 == 1414744396) {
                    lopVar.M(8);
                    d7cVar.H(lopVar.o() == 1769369453 ? 12 : 8);
                    d7cVar.l();
                    return 0;
                }
                int iO8 = lopVar.o();
                if (iO7 == 1263424842) {
                    this.j = d7cVar.getPosition() + ((long) iO8) + 8;
                    return 0;
                }
                d7cVar.H(8);
                d7cVar.l();
                for (ql4 ql4Var6 : this.i) {
                    if (ql4Var6.c == iO7 || ql4Var6.d == iO7) {
                        ql4Var3 = ql4Var6;
                        if (ql4Var3 == null) {
                            this.j = d7cVar.getPosition() + ((long) iO8);
                            return 0;
                        }
                        ql4Var3.h = iO8;
                        ql4Var3.i = iO8;
                        this.k = ql4Var3;
                        return 0;
                    }
                }
                if (ql4Var3 == null) {
                    this.j = d7cVar.getPosition() + ((long) iO8);
                    return 0;
                }
                ql4Var3.h = iO8;
                ql4Var3.i = iO8;
                this.k = ql4Var3;
                return 0;
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        lop lopVar = this.a;
        d7cVar.J(lopVar.a, 0, 12);
        lopVar.M(0);
        if (lopVar.o() == 1179011410) {
            lopVar.N(4);
            if (lopVar.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (ql4 ql4Var : this.i) {
            if (ql4Var.l == 0) {
                ql4Var.j = 0;
            } else {
                ql4Var.j = ql4Var.o[va20.f(ql4Var.n, j, true)];
            }
        }
        if (j != 0) {
            this.e = (byte) 6;
        } else if (this.i.length == 0) {
            this.e = (byte) 0;
        } else {
            this.e = (byte) 3;
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.e = (byte) 0;
        if (this.c) {
            e7cVar = new rc2(e7cVar, this.d);
        }
        this.f = e7cVar;
        this.j = -1L;
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
