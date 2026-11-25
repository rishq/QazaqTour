package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o4n extends c5n {
    public final n7l c;
    public final ih3 d;
    public final qjj e;
    public w4n f;
    public msq g;
    public boolean h;
    public boolean i;
    public boolean j;

    public o4n(n7l n7lVar) {
        this.c = n7lVar;
        ih3 ih3Var = new ih3();
        ih3Var.c = new long[2];
        this.d = ih3Var;
        this.e = new qjj(2);
        this.i = true;
        this.j = true;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02a4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [n7l] */
    /* JADX WARN: Type inference failed for: r5v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31, types: [n7l] */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [cil] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [cil] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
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
    @Override // defpackage.c5n
    public final boolean a(qjj qjjVar, guh guhVar, dyg dygVar, boolean z) {
        ih3 ih3Var;
        qjj qjjVar2;
        Object obj;
        boolean z2;
        boolean z3;
        msq msqVar;
        boolean z4;
        int i;
        int i2;
        boolean z5;
        boolean zA = super.a(qjjVar, guhVar, dygVar, z);
        ?? T0 = this.c;
        boolean z6 = true;
        if (T0.o) {
            ?? cilVar = 0;
            while (T0 != 0) {
                if (T0 instanceof vsq) {
                    this.f = ln1.w0((vsq) T0, 16);
                } else if ((T0.d & 16) != 0 && (T0 instanceof du8)) {
                    n7l n7lVar = ((du8) T0).q;
                    int i3 = 0;
                    T0 = T0;
                    cilVar = cilVar;
                    while (n7lVar != null) {
                        if ((n7lVar.d & 16) != 0) {
                            i3++;
                            cilVar = cilVar;
                            if (i3 == 1) {
                                T0 = n7lVar;
                            } else {
                                if (cilVar == 0) {
                                    cilVar = new cil(new n7l[16]);
                                }
                                if (T0 != 0) {
                                    cilVar.c(T0);
                                    T0 = 0;
                                }
                                cilVar.c(n7lVar);
                            }
                        }
                        n7lVar = n7lVar.g;
                        T0 = T0;
                        cilVar = cilVar;
                    }
                    if (i3 == 1) {
                    }
                }
                T0 = ln1.t0(cilVar);
            }
            if (this.f != null) {
                int i4 = qjjVar.i();
                int i5 = 0;
                while (true) {
                    ih3Var = this.d;
                    qjjVar2 = this.e;
                    if (i5 >= i4) {
                        break;
                    }
                    long jF = qjjVar.f(i5);
                    ssq ssqVar = (ssq) qjjVar.j(i5);
                    if (ih3Var.f(jF)) {
                        boolean z7 = z6;
                        long j = ssqVar.g;
                        ArrayList arrayList = ssqVar.m;
                        long j2 = ssqVar.c;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            ArrayList arrayList2 = new ArrayList((arrayList == null ? y9a.b : arrayList).size());
                            List list = arrayList == null ? y9a.b : arrayList;
                            int size = list.size();
                            int i6 = 0;
                            while (i6 < size) {
                                uuf uufVar = (uuf) list.get(i6);
                                List list2 = list;
                                int i7 = size;
                                long jC = uufVar.c();
                                if ((((jC & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    long jE = uufVar.e();
                                    w4n w4nVar = this.f;
                                    w4nVar.getClass();
                                    arrayList2.add(new uuf(jE, w4nVar.y(guhVar, jC), uufVar.d(), uufVar.b(), uufVar.a()));
                                }
                                i6++;
                                list = list2;
                                size = i7;
                            }
                            w4n w4nVar2 = this.f;
                            w4nVar2.getClass();
                            long jY = w4nVar2.y(guhVar, j);
                            w4n w4nVar3 = this.f;
                            w4nVar3.getClass();
                            ssq ssqVar2 = new ssq(ssqVar.a, ssqVar.b, w4nVar3.y(guhVar, j2), ssqVar.d, ssqVar.e, ssqVar.f, jY, ssqVar.h, ssqVar.i, arrayList2, ssqVar.j, ssqVar.k, ssqVar.l, ssqVar.n);
                            ssq ssqVar3 = ssqVar.q;
                            if (ssqVar3 == null) {
                                ssqVar3 = ssqVar;
                            }
                            ssqVar2.q = ssqVar3;
                            ssq ssqVar4 = ssqVar.q;
                            if (ssqVar4 != null) {
                                ssqVar = ssqVar4;
                            }
                            ssqVar2.q = ssqVar;
                            qjjVar2.g(jF, ssqVar2);
                        } else {
                            z5 = z7;
                        }
                    } else {
                        z5 = z6;
                    }
                    i5++;
                    z6 = z5;
                    i4 = i4;
                    zA = zA;
                }
                boolean z8 = zA;
                boolean z9 = z6;
                if (qjjVar2.e()) {
                    ih3Var.b = 0;
                    this.a.i();
                    return z9;
                }
                int i8 = ih3Var.b;
                while (true) {
                    i8--;
                    if (-1 >= i8) {
                        break;
                    }
                    if (!qjjVar.b(((long[]) ih3Var.c)[i8]) && i8 < (i2 = ih3Var.b)) {
                        int i9 = i2 - 1;
                        int i10 = i8;
                        while (i10 < i9) {
                            long[] jArr = (long[]) ih3Var.c;
                            int i11 = i10 + 1;
                            jArr[i10] = jArr[i11];
                            i10 = i11;
                        }
                        ih3Var.b--;
                    }
                }
                ArrayList arrayList3 = new ArrayList(qjjVar2.i());
                int i12 = qjjVar2.i();
                for (int i13 = 0; i13 < i12; i13++) {
                    arrayList3.add(qjjVar2.j(i13));
                }
                msq msqVar2 = new msq(arrayList3, dygVar);
                int size2 = arrayList3.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList3.get(i14);
                    if (dygVar.d(((ssq) obj).a)) {
                        break;
                    }
                    i14++;
                }
                ssq ssqVar5 = (ssq) obj;
                if (ssqVar5 != null) {
                    boolean z10 = ssqVar5.d;
                    if (z) {
                        z2 = false;
                        z4 = this.i;
                        if (!z4 && (z10 || ssqVar5.h)) {
                            w4n w4nVar4 = this.f;
                            w4nVar4.getClass();
                            z4 = !a930.J(w4nVar4.d, ssqVar5);
                            this.i = z4;
                        }
                    } else {
                        z2 = false;
                        this.i = false;
                        z4 = false;
                    }
                    boolean z11 = this.h;
                    if (z4 == z11 || !((i = msqVar2.f) == 3 || i == 4 || i == 5)) {
                        int i15 = msqVar2.f;
                        if (i15 == 4 && z11 && !this.j) {
                            msqVar2.f = 3;
                        } else if (i15 == 5 && z4 && z10) {
                            msqVar2.f = 3;
                        }
                    } else {
                        msqVar2.f = z4 ? 4 : 5;
                    }
                } else {
                    z2 = false;
                }
                if (!z8 && msqVar2.f == 3 && (msqVar = this.g) != null) {
                    ?? r1 = msqVar.a;
                    int size3 = r1.size();
                    ?? r5 = msqVar2.a;
                    if (size3 != r5.size()) {
                        z3 = z9;
                        break;
                    }
                    int size4 = r5.size();
                    ?? r6 = z2;
                    while (true) {
                        if (r6 >= size4) {
                            z3 = z2;
                            break;
                        }
                        if (!z1o.d(((ssq) r1.get(r6)).c, ((ssq) r5.get(r6)).c)) {
                            z3 = z9;
                            break;
                        }
                        r6++;
                    }
                } else {
                    z3 = z9;
                    break;
                }
                this.g = msqVar2;
                return z3;
            }
        }
        return true;
    }

    @Override // defpackage.c5n
    public final void b(dyg dygVar) {
        super.b(dygVar);
        msq msqVar = this.g;
        if (msqVar == null) {
            return;
        }
        this.h = this.i;
        List list = msqVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ssq ssqVar = (ssq) list.get(i);
            boolean z = ssqVar.d;
            long j = ssqVar.a;
            boolean zD = dygVar.d(j);
            boolean z2 = this.i;
            if ((!z && !zD) || (!z && !z2)) {
                this.d.i(j);
            }
        }
        this.i = false;
        this.j = msqVar.f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [cil] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [cil] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [n7l] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [n7l] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        cil cilVar = this.a;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            ((o4n) objArr[i2]).c();
        }
        ?? T0 = this.c;
        ?? cilVar2 = 0;
        while (T0 != 0) {
            if (T0 instanceof vsq) {
                ((vsq) T0).m0();
            } else if ((T0.d & 16) != 0 && (T0 instanceof du8)) {
                n7l n7lVar = ((du8) T0).q;
                int i3 = 0;
                cilVar2 = cilVar2;
                T0 = T0;
                while (n7lVar != null) {
                    if ((n7lVar.d & 16) != 0) {
                        i3++;
                        cilVar2 = cilVar2;
                        if (i3 == 1) {
                            T0 = n7lVar;
                        } else {
                            if (cilVar2 == 0) {
                                cilVar2 = new cil(new n7l[16]);
                            }
                            if (T0 != 0) {
                                cilVar2.c(T0);
                                T0 = 0;
                            }
                            cilVar2.c(n7lVar);
                        }
                    }
                    n7lVar = n7lVar.g;
                    cilVar2 = cilVar2;
                    T0 = T0;
                }
                if (i3 == 1) {
                }
            }
            T0 = ln1.t0(cilVar2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean d(dyg dygVar) {
        bvh bvhVar;
        qjj qjjVar = this.e;
        boolean z = false;
        z = false;
        z = false;
        if (!qjjVar.e()) {
            n7l n7lVar = this.c;
            if (n7lVar.o) {
                w4n w4nVar = n7lVar.i;
                if ((w4nVar == null || (bvhVar = w4nVar.p) == null) ? false : bvhVar.J()) {
                    msq msqVar = this.g;
                    msqVar.getClass();
                    w4n w4nVar2 = this.f;
                    w4nVar2.getClass();
                    long j = w4nVar2.d;
                    ?? T0 = n7lVar;
                    ?? cilVar = 0;
                    while (T0 != 0) {
                        if (T0 instanceof vsq) {
                            ((vsq) T0).s(msqVar, nsq.Final, j);
                        } else if ((T0.d & 16) != 0 && (T0 instanceof du8)) {
                            n7l n7lVar2 = ((du8) T0).q;
                            int i = 0;
                            T0 = T0;
                            cilVar = cilVar;
                            while (n7lVar2 != null) {
                                if ((n7lVar2.d & 16) != 0) {
                                    i++;
                                    cilVar = cilVar;
                                    if (i == 1) {
                                        T0 = n7lVar2;
                                    } else {
                                        if (cilVar == 0) {
                                            cilVar = new cil(new n7l[16]);
                                        }
                                        if (T0 != 0) {
                                            cilVar.c(T0);
                                            T0 = 0;
                                        }
                                        cilVar.c(n7lVar2);
                                    }
                                }
                                n7lVar2 = n7lVar2.g;
                                T0 = T0;
                                cilVar = cilVar;
                            }
                            if (i == 1) {
                            }
                        }
                        T0 = ln1.t0(cilVar);
                    }
                    if (n7lVar.o) {
                        cil cilVar2 = this.a;
                        Object[] objArr = cilVar2.b;
                        int i2 = cilVar2.d;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((o4n) objArr[i3]).d(dygVar);
                        }
                    }
                    z = true;
                }
            }
        }
        b(dygVar);
        qjjVar.a();
        this.f = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [n7l] */
    /* JADX WARN: Type inference failed for: r0v3, types: [n7l] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [n7l] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [cil] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [cil] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r6v10, types: [n7l] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [cil] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [cil] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(dyg dygVar, boolean z) {
        bvh bvhVar;
        if (!this.e.e()) {
            ?? T0 = this.c;
            if (T0.o) {
                w4n w4nVar = T0.i;
                if ((w4nVar == null || (bvhVar = w4nVar.p) == null) ? false : bvhVar.J()) {
                    msq msqVar = this.g;
                    msqVar.getClass();
                    w4n w4nVar2 = this.f;
                    w4nVar2.getClass();
                    long j = w4nVar2.d;
                    ?? T1 = T0;
                    ?? cilVar = 0;
                    while (T1 != 0) {
                        if (T1 instanceof vsq) {
                            ((vsq) T1).s(msqVar, nsq.Initial, j);
                        } else if ((T1.d & 16) != 0 && (T1 instanceof du8)) {
                            n7l n7lVar = ((du8) T1).q;
                            int i = 0;
                            T1 = T1;
                            cilVar = cilVar;
                            while (n7lVar != null) {
                                if ((n7lVar.d & 16) != 0) {
                                    i++;
                                    cilVar = cilVar;
                                    if (i == 1) {
                                        T1 = n7lVar;
                                    } else {
                                        if (cilVar == 0) {
                                            cilVar = new cil(new n7l[16]);
                                        }
                                        if (T1 != 0) {
                                            cilVar.c(T1);
                                            T1 = 0;
                                        }
                                        cilVar.c(n7lVar);
                                    }
                                }
                                n7lVar = n7lVar.g;
                                T1 = T1;
                                cilVar = cilVar;
                            }
                            if (i == 1) {
                            }
                        }
                        T1 = ln1.t0(cilVar);
                    }
                    if (T0.o) {
                        cil cilVar2 = this.a;
                        Object[] objArr = cilVar2.b;
                        int i2 = cilVar2.d;
                        for (int i3 = 0; i3 < i2; i3++) {
                            o4n o4nVar = (o4n) objArr[i3];
                            this.f.getClass();
                            o4nVar.e(dygVar, z);
                        }
                    }
                    if (T0.o) {
                        ?? cilVar3 = 0;
                        while (T0 != 0) {
                            if (T0 instanceof vsq) {
                                ((vsq) T0).s(msqVar, nsq.Main, j);
                            } else if ((T0.d & 16) != 0 && (T0 instanceof du8)) {
                                n7l n7lVar2 = ((du8) T0).q;
                                int i4 = 0;
                                T0 = T0;
                                cilVar3 = cilVar3;
                                while (n7lVar2 != null) {
                                    if ((n7lVar2.d & 16) != 0) {
                                        i4++;
                                        cilVar3 = cilVar3;
                                        if (i4 == 1) {
                                            T0 = n7lVar2;
                                        } else {
                                            if (cilVar3 == 0) {
                                                cilVar3 = new cil(new n7l[16]);
                                            }
                                            if (T0 != 0) {
                                                cilVar3.c(T0);
                                                T0 = 0;
                                            }
                                            cilVar3.c(n7lVar2);
                                        }
                                    }
                                    n7lVar2 = n7lVar2.g;
                                    T0 = T0;
                                    cilVar3 = cilVar3;
                                }
                                if (i4 == 1) {
                                }
                            }
                            T0 = ln1.t0(cilVar3);
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(long j, ygl yglVar) {
        ih3 ih3Var = this.d;
        if (ih3Var.f(j) && !yglVar.e(this)) {
            ih3Var.i(j);
            this.e.h(j);
        }
        cil cilVar = this.a;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            ((o4n) objArr[i2]).f(j, yglVar);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.c + ", children=" + this.a + ", pointerIds=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
