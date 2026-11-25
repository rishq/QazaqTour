package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wuf {
    public final guh a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final ygl f = new ygl();
    public final c5n g = new c5n();
    public final qgl h = new qgl(10);

    public wuf(guh guhVar) {
        this.a = guhVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    public final void a(long j, boolean z, List list) {
        qgl qglVar;
        long[] jArr;
        o4n o4nVar;
        Object objE;
        Object obj;
        int size = list.size();
        c5n c5nVar = this.g;
        c5n c5nVar2 = c5nVar;
        boolean z2 = true;
        int i = 0;
        while (true) {
            qglVar = this.h;
            if (i >= size) {
                break;
            }
            n7l n7lVar = (n7l) list.get(i);
            if (n7lVar.o) {
                n7lVar.n = new ge(this, n7lVar, (byte) 15);
                if (z2) {
                    cil cilVar = c5nVar2.a;
                    Object[] objArr = cilVar.b;
                    int i2 = cilVar.d;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i3];
                        if (((o4n) obj).c.equals(n7lVar)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    o4nVar = (o4n) obj;
                    if (o4nVar != null) {
                        o4nVar.i = true;
                        o4nVar.d.a(j);
                        if (z) {
                            Object objE2 = qglVar.e(j);
                            if (objE2 == null) {
                                objE2 = new ygl();
                                qglVar.h(j, objE2);
                            }
                            ((ygl) objE2).a(o4nVar);
                        }
                    } else {
                        z2 = false;
                        o4nVar = new o4n(n7lVar);
                        o4nVar.d.a(j);
                        if (z) {
                            objE = qglVar.e(j);
                            if (objE == null) {
                                objE = new ygl();
                                qglVar.h(j, objE);
                            }
                            ((ygl) objE).a(o4nVar);
                        }
                        c5nVar2.a.c(o4nVar);
                    }
                } else {
                    o4nVar = new o4n(n7lVar);
                    o4nVar.d.a(j);
                    if (z) {
                        objE = qglVar.e(j);
                        if (objE == null) {
                            objE = new ygl();
                            qglVar.h(j, objE);
                        }
                        ((ygl) objE).a(o4nVar);
                    }
                    c5nVar2.a.c(o4nVar);
                }
                c5nVar2 = o4nVar;
            }
            i++;
        }
        if (z) {
            long[] jArr2 = qglVar.b;
            Object[] objArr2 = qglVar.c;
            long[] jArr3 = qglVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                int i8 = (i4 << 3) + i7;
                                long j3 = jArr2[i8];
                                ygl yglVar = (ygl) objArr2[i8];
                                cil cilVar2 = c5nVar.a;
                                Object[] objArr3 = cilVar2.b;
                                int i9 = cilVar2.d;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ((o4n) objArr3[i10]).f(j3, yglVar);
                                }
                            }
                            j2 >>= i5;
                            i7++;
                            i5 = i5;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                }
            }
        }
        qglVar.a();
    }

    public final boolean b(dyg dygVar, boolean z) {
        c5n c5nVar = this.g;
        cil cilVar = c5nVar.a;
        if (!c5nVar.a((qjj) dygVar.d, this.a, dygVar, z)) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((o4n) objArr[i2]).e(dygVar, z) || z3;
        }
        Object[] objArr2 = cilVar.b;
        int i3 = cilVar.d;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((o4n) objArr2[i4]).d(dygVar) || z4;
        }
        c5nVar.b(dygVar);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            ygl yglVar = this.f;
            int iH = yglVar.h();
            for (int i5 = 0; i5 < iH; i5++) {
                d((n7l) yglVar.g(i5));
            }
            yglVar.d();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            c5nVar.a.i();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        c5n c5nVar = this.g;
        cil cilVar = c5nVar.a;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            ((o4n) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            c5nVar.a.i();
        }
    }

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
    public final void d(n7l n7lVar) {
        if (this.b) {
            this.e = true;
            this.f.a(n7lVar);
            return;
        }
        c5n c5nVar = this.g;
        ygl yglVar = c5nVar.b;
        yglVar.d();
        yglVar.a(c5nVar);
        while (yglVar.k()) {
            c5n c5nVar2 = (c5n) yglVar.m(yglVar.h() - 1);
            int i = 0;
            while (true) {
                cil cilVar = c5nVar2.a;
                if (i < cilVar.d) {
                    o4n o4nVar = (o4n) cilVar.b[i];
                    if (o4nVar.c.equals(n7lVar)) {
                        c5nVar2.a.l(o4nVar);
                        o4nVar.c();
                    } else {
                        yglVar.a(o4nVar);
                        i++;
                    }
                }
            }
        }
    }
}
