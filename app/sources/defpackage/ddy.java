package defpackage;

import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ddy implements hhm, ghm, uo6 {
    public kcy A;
    public jcy B;
    public Function1 C;
    public final unm b;
    public final m45 c;
    public final zxm d;
    public final s0o e;
    public final anc f;
    public final yif g;
    public final itj h;
    public final x9y i;
    public final s7s j;
    public final i550 k;
    public final Resources l;
    public final io6 m;
    public final io6 n;
    public final e6x o;
    public final g1s p;
    public final e6x q;
    public final g1s r;
    public final m4w s;
    public final e1s t;
    public final e6x u;
    public final g1s v;
    public final e6x w;
    public final g1s x;
    public mr4 y;
    public y1x z;

    public ddy(unm unmVar, m45 m45Var, zxm zxmVar, s0o s0oVar, anc ancVar, yif yifVar, itj itjVar, x9y x9yVar, s7s s7sVar, i550 i550Var, Resources resources, io6 io6Var, io6 io6Var2) {
        s0oVar.getClass();
        yifVar.getClass();
        itjVar.getClass();
        s7sVar.getClass();
        resources.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        this.b = unmVar;
        this.c = m45Var;
        this.d = zxmVar;
        this.e = s0oVar;
        this.f = ancVar;
        this.g = yifVar;
        this.h = itjVar;
        this.i = x9yVar;
        this.j = s7sVar;
        this.k = i550Var;
        this.l = resources;
        this.m = io6Var;
        this.n = io6Var2;
        e6x e6xVarO = al6.O(gcy.a);
        this.o = e6xVarO;
        this.p = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(null);
        this.q = e6xVarO2;
        this.r = oo3.s(e6xVarO2);
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.s = m4wVarC;
        this.t = oo3.r(m4wVarC);
        e6x e6xVarO3 = al6.O(null);
        this.u = e6xVarO3;
        this.v = oo3.s(e6xVarO3);
        e6x e6xVarO4 = al6.O(c2m.a);
        this.w = e6xVarO4;
        this.x = oo3.s(e6xVarO4);
        this.C = new byx((byte) 7);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        mr4 mr4Var = this.y;
        if (mr4Var != null) {
            boolean z = fhmVar instanceof ccy;
            byte b = 2;
            io6 io6Var = this.n;
            x9y x9yVar = this.i;
            Continuation continuation = null;
            if (z) {
                io6Var.getClass();
                ln1.f0(mr4Var, io6Var, null, new vl4(x9yVar, null), 2);
                y1x y1xVar = x9yVar.f;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                x9yVar.f = ln1.f0(mr4Var, io6Var, null, new egt(x9yVar, continuation, (byte) 26), 2);
                return;
            }
            if (fhmVar instanceof dcy) {
                ln1.f0(mr4Var, null, null, new h7x(this, fhmVar, continuation, (byte) 7), 3);
                return;
            }
            byte b2 = 0;
            if (fhmVar instanceof bcy) {
                ln1.f0(mr4Var, null, null, new tcy(this, fhmVar, continuation, b2), 3);
                return;
            }
            if (fhmVar instanceof zby) {
                ln1.f0(mr4Var, null, null, new ucy(this, continuation, b2), 3);
                return;
            }
            if (fhmVar instanceof ecy) {
                this.u.l(null);
                return;
            }
            byte b3 = 1;
            if (fhmVar instanceof acy) {
                ln1.f0(mr4Var, null, null, new tcy(this, fhmVar, continuation, b3), 3);
                return;
            }
            if (fhmVar instanceof fcy) {
                ln1.f0(mr4Var, null, null, new ucy(this, continuation, b3), 3);
                return;
            }
            if (fhmVar instanceof yby) {
                ln1.f0(mr4Var, null, null, new ucy(this, continuation, b), 3);
                return;
            }
            if (fhmVar instanceof h3u) {
                f40 f40Var = ((h3u) fhmVar).b;
                if (f40Var != null) {
                    long j = f40Var.a;
                    io6Var.getClass();
                    ln1.f0(mr4Var, io6Var, null, new s9y(x9yVar, j, continuation, (byte) 0), 2);
                    return;
                }
                return;
            }
            if (fhmVar instanceof g3u) {
                long j2 = ((g3u) fhmVar).b;
                io6Var.getClass();
                ln1.f0(mr4Var, io6Var, null, new s9y(x9yVar, j2, continuation, (byte) 1), 2);
            } else {
                if (fhmVar instanceof k3u) {
                    x9yVar.b(((k3u) fhmVar).b.a);
                    return;
                }
                if (fhmVar instanceof i3u) {
                    x9yVar.b(((i3u) fhmVar).b.a);
                } else if (fhmVar instanceof vjm) {
                    io6Var.getClass();
                    ln1.f0(mr4Var, io6Var, null, new k3v(x9yVar, continuation, (byte) 25), 2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (f(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.vie r6, defpackage.yk6 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.ncy
            if (r0 == 0) goto L13
            r0 = r7
            ncy r0 = (defpackage.ncy) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ncy r0 = new ncy
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            yb7 r6 = r0.h
            defpackage.hzg.W(r7)
            goto L51
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L33:
            defpackage.hzg.W(r7)
            goto L43
        L37:
            defpackage.hzg.W(r7)
            r0.k = r4
            java.lang.Object r7 = r5.h(r6, r0)
            if (r7 != r1) goto L43
            goto L50
        L43:
            r6 = r7
            yb7 r6 = (defpackage.yb7) r6
            r0.h = r6
            r0.k = r3
            java.lang.Object r7 = r5.f(r0)
            if (r7 != r1) goto L51
        L50:
            return r1
        L51:
            if (r6 == 0) goto L5d
            say r7 = new say
            r7.<init>(r6)
            m4w r5 = r5.s
            r5.a(r7)
        L5d:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ddy.a(vie, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(vie vieVar, tev tevVar, yk6 yk6Var) {
        ocy ocyVar;
        v30 v30Var;
        String str;
        String string;
        if (yk6Var instanceof ocy) {
            ocyVar = (ocy) yk6Var;
            int i = ocyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ocyVar.j = i - Level.ALL_INT;
            } else {
                ocyVar = new ocy(this, yk6Var);
            }
        } else {
            ocyVar = new ocy(this, yk6Var);
        }
        ocy ocyVar2 = ocyVar;
        Object objA = ocyVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ocyVar2.j;
        if (i2 == 0) {
            hzg.W(objA);
            b40 b40Var = (b40) ((jtj) this.h).a.K();
            if (b40Var == null) {
                v30Var = null;
            } else {
                if (b40Var.getTrailId() <= 0) {
                    b40Var = null;
                }
                if (b40Var != null) {
                    v30Var = new v30(b40Var.getRemoteId());
                } else {
                    v30Var = null;
                }
            }
            this.C.invoke(new l3u(sgm.NAVIGATOR_TAKE_ME_THERE));
            vie vieVar2 = tevVar.c().a;
            if (tevVar instanceof oev) {
                str = null;
            } else if (tevVar instanceof qev) {
                str = ((qev) tevVar).c;
            } else if (tevVar instanceof sev) {
                str = ((sev) tevVar).c;
            } else {
                if (!(tevVar instanceof rev)) {
                    k530.a();
                    return null;
                }
                str = ((rev) tevVar).c;
            }
            Resources resources = this.l;
            if (str == null) {
                string = resources.getString(R.string.navigator_tap_anywhere_fallback_route_name);
                string.getClass();
            } else {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str == null || (string = resources.getString(R.string.navigator_tap_anywhere_route_name, str)) == null) {
                    string = resources.getString(R.string.navigator_tap_anywhere_fallback_route_name);
                    string.getClass();
                }
            }
            String str2 = string;
            ocyVar2.j = 1;
            objA = this.i.a(v30Var, vieVar, vieVar2, str2, ocyVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        q9y q9yVar = (q9y) objA;
        if (q9yVar != null) {
            if (q9yVar instanceof o9y) {
                this.u.m(null, new bpy(R.string.custom_routes_default_error_handling_message));
                this.C.invoke(new j3u(((o9y) q9yVar).a));
            } else if (q9yVar instanceof p9y) {
                p9y p9yVar = (p9y) q9yVar;
                this.C.invoke(new o3u(p9yVar.a, p9yVar.b, p9yVar.c, sgm.NAVIGATOR_TAKE_ME_THERE));
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        if (f(r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0092, code lost:
    
        if (a(r2, r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a0, code lost:
    
        if (l(r2, r0) == r1) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.pcy
            if (r0 == 0) goto L13
            r0 = r9
            pcy r0 = (defpackage.pcy) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            pcy r0 = new pcy
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L46
            if (r2 == r6) goto L42
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L32
            defpackage.hzg.W(r9)
            goto La3
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r7
        L38:
            defpackage.hzg.W(r9)
            goto L95
        L3c:
            vie r2 = r0.h
            defpackage.hzg.W(r9)
            goto L82
        L42:
            defpackage.hzg.W(r9)
            goto L68
        L46:
            defpackage.hzg.W(r9)
            e6x r9 = r8.o
            java.lang.Object r9 = r9.getValue()
            boolean r2 = r9 instanceof defpackage.hcy
            if (r2 == 0) goto L56
            hcy r9 = (defpackage.hcy) r9
            goto L57
        L56:
            r9 = r7
        L57:
            if (r9 == 0) goto L5c
            tev r9 = r9.a
            goto L5d
        L5c:
            r9 = r7
        L5d:
            if (r9 != 0) goto L6b
            r0.k = r6
            java.lang.Object r8 = r8.f(r0)
            if (r8 != r1) goto L68
            goto La2
        L68:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L6b:
            pev r9 = r9.c()
            vie r2 = r9.a
            tee r9 = defpackage.tee.b
            r0.h = r2
            r0.k = r5
            yif r5 = r8.g
            zif r5 = (defpackage.zif) r5
            java.lang.Object r9 = r5.b(r9, r0)
            if (r9 != r1) goto L82
            goto La2
        L82:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L98
            r0.h = r7
            r0.k = r4
            java.lang.Object r8 = r8.a(r2, r0)
            if (r8 != r1) goto L95
            goto La2
        L95:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L98:
            r0.h = r7
            r0.k = r3
            java.lang.Object r8 = r8.l(r2, r0)
            if (r8 != r1) goto La3
        La2:
            return r1
        La3:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ddy.c(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x018f, code lost:
    
        if (f(r0) == r1) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (e(r0) == r1) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00eb, code lost:
    
        if (c(r0) == r1) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x011c, code lost:
    
        if (f(r0) == r1) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0175, code lost:
    
        if (f(r0) == r1) goto L101;
     */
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
    public final java.lang.Object d(defpackage.bcy r6, defpackage.yk6 r7) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ddy.d(bcy, yk6):java.lang.Object");
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        this.y = mr4Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        if (j(r10, r2, r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a3, code lost:
    
        if (f(r0) == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.yk6 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.rcy
            if (r0 == 0) goto L13
            r0 = r10
            rcy r0 = (defpackage.rcy) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            rcy r0 = new rcy
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L40
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2f
            defpackage.hzg.W(r10)
            goto L98
        L2f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r6
        L35:
            defpackage.hzg.W(r10)
            goto La6
        L3a:
            hcy r2 = r0.h
            defpackage.hzg.W(r10)
            goto L5f
        L40:
            defpackage.hzg.W(r10)
            e6x r10 = r9.o
            java.lang.Object r10 = r10.getValue()
            boolean r2 = r10 instanceof defpackage.hcy
            if (r2 == 0) goto L51
            hcy r10 = (defpackage.hcy) r10
            r2 = r10
            goto L52
        L51:
            r2 = r6
        L52:
            r0.h = r2
            r0.k = r5
            anc r10 = r9.f
            java.lang.Object r10 = r10.t(r0)
            if (r10 != r1) goto L5f
            goto La5
        L5f:
            vie r10 = (defpackage.vie) r10
            if (r2 == 0) goto L9b
            tev r2 = r2.a
            if (r10 != 0) goto L68
            goto L9b
        L68:
            pev r4 = r2.c()
            vie r4 = r4.a
            double r4 = r10.b(r4)
            double r4 = defpackage.xih.g(r4)
            r7 = 4636737291354636288(0x4059000000000000, double:100.0)
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 < 0) goto L8d
            e6x r10 = r9.w
            d2m r0 = defpackage.d2m.a
            r10.m(r6, r0)
            kotlin.jvm.functions.Function1 r9 = r9.C
            f4m r10 = defpackage.f4m.b
            r9.invoke(r10)
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L8d:
            r0.h = r6
            r0.k = r3
            java.lang.Object r9 = r9.j(r10, r2, r0)
            if (r9 != r1) goto L98
            goto La5
        L98:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L9b:
            r0.h = r6
            r0.k = r4
            java.lang.Object r9 = r9.f(r0)
            if (r9 != r1) goto La6
        La5:
            return r1
        La6:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ddy.e(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(yk6 yk6Var) {
        scy scyVar;
        if (yk6Var instanceof scy) {
            scyVar = (scy) yk6Var;
            int i = scyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                scyVar.j = i - Level.ALL_INT;
            } else {
                scyVar = new scy(this, yk6Var);
            }
        } else {
            scyVar = new scy(this, yk6Var);
        }
        Object obj = scyVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = scyVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            scyVar.j = 1;
            y1x y1xVar = this.z;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            this.z = null;
            m45 m45Var = this.c;
            y1x y1xVar2 = (y1x) m45Var.i;
            if (y1xVar2 != null) {
                y1xVar2.a(null);
            }
            m45Var.i = null;
            Object objK = k(gcy.a, scyVar);
            if (objK != obj2) {
                objK = Unit.a;
            }
            if (objK == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        this.w.m(null, c2m.a);
        return Unit.a;
    }

    public final void g(yu0 yu0Var) {
        Object value = this.o.getValue();
        hcy hcyVar = value instanceof hcy ? (hcy) value : null;
        tev tevVar = hcyVar != null ? hcyVar.a : null;
        this.C.invoke(new a4m(yu0Var, tevVar != null ? aij.N(tevVar) : null, tevVar != null ? aij.M(tevVar) : null));
    }

    @Override // defpackage.ghm
    public final void g6(ijm ijmVar) {
        this.C = ijmVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(vie vieVar, yk6 yk6Var) {
        vcy vcyVar;
        if (yk6Var instanceof vcy) {
            vcyVar = (vcy) yk6Var;
            int i = vcyVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vcyVar.k = i - Level.ALL_INT;
            } else {
                vcyVar = new vcy(this, yk6Var);
            }
        } else {
            vcyVar = new vcy(this, yk6Var);
        }
        Object objT = vcyVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vcyVar.k;
        if (i2 == 0) {
            hzg.W(objT);
            b40.c cVarH = ((r7s) this.j).h();
            if (cVarH != null) {
                return new rb7(cVarH.m35unboximpl(), vieVar);
            }
            vcyVar.h = vieVar;
            vcyVar.k = 1;
            objT = this.f.t(vcyVar);
            if (objT == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vieVar = vcyVar.h;
            hzg.W(objT);
        }
        vie vieVar2 = (vie) objT;
        if (vieVar2 != null) {
            return new kb7(vieVar2, vieVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(yk6 yk6Var) {
        wcy wcyVar;
        boolean zIsConnected;
        Object objT;
        boolean z;
        vie vieVar;
        if (yk6Var instanceof wcy) {
            wcyVar = (wcy) yk6Var;
            int i = wcyVar.l;
            if ((i & Level.ALL_INT) != 0) {
                wcyVar.l = i - Level.ALL_INT;
            } else {
                wcyVar = new wcy(this, yk6Var);
            }
        } else {
            wcyVar = new wcy(this, yk6Var);
        }
        Object obj = wcyVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wcyVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            zIsConnected = this.e.isConnected();
            wcyVar.h = zIsConnected;
            wcyVar.l = 1;
            objT = this.f.t(wcyVar);
            if (objT != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            boolean z2 = wcyVar.h;
            hzg.W(obj);
            objT = obj;
            zIsConnected = z2;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = wcyVar.h;
            vieVar = wcyVar.i;
            hzg.W(obj);
        }
        return new lcy(z, vieVar, ((Boolean) obj).booleanValue());
        vie vieVar2 = (vie) objT;
        tfe tfeVar = tfe.b;
        wcyVar.i = vieVar2;
        wcyVar.h = zIsConnected;
        wcyVar.l = 2;
        Object objB = ((zif) this.g).b(tfeVar, wcyVar);
        if (objB != vo6Var) {
            boolean z3 = zIsConnected;
            obj = objB;
            z = z3;
            vieVar = vieVar2;
            return new lcy(z, vieVar, ((Boolean) obj).booleanValue());
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (n(r8, r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        if (m(r8, r9, r0) == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.vie r8, defpackage.tev r9, defpackage.yk6 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.xcy
            if (r0 == 0) goto L13
            r0 = r10
            xcy r0 = (defpackage.xcy) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            xcy r0 = new xcy
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.hzg.W(r10)
            goto L7b
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r6
        L34:
            defpackage.hzg.W(r10)
            goto L6b
        L38:
            tev r9 = r0.i
            vie r8 = r0.h
            defpackage.hzg.W(r10)
            goto L56
        L40:
            defpackage.hzg.W(r10)
            tfe r10 = defpackage.tfe.b
            r0.h = r8
            r0.i = r9
            r0.l = r5
            yif r2 = r7.g
            zif r2 = (defpackage.zif) r2
            java.lang.Object r10 = r2.b(r10, r0)
            if (r10 != r1) goto L56
            goto L7a
        L56:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L6e
            r0.h = r6
            r0.i = r6
            r0.l = r4
            java.lang.Object r7 = r7.n(r8, r9, r0)
            if (r7 != r1) goto L6b
            goto L7a
        L6b:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L6e:
            r0.h = r6
            r0.i = r6
            r0.l = r3
            java.lang.Object r7 = r7.m(r8, r9, r0)
            if (r7 != r1) goto L7b
        L7a:
            return r1
        L7b:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ddy.j(vie, tev, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(icy icyVar, yk6 yk6Var) {
        ycy ycyVar;
        e6x e6xVar;
        if (yk6Var instanceof ycy) {
            ycyVar = (ycy) yk6Var;
            int i = ycyVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ycyVar.k = i - Level.ALL_INT;
            } else {
                ycyVar = new ycy(this, yk6Var);
            }
        } else {
            ycyVar = new ycy(this, yk6Var);
        }
        Object obj = ycyVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ycyVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            this.o.l(icyVar);
            e6x e6xVar2 = this.q;
            ycyVar.h = e6xVar2;
            ycyVar.k = 1;
            Object objL = this.d.L(icyVar, ycyVar);
            if (objL == vo6Var) {
                return vo6Var;
            }
            obj = objL;
            e6xVar = e6xVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e6xVar = ycyVar.h;
            hzg.W(obj);
        }
        e6xVar.l(obj);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(vie vieVar, yk6 yk6Var) {
        ady adyVar;
        if (yk6Var instanceof ady) {
            adyVar = (ady) yk6Var;
            int i = adyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                adyVar.j = i - Level.ALL_INT;
            } else {
                adyVar = new ady(this, yk6Var);
            }
        } else {
            adyVar = new ady(this, yk6Var);
        }
        Object obj = adyVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = adyVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            this.B = new jcy(vieVar);
            adyVar.j = 1;
            if (f(adyVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        this.s.a(xay.a);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(vie vieVar, tev tevVar, yk6 yk6Var) {
        bdy bdyVar;
        if (yk6Var instanceof bdy) {
            bdyVar = (bdy) yk6Var;
            int i = bdyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bdyVar.j = i - Level.ALL_INT;
            } else {
                bdyVar = new bdy(this, yk6Var);
            }
        } else {
            bdyVar = new bdy(this, yk6Var);
        }
        Object obj = bdyVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = bdyVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            this.A = new kcy(vieVar, tevVar);
            bdyVar.j = 1;
            if (f(bdyVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        this.s.a(yay.a);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(vie vieVar, tev tevVar, yk6 yk6Var) {
        cdy cdyVar;
        if (yk6Var instanceof cdy) {
            cdyVar = (cdy) yk6Var;
            int i = cdyVar.l;
            if ((i & Level.ALL_INT) != 0) {
                cdyVar.l = i - Level.ALL_INT;
            } else {
                cdyVar = new cdy(this, yk6Var);
            }
        } else {
            cdyVar = new cdy(this, yk6Var);
        }
        Object obj = cdyVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = cdyVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            cdyVar.h = vieVar;
            cdyVar.i = tevVar;
            cdyVar.l = 1;
            if (f(cdyVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tevVar = cdyVar.i;
            vieVar = cdyVar.h;
            hzg.W(obj);
        }
        vie vieVar2 = vieVar;
        tev tevVar2 = tevVar;
        mr4 mr4Var = this.y;
        if (mr4Var != null) {
            this.z = ln1.f0(mr4Var, this.n, null, new k3v(this, vieVar2, tevVar2, null, (byte) 27), 2);
        }
        return Unit.a;
    }
}
