package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zgf implements f0a {
    public final tnt a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public jbz j;
    public ygf k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final ujl d = new ujl(7, (byte) 0);
    public final ujl e = new ujl(8, (byte) 0);
    public final ujl f = new ujl(6, (byte) 0);
    public long m = -9223372036854775807L;
    public final lop o = new lop();

    public zgf(tnt tntVar, boolean z, boolean z2) {
        this.a = tntVar;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.f0a
    public final void a(lop lopVar) {
        int i;
        this.j.getClass();
        String str = va20.a;
        int i2 = lopVar.b;
        int i3 = lopVar.c;
        byte[] bArr = lopVar.a;
        this.g += (long) lopVar.a();
        this.j.g(lopVar.a(), lopVar);
        while (true) {
            int iZ = kf60.z(bArr, i2, i3, this.h);
            if (iZ == i3) {
                c(bArr, i2, i3);
                return;
            }
            int i4 = bArr[iZ + 3] & 31;
            if (iZ <= 0 || bArr[iZ - 1] != 0) {
                i = 3;
            } else {
                iZ--;
                i = 4;
            }
            int i5 = iZ;
            int i6 = i;
            int i7 = i5 - i2;
            if (i7 > 0) {
                c(bArr, i2, i5);
            }
            int i8 = i3 - i5;
            long j = this.g - ((long) i8);
            b(j, i8, i7 < 0 ? -i7 : 0, this.m);
            d(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0202  */
    /* JADX WARN: Code duplicated, block: B:92:0x023f  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(long j, int i, int i2, long j2) {
        long j3;
        int i3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        uy2 uy2Var = (uy2) this.a.d;
        if (!this.l || this.k.c) {
            ujl ujlVar = this.d;
            ujlVar.b(i2);
            ujl ujlVar2 = this.e;
            ujlVar2.b(i2);
            boolean z4 = this.l;
            boolean z5 = ujlVar.c;
            if (z4) {
                if (z5) {
                    bkl bklVarN = kf60.N(ujlVar.d, 3, ujlVar.e);
                    uy2Var.m(bklVarN.s);
                    this.k.d.append(bklVarN.d, bklVarN);
                    ujlVar.c();
                } else if (ujlVar2.c) {
                    mop mopVar = new mop(ujlVar2.d, 4, ujlVar2.e);
                    int iF = mopVar.f();
                    int iF2 = mopVar.f();
                    mopVar.i();
                    this.k.e.append(iF, new akl(iF, iF2, mopVar.d()));
                    ujlVar2.c();
                }
            } else if (z5 && ujlVar2.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(ujlVar.d, ujlVar.e));
                arrayList.add(Arrays.copyOf(ujlVar2.d, ujlVar2.e));
                bkl bklVarN2 = kf60.N(ujlVar.d, 3, ujlVar.e);
                int i8 = bklVarN2.s;
                mop mopVar2 = new mop(ujlVar2.d, 4, ujlVar2.e);
                int iF3 = mopVar2.f();
                int iF4 = mopVar2.f();
                mopVar2.i();
                akl aklVar = new akl(iF3, iF4, mopVar2.d());
                int i9 = bklVarN2.a;
                int i10 = bklVarN2.b;
                int i11 = bklVarN2.c;
                byte[] bArr = gs4.a;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11));
                jbz jbzVar = this.j;
                nud nudVar = new nud();
                nudVar.a = this.i;
                nudVar.n = b4l.n("video/mp2t");
                nudVar.o = b4l.n("video/avc");
                nudVar.k = str;
                nudVar.v = bklVarN2.e;
                nudVar.w = bklVarN2.f;
                nudVar.G = new xz4(bklVarN2.p, bklVarN2.q, bklVarN2.r, null, bklVarN2.h + 8, bklVarN2.i + 8);
                nudVar.D = bklVarN2.g;
                nudVar.r = arrayList;
                nudVar.q = i8;
                yjx.s(nudVar, jbzVar);
                this.l = true;
                uy2Var.m(i8);
                this.k.d.append(bklVarN2.d, bklVarN2);
                this.k.e.append(iF3, aklVar);
                ujlVar.c();
                ujlVar2.c();
            }
        }
        ujl ujlVar3 = this.f;
        if (ujlVar3.b(i2)) {
            int iU = kf60.U(ujlVar3.e, ujlVar3.d);
            byte[] bArr2 = ujlVar3.d;
            lop lopVar = this.o;
            lopVar.K(iU, bArr2);
            lopVar.M(4);
            uy2Var.a(j2, lopVar);
        }
        ygf ygfVar = this.k;
        boolean z6 = this.l;
        if (ygfVar.i == 9) {
            if (z6 && ygfVar.o) {
                j3 = ygfVar.j;
                i3 = i + ((int) (j - j3));
                j4 = ygfVar.q;
                if (j4 != -9223372036854775807L) {
                    j5 = ygfVar.p;
                    if (j3 != j5) {
                        ygfVar.a.a(j4, ygfVar.r ? 1 : 0, (int) (j3 - j5), i3, null);
                    }
                }
            }
            ygfVar.p = ygfVar.j;
            ygfVar.q = ygfVar.l;
            ygfVar.r = false;
            ygfVar.o = true;
        } else if (ygfVar.c) {
            xgf xgfVar = ygfVar.n;
            xgf xgfVar2 = ygfVar.m;
            if (xgfVar.a) {
                if (xgfVar2.a) {
                    bkl bklVar = xgfVar.c;
                    bklVar.getClass();
                    bkl bklVar2 = xgfVar2.c;
                    bklVar2.getClass();
                    int i12 = bklVar2.m;
                    if (xgfVar.f != xgfVar2.f || xgfVar.g != xgfVar2.g || xgfVar.h != xgfVar2.h || ((xgfVar.i && xgfVar2.i && xgfVar.j != xgfVar2.j) || (((i5 = xgfVar.d) != (i6 = xgfVar2.d) && (i5 == 0 || i6 == 0)) || (((i7 = bklVar.m) == 0 && i12 == 0 && (xgfVar.m != xgfVar2.m || xgfVar.n != xgfVar2.n)) || ((i7 == 1 && i12 == 1 && (xgfVar.o != xgfVar2.o || xgfVar.p != xgfVar2.p)) || (z3 = xgfVar.k) != xgfVar2.k || (z3 && xgfVar.l != xgfVar2.l)))))) {
                        if (z6) {
                            j3 = ygfVar.j;
                            i3 = i + ((int) (j - j3));
                            j4 = ygfVar.q;
                            if (j4 != -9223372036854775807L) {
                                j5 = ygfVar.p;
                                if (j3 != j5) {
                                    ygfVar.a.a(j4, ygfVar.r ? 1 : 0, (int) (j3 - j5), i3, null);
                                }
                            }
                        }
                        ygfVar.p = ygfVar.j;
                        ygfVar.q = ygfVar.l;
                        ygfVar.r = false;
                        ygfVar.o = true;
                    }
                } else {
                    if (z6) {
                        j3 = ygfVar.j;
                        i3 = i + ((int) (j - j3));
                        j4 = ygfVar.q;
                        if (j4 != -9223372036854775807L) {
                            j5 = ygfVar.p;
                            if (j3 != j5) {
                                ygfVar.a.a(j4, ygfVar.r ? 1 : 0, (int) (j3 - j5), i3, null);
                            }
                        }
                    }
                    ygfVar.p = ygfVar.j;
                    ygfVar.q = ygfVar.l;
                    ygfVar.r = false;
                    ygfVar.o = true;
                }
            }
        }
        if (ygfVar.b) {
            xgf xgfVar3 = ygfVar.n;
            z = xgfVar3.b && ((i4 = xgfVar3.e) == 7 || i4 == 2);
        } else {
            z = ygfVar.s;
        }
        boolean z7 = ygfVar.r;
        int i13 = ygfVar.i;
        if (i13 == 5) {
            z2 = true;
        } else if (z) {
            z2 = true;
            if (i13 != 1) {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean z8 = z7 | z2;
        ygfVar.r = z8;
        ygfVar.i = 24;
        if (z8) {
            this.n = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139  */
    public final void c(byte[] bArr, int i, int i2) {
        boolean zD;
        boolean zD2;
        boolean z;
        boolean z2;
        int iF;
        int i3;
        int iE;
        int i4;
        int iG;
        int iG2;
        if (!this.l || this.k.c) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        ygf ygfVar = this.k;
        SparseArray sparseArray = ygfVar.e;
        mop mopVar = ygfVar.f;
        if (ygfVar.k) {
            int i5 = i2 - i;
            byte[] bArrCopyOf = ygfVar.g;
            int length = bArrCopyOf.length;
            int i6 = ygfVar.h + i5;
            if (length < i6) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6 * 2);
                ygfVar.g = bArrCopyOf;
            }
            System.arraycopy(bArr, i, bArrCopyOf, ygfVar.h, i5);
            int i7 = ygfVar.h + i5;
            ygfVar.h = i7;
            mopVar.e = ygfVar.g;
            mopVar.b = 0;
            mopVar.c = 0;
            mopVar.a = i7;
            mopVar.d = 0;
            mopVar.a();
            if (mopVar.b(8)) {
                mopVar.i();
                int iE2 = mopVar.e(2);
                mopVar.j(5);
                if (mopVar.c()) {
                    mopVar.f();
                    if (mopVar.c()) {
                        int iF2 = mopVar.f();
                        if (!ygfVar.c) {
                            ygfVar.k = false;
                            xgf xgfVar = ygfVar.n;
                            xgfVar.e = iF2;
                            xgfVar.b = true;
                            return;
                        }
                        if (mopVar.c()) {
                            int iF3 = mopVar.f();
                            if (sparseArray.indexOfKey(iF3) < 0) {
                                ygfVar.k = false;
                                return;
                            }
                            akl aklVar = (akl) sparseArray.get(iF3);
                            SparseArray sparseArray2 = ygfVar.d;
                            int i8 = aklVar.a;
                            boolean z3 = aklVar.b;
                            bkl bklVar = (bkl) sparseArray2.get(i8);
                            boolean z4 = bklVar.j;
                            int i9 = bklVar.n;
                            int i10 = bklVar.l;
                            if (z4) {
                                if (!mopVar.b(2)) {
                                    return;
                                } else {
                                    mopVar.j(2);
                                }
                            }
                            if (mopVar.b(i10)) {
                                int iE3 = mopVar.e(i10);
                                if (!bklVar.k) {
                                    if (mopVar.b(1)) {
                                        zD = mopVar.d();
                                        if (!zD) {
                                            zD2 = false;
                                        } else {
                                            if (!mopVar.b(1)) {
                                                return;
                                            }
                                            zD2 = mopVar.d();
                                            z = true;
                                        }
                                        if (ygfVar.i == 5) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            iF = 0;
                                        } else if (!mopVar.c()) {
                                            return;
                                        } else {
                                            iF = mopVar.f();
                                        }
                                        i3 = bklVar.m;
                                        if (i3 != 0) {
                                            if (mopVar.b(i9)) {
                                                iE = mopVar.e(i9);
                                                if (!z3 && !zD) {
                                                    if (!mopVar.c()) {
                                                        return;
                                                    }
                                                    iG2 = mopVar.g();
                                                    i4 = 0;
                                                }
                                                iG = 0;
                                                xgf xgfVar2 = ygfVar.n;
                                                xgfVar2.c = bklVar;
                                                xgfVar2.d = iE2;
                                                xgfVar2.e = iF2;
                                                xgfVar2.f = iE3;
                                                xgfVar2.g = iF3;
                                                xgfVar2.h = zD;
                                                xgfVar2.i = z;
                                                xgfVar2.j = zD2;
                                                xgfVar2.k = z2;
                                                xgfVar2.l = iF;
                                                xgfVar2.m = iE;
                                                xgfVar2.n = iG2;
                                                xgfVar2.o = i4;
                                                xgfVar2.p = iG;
                                                xgfVar2.a = true;
                                                xgfVar2.b = true;
                                                ygfVar.k = false;
                                            }
                                            return;
                                        }
                                        if (i3 == 1 || bklVar.o) {
                                            iE = 0;
                                        } else {
                                            if (!mopVar.c()) {
                                                return;
                                            }
                                            int iG3 = mopVar.g();
                                            if (!z3 || zD) {
                                                i4 = iG3;
                                                iE = 0;
                                                iG2 = 0;
                                                iG = 0;
                                            } else {
                                                if (!mopVar.c()) {
                                                    return;
                                                }
                                                iG = mopVar.g();
                                                iG2 = 0;
                                                i4 = iG3;
                                                iE = 0;
                                            }
                                        }
                                        xgf xgfVar3 = ygfVar.n;
                                        xgfVar3.c = bklVar;
                                        xgfVar3.d = iE2;
                                        xgfVar3.e = iF2;
                                        xgfVar3.f = iE3;
                                        xgfVar3.g = iF3;
                                        xgfVar3.h = zD;
                                        xgfVar3.i = z;
                                        xgfVar3.j = zD2;
                                        xgfVar3.k = z2;
                                        xgfVar3.l = iF;
                                        xgfVar3.m = iE;
                                        xgfVar3.n = iG2;
                                        xgfVar3.o = i4;
                                        xgfVar3.p = iG;
                                        xgfVar3.a = true;
                                        xgfVar3.b = true;
                                        ygfVar.k = false;
                                        i4 = 0;
                                        iG2 = 0;
                                        iG = 0;
                                        xgf xgfVar4 = ygfVar.n;
                                        xgfVar4.c = bklVar;
                                        xgfVar4.d = iE2;
                                        xgfVar4.e = iF2;
                                        xgfVar4.f = iE3;
                                        xgfVar4.g = iF3;
                                        xgfVar4.h = zD;
                                        xgfVar4.i = z;
                                        xgfVar4.j = zD2;
                                        xgfVar4.k = z2;
                                        xgfVar4.l = iF;
                                        xgfVar4.m = iE;
                                        xgfVar4.n = iG2;
                                        xgfVar4.o = i4;
                                        xgfVar4.p = iG;
                                        xgfVar4.a = true;
                                        xgfVar4.b = true;
                                        ygfVar.k = false;
                                    }
                                    return;
                                }
                                zD = false;
                                zD2 = false;
                                z = zD2;
                                if (ygfVar.i == 5) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    iF = 0;
                                } else if (!mopVar.c()) {
                                    return;
                                } else {
                                    iF = mopVar.f();
                                }
                                i3 = bklVar.m;
                                if (i3 != 0) {
                                    if (i3 == 1) {
                                    }
                                    iE = 0;
                                } else {
                                    if (mopVar.b(i9)) {
                                        return;
                                    }
                                    iE = mopVar.e(i9);
                                    if (!z3) {
                                    }
                                }
                                i4 = 0;
                                iG2 = 0;
                                iG = 0;
                                xgf xgfVar5 = ygfVar.n;
                                xgfVar5.c = bklVar;
                                xgfVar5.d = iE2;
                                xgfVar5.e = iF2;
                                xgfVar5.f = iE3;
                                xgfVar5.g = iF3;
                                xgfVar5.h = zD;
                                xgfVar5.i = z;
                                xgfVar5.j = zD2;
                                xgfVar5.k = z2;
                                xgfVar5.l = iF;
                                xgfVar5.m = iE;
                                xgfVar5.n = iG2;
                                xgfVar5.o = i4;
                                xgfVar5.p = iG;
                                xgfVar5.a = true;
                                xgfVar5.b = true;
                                ygfVar.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void d(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        ygf ygfVar = this.k;
        boolean z = this.n;
        ygfVar.i = i;
        ygfVar.l = j2;
        ygfVar.j = j;
        ygfVar.s = z;
        if (!ygfVar.b || i != 1) {
            if (!ygfVar.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        xgf xgfVar = ygfVar.m;
        ygfVar.m = ygfVar.n;
        ygfVar.n = xgfVar;
        xgfVar.b = false;
        xgfVar.a = false;
        ygfVar.h = 0;
        ygfVar.k = true;
    }

    @Override // defpackage.f0a
    public final void e() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        kf60.v(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        ((uy2) this.a.d).e(0);
        ygf ygfVar = this.k;
        if (ygfVar != null) {
            ygfVar.k = false;
            ygfVar.o = false;
            xgf xgfVar = ygfVar.n;
            xgfVar.b = false;
            xgfVar.a = false;
        }
    }

    @Override // defpackage.f0a
    public final void f() {
        this.j.getClass();
        String str = va20.a;
        ((uy2) this.a.d).e(0);
        b(this.g, 0, 0, this.m);
        d(this.g, 9, this.m);
        b(this.g, 0, 0, this.m);
    }

    @Override // defpackage.f0a
    public final void g(e7c e7cVar, a010 a010Var) {
        a010Var.a();
        a010Var.b();
        this.i = a010Var.e;
        a010Var.b();
        jbz jbzVarI = e7cVar.I(a010Var.d, 2);
        this.j = jbzVarI;
        this.k = new ygf(jbzVarI, this.b, this.c);
        this.a.h(e7cVar, a010Var);
    }

    @Override // defpackage.f0a
    public final void k(int i, long j) {
        this.m = j;
        this.n = ((i & 2) != 0) | this.n;
    }
}
