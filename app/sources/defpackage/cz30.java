package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cz30 implements zy30 {
    public final mxt a;
    public long e;
    public String g;
    public xs30 h;
    public bz30 i;
    public boolean j;
    public boolean l;
    public final boolean[] f = new boolean[3];
    public final ujl b = new ujl(7, (byte) 1);
    public final ujl c = new ujl(8, (byte) 1);
    public final ujl d = new ujl(6, (byte) 1);
    public long k = -9223372036854775807L;
    public final rd50 m = new rd50();

    public cz30(mxt mxtVar) {
        this.a = mxtVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.zy30
    public final void b(boolean z) {
        i150.c(this.h);
        int i = vi50.a;
        if (z) {
            char c = 0;
            ((uy2) this.a.d).t(0);
            bz30 bz30Var = this.i;
            long j = this.e;
            boolean z2 = bz30Var.k;
            boolean z3 = bz30Var.j;
            int i2 = bz30Var.d;
            if (i2 == 5 || (z2 && i2 == 1)) {
                c = 1;
            }
            boolean z4 = (z3 ? 1 : 0) | c;
            bz30Var.j = z4;
            bz30Var.e = j;
            long j2 = bz30Var.i;
            if (j2 != -9223372036854775807L) {
                bz30Var.a.c(j2, z4 ? 1 : 0, (int) (j - bz30Var.h), 0, null);
            }
            bz30Var.g = false;
        }
    }

    @Override // defpackage.zy30
    public final void c() {
        this.e = 0L;
        this.l = false;
        this.k = -9223372036854775807L;
        cm60.Q(this.f);
        this.b.f();
        this.c.f();
        this.d.f();
        ((uy2) this.a.d).t(0);
        bz30 bz30Var = this.i;
        if (bz30Var != null) {
            bz30Var.g = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:51:0x021e  */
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
    @Override // defpackage.zy30
    public final void d(rd50 rd50Var) {
        ujl ujlVar;
        ujl ujlVar2;
        ujl ujlVar3;
        int i;
        byte[] bArr;
        int i2;
        byte[] bArr2;
        int i3;
        int i4;
        long j;
        long j2;
        boolean z;
        int i5;
        uy2 uy2Var = (uy2) this.a.d;
        i150.c(this.h);
        int i6 = vi50.a;
        int i7 = rd50Var.b;
        int i8 = rd50Var.c;
        byte[] bArr3 = rd50Var.a;
        this.e += (long) rd50Var.n();
        this.h.b(rd50Var.n(), rd50Var);
        while (true) {
            int iH = cm60.H(bArr3, i7, i8, this.f);
            ujlVar = this.d;
            ujlVar2 = this.b;
            ujlVar3 = this.c;
            if (iH == i8) {
                break;
            }
            int i9 = iH + 3;
            int i10 = bArr3[i9] & 31;
            int i11 = iH - i7;
            if (i11 > 0) {
                if (!this.j) {
                    ujlVar2.e(bArr3, i7, iH);
                    ujlVar3.e(bArr3, i7, iH);
                }
                ujlVar.e(bArr3, i7, iH);
            }
            int i12 = i8 - iH;
            long j3 = this.e - ((long) i12);
            int i13 = i11 < 0 ? -i11 : 0;
            long j4 = this.k;
            if (this.j) {
                i2 = i8;
                bArr2 = bArr3;
                i3 = i9;
                i4 = i10;
                j = j3;
                j2 = j4;
            } else {
                ujlVar2.h(i13);
                ujlVar3.h(i13);
                boolean z2 = this.j;
                boolean z3 = ujlVar2.c;
                if (z2) {
                    i2 = i8;
                    bArr2 = bArr3;
                    i3 = i9;
                    i4 = i10;
                    j = j3;
                    j2 = j4;
                    if (z3) {
                        tq50 tq50VarO = cm60.O(ujlVar2.d, 4, ujlVar2.e);
                        int i14 = tq50VarO.m;
                        uy2Var.getClass();
                        i150.f(i14 >= 0);
                        uy2Var.a = i14;
                        uy2Var.t(i14);
                        this.i.b.append(tq50VarO.d, tq50VarO);
                        ujlVar2.f();
                    } else if (ujlVar3.c) {
                        xb4 xb4Var = new xb4(ujlVar3.d, 4, ujlVar3.e);
                        int iE = xb4Var.E();
                        xb4Var.E();
                        xb4Var.y();
                        xb4Var.D();
                        this.i.c.append(iE, new wku(iE));
                        ujlVar3.f();
                    }
                } else if (z3 && ujlVar3.c) {
                    ArrayList arrayList = new ArrayList();
                    i3 = i9;
                    arrayList.add(Arrays.copyOf(ujlVar2.d, ujlVar2.e));
                    arrayList.add(Arrays.copyOf(ujlVar3.d, ujlVar3.e));
                    i2 = i8;
                    tq50 tq50VarO2 = cm60.O(ujlVar2.d, 4, ujlVar2.e);
                    int i15 = tq50VarO2.m;
                    bArr2 = bArr3;
                    j = j3;
                    xb4 xb4Var2 = new xb4(ujlVar3.d, 4, ujlVar3.e);
                    int iE2 = xb4Var2.E();
                    xb4Var2.E();
                    xb4Var2.y();
                    xb4Var2.D();
                    wku wkuVar = new wku(iE2);
                    int i16 = tq50VarO2.a;
                    int i17 = tq50VarO2.b;
                    int i18 = tq50VarO2.c;
                    byte[] bArr4 = i250.a;
                    i4 = i10;
                    String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
                    xs30 xs30Var = this.h;
                    r570 r570Var = new r570();
                    j2 = j4;
                    r570Var.a = this.g;
                    r570Var.a("video/mp2t");
                    r570Var.c("video/avc");
                    r570Var.i = str;
                    r570Var.s = tq50VarO2.e;
                    r570Var.t = tq50VarO2.f;
                    r570Var.z = new ur60(tq50VarO2.j, tq50VarO2.k, tq50VarO2.l, null, tq50VarO2.h + 8, tq50VarO2.i + 8);
                    r570Var.w = tq50VarO2.g;
                    r570Var.o = arrayList;
                    r570Var.n = i15;
                    xs30Var.f(new r670(r570Var));
                    this.j = true;
                    uy2Var.getClass();
                    i150.f(i15 >= 0);
                    uy2Var.a = i15;
                    uy2Var.t(i15);
                    this.i.b.append(tq50VarO2.d, tq50VarO2);
                    this.i.c.append(iE2, wkuVar);
                    ujlVar2.f();
                    ujlVar3.f();
                } else {
                    i2 = i8;
                    bArr2 = bArr3;
                    i3 = i9;
                    i4 = i10;
                    j = j3;
                    j2 = j4;
                }
            }
            if (ujlVar.h(i13)) {
                int iJ = cm60.J(ujlVar.e, ujlVar.d);
                byte[] bArr5 = ujlVar.d;
                rd50 rd50Var2 = this.m;
                rd50Var2.h(iJ, bArr5);
                rd50Var2.j(4);
                uy2Var.s(j2, rd50Var2);
            }
            bz30 bz30Var = this.i;
            boolean z4 = this.j;
            if (bz30Var.d != 9) {
                uy2Var = uy2Var;
                z = true;
            } else {
                if (z4 && bz30Var.g) {
                    long j5 = bz30Var.e;
                    int i19 = i12 + ((int) (j - j5));
                    long j6 = bz30Var.i;
                    if (j6 != -9223372036854775807L) {
                        bz30Var.a.c(j6, bz30Var.j ? 1 : 0, (int) (j5 - bz30Var.h), i19, null);
                    }
                }
                bz30Var.h = bz30Var.e;
                bz30Var.i = bz30Var.f;
                bz30Var.j = false;
                z = true;
                bz30Var.g = true;
            }
            boolean z5 = bz30Var.k;
            boolean z6 = bz30Var.j;
            int i20 = bz30Var.d;
            if (i20 != 5 && (!z5 || i20 != z)) {
                z = false;
            }
            boolean z7 = z | z6;
            bz30Var.j = z7;
            if (z7) {
                this.l = false;
            }
            long j7 = this.k;
            if (this.j) {
                i5 = i4;
            } else {
                i5 = i4;
                ujlVar2.g(i5);
                ujlVar3.g(i5);
            }
            ujlVar.g(i5);
            bz30 bz30Var2 = this.i;
            boolean z8 = this.l;
            bz30Var2.d = i5;
            bz30Var2.f = j7;
            bz30Var2.e = j;
            bz30Var2.k = z8;
            uy2Var = uy2Var;
            i7 = i3;
            i8 = i2;
            bArr3 = bArr2;
        }
        int i21 = i8;
        byte[] bArr6 = bArr3;
        if (this.j) {
            i = i21;
            bArr = bArr6;
        } else {
            i = i21;
            bArr = bArr6;
            ujlVar2.e(bArr, i7, i);
            ujlVar3.e(bArr, i7, i);
        }
        ujlVar.e(bArr, i7, i);
    }

    @Override // defpackage.zy30
    public final void h(int i, long j) {
        this.k = j;
        int i2 = i & 2;
        this.l = (i2 != 0) | this.l;
    }

    @Override // defpackage.zy30
    public final void i(es30 es30Var, a010 a010Var) {
        a010Var.c();
        a010Var.d();
        this.g = a010Var.e;
        a010Var.d();
        xs30 xs30VarV = es30Var.v(a010Var.d, 2);
        this.h = xs30VarV;
        this.i = new bz30(xs30VarV);
        this.a.E(es30Var, a010Var);
    }
}
