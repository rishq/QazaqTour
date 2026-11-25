package defpackage;

import android.util.SparseArray;
import ch.qos.logback.core.util.FileSize;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oor implements c7c {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public q5d i;
    public e7c j;
    public boolean k;
    public final pvy a = new pvy(0);
    public final lop c = new lop(4096);
    public final SparseArray b = new SparseArray();
    public final mor d = new mor((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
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
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) {
        char c;
        long j;
        ?? r4;
        byte b;
        long jB;
        f0a tgfVar;
        long j2;
        long j3;
        mor morVar = this.d;
        pvy pvyVar = morVar.b;
        this.j.getClass();
        long length = d7cVar.getLength();
        if (length != -1) {
            c = 3;
            if (!morVar.d) {
                lop lopVar = morVar.c;
                if (!morVar.f) {
                    long length2 = d7cVar.getLength();
                    int iMin = (int) Math.min(20000L, length2);
                    long j4 = length2 - ((long) iMin);
                    if (d7cVar.getPosition() != j4) {
                        s5dVar.b = j4;
                        return 1;
                    }
                    lopVar.J(iMin);
                    d7cVar.l();
                    d7cVar.J(lopVar.a, 0, iMin);
                    int i = lopVar.b;
                    for (int i2 = lopVar.c - 4; i2 >= i; i2--) {
                        if (mor.b(i2, lopVar.a) == 442) {
                            lopVar.M(i2 + 4);
                            long jC = mor.c(lopVar);
                            if (jC != -9223372036854775807L) {
                                j3 = jC;
                                morVar.h = j3;
                                morVar.f = true;
                                return 0;
                            }
                        }
                    }
                    j3 = -9223372036854775807L;
                    morVar.h = j3;
                    morVar.f = true;
                    return 0;
                }
                if (morVar.h == -9223372036854775807L) {
                    morVar.a(d7cVar);
                    return 0;
                }
                if (morVar.e) {
                    long j5 = morVar.g;
                    if (j5 == -9223372036854775807L) {
                        morVar.a(d7cVar);
                        return 0;
                    }
                    morVar.i = pvyVar.c(morVar.h) - pvyVar.b(j5);
                    morVar.a(d7cVar);
                    return 0;
                }
                int iMin2 = (int) Math.min(20000L, d7cVar.getLength());
                if (d7cVar.getPosition() != 0) {
                    s5dVar.b = 0L;
                    return 1;
                }
                lopVar.J(iMin2);
                d7cVar.l();
                d7cVar.J(lopVar.a, 0, iMin2);
                int i3 = lopVar.c;
                for (int i4 = lopVar.b; i4 < i3 - 3; i4++) {
                    if (mor.b(i4, lopVar.a) == 442) {
                        lopVar.M(i4 + 4);
                        long jC2 = mor.c(lopVar);
                        if (jC2 != -9223372036854775807L) {
                            j2 = jC2;
                            morVar.g = j2;
                            morVar.e = true;
                            return 0;
                        }
                    }
                }
                j2 = -9223372036854775807L;
                morVar.g = j2;
                morVar.e = true;
                return 0;
            }
        } else {
            c = 3;
        }
        if (this.k) {
            j = 0;
            r4 = 1;
            b = 0;
        } else {
            this.k = true;
            long j6 = morVar.i;
            if (j6 != -9223372036854775807L) {
                j = 0;
                b = 0;
                r4 = 1;
                q5d q5dVar = new q5d(new e0t(), new phm(pvyVar), j6, 1 + j6, 0L, length, 188L, 1000);
                this.i = q5dVar;
                this.j.m((fb3) q5dVar.b);
            } else {
                j = 0;
                r4 = 1;
                b = 0;
                this.j.m(new yw2(j6));
            }
        }
        q5d q5dVar2 = this.i;
        if (q5dVar2 != null && ((gb3) q5dVar2.d) != null) {
            return q5dVar2.a(d7cVar, s5dVar);
        }
        d7cVar.l();
        long jQ = length != -1 ? length - d7cVar.q() : -1L;
        if (jQ != -1 && jQ < 4) {
            g();
            return -1;
        }
        lop lopVar2 = this.c;
        if (!d7cVar.g(lopVar2.a, b, 4, r4)) {
            g();
            return -1;
        }
        lopVar2.M(b);
        int iM = lopVar2.m();
        if (iM == 441) {
            g();
            return -1;
        }
        if (iM == 442) {
            d7cVar.J(lopVar2.a, b, 10);
            lopVar2.M(9);
            d7cVar.H((lopVar2.z() & 7) + 14);
            return b;
        }
        if (iM == 443) {
            d7cVar.J(lopVar2.a, b, 2);
            lopVar2.M(b);
            d7cVar.H(lopVar2.G() + 6);
            return b;
        }
        if (((iM & (-256)) >> 8) != r4) {
            d7cVar.H(r4);
            return b;
        }
        int i5 = iM & 255;
        SparseArray sparseArray = this.b;
        nor norVar = (nor) sparseArray.get(i5);
        if (!this.e) {
            if (norVar == null) {
                if (i5 == 189) {
                    tgfVar = new q6("video/mp2p");
                    this.f = r4;
                    this.h = d7cVar.getPosition();
                } else if ((iM & 224) == 192) {
                    tgfVar = new tcl(b, b, null, "video/mp2p");
                    this.f = r4;
                    this.h = d7cVar.getPosition();
                } else if ((iM & 240) == 224) {
                    tgfVar = new tgf(null, "video/mp2p");
                    this.g = r4;
                    this.h = d7cVar.getPosition();
                } else {
                    tgfVar = null;
                }
                if (tgfVar != null) {
                    tgfVar.g(this.j, new a010(i5, 256));
                    norVar = new nor(tgfVar, this.a);
                    sparseArray.put(i5, norVar);
                }
            }
            if (d7cVar.getPosition() > ((this.f && this.g) ? this.h + 8192 : FileSize.MB_COEFFICIENT)) {
                this.e = r4;
                this.j.E();
            }
        }
        d7cVar.J(lopVar2.a, b, 2);
        lopVar2.M(b);
        int iG = lopVar2.G() + 6;
        if (norVar == null) {
            d7cVar.H(iG);
            return b;
        }
        lopVar2.J(iG);
        d7cVar.readFully(lopVar2.a, b, iG);
        lopVar2.M(6);
        f0a f0aVar = norVar.a;
        xb4 xb4Var = norVar.c;
        lopVar2.k(xb4Var.b, b, 3);
        xb4Var.m(b);
        xb4Var.o(8);
        norVar.d = xb4Var.f();
        norVar.e = xb4Var.f();
        xb4Var.o(6);
        lopVar2.k(xb4Var.b, b, xb4Var.g(8));
        xb4Var.m(b);
        pvy pvyVar2 = norVar.b;
        if (norVar.d) {
            xb4Var.o(4);
            long jG = ((long) xb4Var.g(3)) << 30;
            xb4Var.o(r4);
            long jG2 = jG | ((long) (xb4Var.g(15) << 15));
            xb4Var.o(r4);
            long jG3 = jG2 | ((long) xb4Var.g(15));
            xb4Var.o(r4);
            if (!norVar.f && norVar.e) {
                xb4Var.o(4);
                long jG4 = ((long) xb4Var.g(3)) << 30;
                xb4Var.o(r4);
                long jG5 = jG4 | ((long) (xb4Var.g(15) << 15));
                xb4Var.o(r4);
                long jG6 = ((long) xb4Var.g(15)) | jG5;
                xb4Var.o(r4);
                pvyVar2.b(jG6);
                norVar.f = r4;
            }
            jB = pvyVar2.b(jG3);
        } else {
            jB = j;
        }
        f0aVar.k(4, jB);
        f0aVar.a(lopVar2);
        f0aVar.j();
        lopVar2.L(lopVar2.a.length);
        return b;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        byte[] bArr = new byte[14];
        ym8 ym8Var = (ym8) d7cVar;
        ym8Var.g(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            ym8Var.a(bArr[13] & 7, false);
            ym8Var.g(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        long j3;
        SparseArray sparseArray = this.b;
        pvy pvyVar = this.a;
        synchronized (pvyVar) {
            j3 = pvyVar.b;
        }
        boolean z = j3 == -9223372036854775807L;
        if (!z) {
            long jD = pvyVar.d();
            z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
        }
        if (z) {
            pvyVar.f(j2);
        }
        q5d q5dVar = this.i;
        if (q5dVar != null) {
            q5dVar.c(j2);
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            nor norVar = (nor) sparseArray.valueAt(i);
            norVar.f = false;
            norVar.a.e();
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.j = e7cVar;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((nor) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
