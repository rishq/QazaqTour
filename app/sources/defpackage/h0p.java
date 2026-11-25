package defpackage;

import androidx.compose.runtime.b;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0p implements ozu {
    public final uhl A;
    public final uhl B;
    public final uhl C;
    public final uhl D;
    public final uhl E;
    public final uhl F;
    public boolean a;
    public vzo b;
    public final uhl c;
    public final xzo d;
    public int e;
    public int f;
    public long g;
    public long h;
    public float i;
    public float j;
    public final nq8 k;
    public final boolean l;
    public final uhl m;
    public j39 n;
    public int o;
    public final lgl p;
    public final hqw q;
    public final hqw r;
    public final k49 s;
    public final zzh t;
    public final zyo u;
    public final il3 v;
    public final hx2 w;
    public final uhl x;
    public final c1i y;
    public final wzh z;

    public h0p(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            jmg.a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        z1o z1oVar = new z1o(0L);
        vlf vlfVar = vlf.t;
        this.c = b.d(z1oVar, vlfVar);
        this.d = new xzo(i, f, this);
        this.e = i;
        this.g = Long.MAX_VALUE;
        final byte b = 0;
        this.k = new nq8(new Function1(this) { // from class: c0p
            public final /* synthetic */ h0p c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Long] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                vzo vzoVar;
                byte b2 = b;
                vzo vzoVar2 = null;
                h0p h0pVar = this.c;
                switch (b2) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jC = mri.C(h0pVar);
                        float f2 = h0pVar.i + fFloatValue;
                        long jC2 = gmk.c(f2);
                        h0pVar.i = f2 - jC2;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jC + jC2;
                            long jF = ixr.f(j, h0pVar.h, h0pVar.g);
                            ?? r0 = j != jF;
                            long j2 = jF - jC;
                            float f3 = j2;
                            h0pVar.j = f3;
                            if (Math.abs(j2) != 0) {
                                ((nqw) h0pVar.E).setValue(Boolean.valueOf(f3 > 0.0f));
                                ((nqw) h0pVar.F).setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i2 = (int) j2;
                            int i3 = -i2;
                            vzo vzoVarE = ((vzo) ((nqw) h0pVar.m).getValue()).e(i3);
                            if (vzoVarE == null || (vzoVar = h0pVar.b) == null) {
                                vzoVar2 = vzoVarE;
                            } else {
                                vzo vzoVarE2 = vzoVar.e(i3);
                                if (vzoVarE2 != null) {
                                    h0pVar.b = vzoVarE2;
                                    vzoVar2 = vzoVarE;
                                }
                            }
                            if (vzoVar2 != null) {
                                h0pVar.h(vzoVar2, h0pVar.a, true);
                                h0pVar.A.setValue(Unit.a);
                            } else {
                                xzo xzoVar = h0pVar.d;
                                h0p h0pVar2 = (h0p) xzoVar.b;
                                ((fqw) xzoVar.d).h(xzoVar.d() + (h0pVar2.o() != 0 ? i2 / h0pVar2.o() : 0.0f));
                                bvh bvhVar = (bvh) ((nqw) h0pVar.x).getValue();
                                if (bvhVar != null) {
                                    bvhVar.l();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j2);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        xzh xzhVar = (xzh) obj;
                        wpw wpwVarV = eo1.v();
                        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
                        wpw wpwVarC = eo1.C(wpwVarV);
                        try {
                            xzhVar.a(h0pVar.e);
                            Unit unit = Unit.a;
                            return Unit.a;
                        } finally {
                            eo1.H(wpwVarV, wpwVarC, function1E);
                        }
                }
            }
        });
        final byte b2 = 1;
        this.l = true;
        this.m = b.d(k0p.b, jy9.B);
        this.n = k0p.a;
        this.p = new lgl();
        this.q = b.b(-1);
        this.r = b.b(i);
        bg bgVar = new bg(this, (byte) 7);
        mxt mxtVar = pqw.a;
        this.s = new k49(bgVar, vlfVar);
        new a92();
        cqw.h().g();
        ign.a.getClass();
        zzh zzhVar = new zzh(new Function1(this) { // from class: c0p
            public final /* synthetic */ h0p c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Long] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                vzo vzoVar;
                byte b3 = b2;
                vzo vzoVar2 = null;
                h0p h0pVar = this.c;
                switch (b3) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jC = mri.C(h0pVar);
                        float f2 = h0pVar.i + fFloatValue;
                        long jC2 = gmk.c(f2);
                        h0pVar.i = f2 - jC2;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jC + jC2;
                            long jF = ixr.f(j, h0pVar.h, h0pVar.g);
                            ?? r0 = j != jF;
                            long j2 = jF - jC;
                            float f3 = j2;
                            h0pVar.j = f3;
                            if (Math.abs(j2) != 0) {
                                ((nqw) h0pVar.E).setValue(Boolean.valueOf(f3 > 0.0f));
                                ((nqw) h0pVar.F).setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i2 = (int) j2;
                            int i3 = -i2;
                            vzo vzoVarE = ((vzo) ((nqw) h0pVar.m).getValue()).e(i3);
                            if (vzoVarE == null || (vzoVar = h0pVar.b) == null) {
                                vzoVar2 = vzoVarE;
                            } else {
                                vzo vzoVarE2 = vzoVar.e(i3);
                                if (vzoVarE2 != null) {
                                    h0pVar.b = vzoVarE2;
                                    vzoVar2 = vzoVarE;
                                }
                            }
                            if (vzoVar2 != null) {
                                h0pVar.h(vzoVar2, h0pVar.a, true);
                                h0pVar.A.setValue(Unit.a);
                            } else {
                                xzo xzoVar = h0pVar.d;
                                h0p h0pVar2 = (h0p) xzoVar.b;
                                ((fqw) xzoVar.d).h(xzoVar.d() + (h0pVar2.o() != 0 ? i2 / h0pVar2.o() : 0.0f));
                                bvh bvhVar = (bvh) ((nqw) h0pVar.x).getValue();
                                if (bvhVar != null) {
                                    bvhVar.l();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j2);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        xzh xzhVar = (xzh) obj;
                        wpw wpwVarV = eo1.v();
                        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
                        wpw wpwVarC = eo1.C(wpwVarV);
                        try {
                            xzhVar.a(h0pVar.e);
                            Unit unit = Unit.a;
                            return Unit.a;
                        } finally {
                            eo1.H(wpwVarV, wpwVarC, function1E);
                        }
                }
            }
        });
        this.t = zzhVar;
        this.u = new zyo(new swf((Object) this, (byte) 12), zzhVar, new bg(this, (byte) 8));
        this.v = new il3((byte) 1);
        this.w = new hx2();
        this.x = b.d(null, vlfVar);
        this.y = new c1i(this, b2);
        e96.b(0, 0, 0, 0, 15);
        this.z = new wzh();
        this.A = yg8.r();
        this.B = yg8.r();
        Boolean bool = Boolean.FALSE;
        this.C = b.d(bool, vlfVar);
        this.D = b.d(bool, vlfVar);
        this.E = b.d(bool, vlfVar);
        this.F = b.d(bool, vlfVar);
    }

    public static /* synthetic */ Object g(h0p h0pVar, int i, j210 j210Var, lwx lwxVar, int i2) {
        te1 te1VarB0 = j210Var;
        if ((i2 & 4) != 0) {
            te1VarB0 = uq50.b0(0.0f, 7, null);
        }
        return h0pVar.f(i, te1VarB0, lwxVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        if (r9.a(r7, r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object s(defpackage.h0p r6, defpackage.fil r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof defpackage.f0p
            if (r0 == 0) goto L13
            r0 = r9
            f0p r0 = (defpackage.f0p) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            f0p r0 = new f0p
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            h0p r6 = r0.h
            defpackage.hzg.W(r9)
            goto L79
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L33:
            lwx r6 = r0.j
            r8 = r6
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            fil r7 = r0.i
            h0p r6 = r0.h
            defpackage.hzg.W(r9)
            goto L55
        L40:
            defpackage.hzg.W(r9)
            r0.h = r6
            r0.i = r7
            r9 = r8
            lwx r9 = (defpackage.lwx) r9
            r0.j = r9
            r0.m = r5
            java.lang.Object r9 = r6.i(r0)
            if (r9 != r1) goto L55
            goto L78
        L55:
            nq8 r9 = r6.k
            boolean r9 = r9.b()
            if (r9 != 0) goto L68
            xzo r9 = r6.d
            int r9 = r9.c()
            hqw r2 = r6.r
            r2.h(r9)
        L68:
            nq8 r9 = r6.k
            r0.h = r6
            r0.i = r3
            r0.j = r3
            r0.m = r4
            java.lang.Object r7 = r9.a(r7, r8, r0)
            if (r7 != r1) goto L79
        L78:
            return r1
        L79:
            hqw r6 = r6.q
            r7 = -1
            r6.h(r7)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h0p.s(h0p, fil, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object t(h0p h0pVar, int i, yk6 yk6Var) {
        h0pVar.getClass();
        Object objA = h0pVar.a(fil.Default, new g0p(h0pVar, i, null), yk6Var);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    @Override // defpackage.ozu
    public final Object a(fil filVar, Function2 function2, Continuation continuation) {
        return s(this, filVar, function2, continuation);
    }

    @Override // defpackage.ozu
    public final boolean b() {
        return this.k.b();
    }

    @Override // defpackage.ozu
    public final boolean c() {
        return ((Boolean) ((nqw) this.D).getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final boolean d() {
        return ((Boolean) ((nqw) this.C).getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final float e(float f) {
        return this.k.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (a(defpackage.fil.Default, r6, r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r13, defpackage.te1 r14, defpackage.yk6 r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof defpackage.d0p
            if (r0 == 0) goto L13
            r0 = r15
            d0p r0 = (defpackage.d0p) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            d0p r0 = new d0p
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L32
            if (r2 != r5) goto L2c
            defpackage.hzg.W(r15)
            goto L84
        L2c:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r3
        L32:
            int r13 = r0.h
            te1 r14 = r0.i
            defpackage.hzg.W(r15)
        L39:
            r10 = r14
            goto L65
        L3b:
            defpackage.hzg.W(r15)
            xzo r15 = r12.d
            int r2 = r15.c()
            if (r13 != r2) goto L4f
            float r15 = r15.d()
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 != 0) goto L4f
            goto L55
        L4f:
            int r15 = r12.m()
            if (r15 != 0) goto L58
        L55:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        L58:
            r0.i = r14
            r0.h = r13
            r0.l = r6
            java.lang.Object r15 = r12.i(r0)
            if (r15 != r1) goto L39
            goto L83
        L65:
            int r8 = r12.j(r13)
            int r13 = r12.o()
            float r13 = (float) r13
            float r9 = r4 * r13
            e0p r6 = new e0p
            r11 = 0
            r7 = r12
            r6.<init>(r7, r8, r9, r10, r11)
            r0.i = r3
            r0.l = r5
            fil r12 = defpackage.fil.Default
            java.lang.Object r12 = r7.a(r12, r6, r0)
            if (r12 != r1) goto L84
        L83:
            return r1
        L84:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h0p.f(int, te1, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0112 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:46:0x00c0, B:49:0x00c9, B:52:0x00d6, B:54:0x00e2, B:62:0x0118, B:60:0x0112, B:57:0x00fa), top: B:78:0x00c0 }] */
    public final void h(vzo vzoVar, boolean z, boolean z2) {
        List list = vzoVar.a;
        int i = vzoVar.l;
        qok qokVar = vzoVar.i;
        qok qokVar2 = vzoVar.j;
        float f = vzoVar.k;
        this.t.e = list.size();
        int i2 = vzoVar.b;
        this.o = vzoVar.c + i2;
        if (!z && this.a) {
            this.b = vzoVar;
            return;
        }
        boolean z3 = true;
        if (z) {
            this.a = true;
        }
        zyo zyoVar = this.u;
        boolean z4 = this.l;
        xzo xzoVar = this.d;
        if (z2) {
            ((fqw) xzoVar.d).h(f);
        } else {
            xzoVar.getClass();
            xzoVar.e = qokVar2 != null ? qokVar2.d : null;
            if (xzoVar.a || !list.isEmpty()) {
                xzoVar.a = true;
                int i3 = qokVar2 != null ? qokVar2.a : 0;
                ((hqw) xzoVar.c).h(i3);
                ((ozh) xzoVar.f).c(i3);
                ((fqw) xzoVar.d).h(f);
            }
            if (z4) {
                zyoVar.h(vzoVar);
            }
        }
        ((nqw) this.m).setValue(vzoVar);
        ((nqw) this.C).setValue(Boolean.valueOf(vzoVar.m));
        if ((qokVar != null ? qokVar.a : 0) == 0 && i == 0) {
            z3 = false;
        }
        ((nqw) this.D).setValue(Boolean.valueOf(z3));
        if (qokVar != null) {
            this.e = qokVar.a;
        }
        this.f = i;
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        if (z4) {
            try {
                if (vzoVar.h < m() && Math.abs(this.j) > 0.5f) {
                    float f2 = this.j;
                    if (k().e == lbo.Vertical) {
                        if (Math.signum(f2) != Math.signum(-Float.intBitsToFloat((int) (q() & 4294967295L)))) {
                            if (r()) {
                            }
                        }
                    } else if (Math.signum(f2) != Math.signum(-Float.intBitsToFloat((int) (q() >> 32)))) {
                        if (r()) {
                        }
                    }
                    zyoVar.g(this.j, vzoVar);
                    Unit unit = Unit.a;
                }
            } catch (Throwable th) {
                eo1.H(wpwVarV, wpwVarC, function1E);
                throw th;
            }
        }
        eo1.H(wpwVarV, wpwVarC, function1E);
        this.g = k0p.a(vzoVar, m());
        m();
        int iF = (int) (vzoVar.e == lbo.Horizontal ? vzoVar.f() >> 32 : vzoVar.f() & 4294967295L);
        long jD = ixr.d(vzoVar.n.V0(iF, i2, -vzoVar.f, vzoVar.d), 0, iF);
        long j = this.g;
        if (jD > j) {
            jD = j;
        }
        this.h = jD;
    }

    public final Object i(yk6 yk6Var) {
        if (((nqw) this.m).getValue() != k0p.b) {
            return Unit.a;
        }
        Object objO = this.w.o(yk6Var);
        return objO == vo6.COROUTINE_SUSPENDED ? objO : Unit.a;
    }

    public final int j(int i) {
        if (m() > 0) {
            return ixr.d(i, 0, m() - 1);
        }
        return 0;
    }

    public final vzo k() {
        return (vzo) ((nqw) this.m).getValue();
    }

    public final float l(int i) {
        if (i < 0 || i > m()) {
            StringBuilder sbO = fbu.o(i, "page ", " is not within the range 0 to ");
            sbO.append(m());
            jmg.a(sbO.toString());
        }
        xzo xzoVar = this.d;
        return (i - xzoVar.c()) - xzoVar.d();
    }

    public abstract int m();

    public final int n() {
        return ((vzo) ((nqw) this.m).getValue()).b;
    }

    public final int o() {
        return ((vzo) ((nqw) this.m).getValue()).c + n();
    }

    public final int p() {
        return ((Number) this.s.getValue()).intValue();
    }

    public final long q() {
        return ((z1o) ((nqw) this.c).getValue()).a;
    }

    public final boolean r() {
        return ((int) Float.intBitsToFloat((int) (q() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (q() & 4294967295L))) == 0;
    }

    public final void u(float f, int i, boolean z) {
        xzo xzoVar = this.d;
        if (xzoVar.c() != i || xzoVar.d() != f) {
            this.u.j();
        }
        ((hqw) xzoVar.c).h(i);
        ((ozh) xzoVar.f).c(i);
        ((fqw) xzoVar.d).h(f);
        xzoVar.e = null;
        if (!z) {
            this.B.setValue(Unit.a);
            return;
        }
        bvh bvhVar = (bvh) ((nqw) this.x).getValue();
        if (bvhVar != null) {
            bvhVar.l();
        }
    }
}
