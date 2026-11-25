package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j2r {
    public static final void a(n2r n2rVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-350649736);
        int i2 = i | (wceVar.h(n2rVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarM = uq50.m(yg8.n(hzg.i(phw.e(o7lVar, 1.0f), owtVarB), py8.d.d(wceVar), bb20.k), 1.5f, hz8.d.d(wceVar), owtVarB);
            float f = y29.F;
            float f2 = y29.G;
            o7l o7lVarG0 = ut3.G0(o7lVarM, f, f2);
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.trail_details_premium_insights_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.y(new bpy(R.string.trail_details_premium_insights_included_with_membership), null, null, b09.d, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            if (n2rVar instanceof k2r) {
                wceVar.F0(1126060344);
                t0.a((k2r) n2rVar, function1, wceVar, i2 & 126);
                wceVar.w(false);
            } else if (n2rVar.equals(m2r.a)) {
                wceVar.F0(1126064311);
                boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z || objO0 == qk5.a) {
                    objO0 = new hxn(function1, (byte) 29);
                    wceVar.R0(objO0);
                }
                p2j.F((Function0) objO0, wceVar, 0);
                wceVar.w(false);
            } else {
                if (!(n2rVar instanceof l2r)) {
                    throw yjx.p(wceVar, 1126058326, false);
                }
                wceVar.F0(1126070840);
                weq.a((l2r) n2rVar, function1, wceVar, i2 & 126);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q(n2rVar, function1, o7lVar, i, (byte) 6);
        }
    }

    public static final void b(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1126868935);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            fos.c(y29.m, null, szr.K(-549683499, wceVar, new zom(gh5Var, (byte) 3)), wceVar, 384, 2);
            rj3.a(a930.o(fk3.a.b(l7l.b)), wceVar, 0);
            int i3 = i2;
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.trail_details_premium_insights_unlock_cta);
            xp3 xp3Var = xp3.SMALL;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            jy9Var.E(bpyVar, null, function0, null, xp3Var, false, false, a9g.b, fx8.v, 0, 0, wceVar, ((i3 << 6) & 896) | 12607536, 3688);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mgp(function0, o7lVar, gh5Var, i);
        }
    }

    public static final void c(bpy bpyVar, Function0 function0, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        gh5 gh5Var2;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1118723527);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.y(bpyVar, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, (i2 & 14) | 24576, 0, 1006);
            gh5Var2 = gh5Var;
            b(((i2 >> 3) & 14) | 432, gh5Var2, wceVar, phw.e(l7lVar, 1.0f), function0);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            gh5Var2 = gh5Var;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) bpyVar, function0, (Object) o7lVar2, (Object) gh5Var2, i, (byte) 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x0106  */
    /* JADX WARN: Code duplicated, block: B:40:0x010a  */
    /* JADX WARN: Code duplicated, block: B:43:0x013d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0147  */
    /* JADX WARN: Code duplicated, block: B:48:0x016d  */
    /* JADX WARN: Code duplicated, block: B:51:0x017c  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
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
    public static final void d(bpy bpyVar, cso csoVar, float f, o7l o7lVar, Function2 function2, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        Function2 function3;
        boolean z;
        y3e y3eVar;
        o7l o7lVar2;
        wce wceVar;
        Function2 function4;
        Function2 function5;
        f6s f6sVarE;
        Function2 function6;
        vuh vuhVar;
        int i3;
        wce wceVar2;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1934346519);
        int i4 = (wceVar3.h(bpyVar) ? 4 : 2) | i | (wceVar3.h(csoVar) ? 32 : 16) | (wceVar3.e(f) ? 256 : 128);
        int i5 = i4 | 3072;
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                Function2 function7 = function2;
                i5 |= wceVar3.j(function7) ? 16384 : 8192;
                function3 = function7;
            }
            if ((74899 & i5) != 74898) {
                z = true;
            } else {
                z = false;
            }
            function6 = function3;
            if (wceVar3.t0(i5 & 1, z)) {
                if (i6 != 0) {
                    function6 = null;
                }
                l7l l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                mx8 mx8Var = zfx.a;
                long jD = ry8.d.d(wceVar3);
                zfx.b.getClass();
                o7l o7lVarE0 = ut3.E0(yg8.n(o7lVarE, jD, pwt.b(y29.m)), csoVar);
                x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar3, 0);
                int iHashCode = Long.hashCode(wceVar3.T);
                q2q q2qVarP = wceVar3.p();
                o7l o7lVarF = e78.F(wceVar3, o7lVarE0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar3, x05VarA, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar3, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar3, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar3, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar3, o7lVarF, wa1Var4);
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                idu iduVarA = hdu.a(al6.h, jy9.m, wceVar3, 54);
                i3 = i5;
                int iHashCode2 = Long.hashCode(wceVar3.T);
                q2q q2qVarP2 = wceVar3.p();
                o7l o7lVarF2 = e78.F(wceVar3, o7lVarE2);
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, iduVarA, wa1Var);
                h7z.f(wceVar3, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                h7z.f(wceVar3, o7lVarF2, wa1Var4);
                vlf.u.y(bpyVar, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar3, (i3 & 14) | 24576, 0, 1006);
                wceVar2 = wceVar3;
                if (function6 == null) {
                    wceVar2.F0(2138295146);
                } else {
                    wceVar2.F0(346071927);
                    function6.invoke(wceVar2, Integer.valueOf((i3 >> 12) & 14));
                }
                wceVar2.w(false);
                wceVar2.w(true);
                y3e y3eVar2 = gh5Var;
                y3eVar2.invoke(y05.a, wceVar2, 54);
                wceVar2.w(true);
                o7lVar2 = l7lVar;
                function4 = function6;
                wceVar = wceVar2;
                y3eVar = y3eVar2;
            } else {
                y3eVar = gh5Var;
                wce wceVar4 = wceVar3;
                wceVar4.w0();
                o7lVar2 = o7lVar;
                function4 = function3;
                wceVar = wceVar4;
            }
            function5 = function4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new i2r(bpyVar, csoVar, f, o7lVar2, function5, y3eVar, i, i2, (byte) 0);
            }
        }
        i5 = i4 | 27648;
        function3 = function2;
        if ((74899 & i5) != 74898) {
            z = true;
        } else {
            z = false;
        }
        function6 = function3;
        if (wceVar3.t0(i5 & 1, z)) {
            if (i6 != 0) {
                function6 = null;
            }
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE3 = phw.e(l7lVar2, 1.0f);
            mx8 mx8Var2 = zfx.a;
            long jD2 = ry8.d.d(wceVar3);
            zfx.b.getClass();
            o7l o7lVarE1 = ut3.E0(yg8.n(o7lVarE3, jD2, pwt.b(y29.m)), csoVar);
            x05 x05VarA2 = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar3, 0);
            int iHashCode3 = Long.hashCode(wceVar3.T);
            q2q q2qVarP3 = wceVar3.p();
            o7l o7lVarF3 = e78.F(wceVar3, o7lVarE1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar3, x05VarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar3, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar3, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar3, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar3, o7lVarF3, wa1Var8);
            o7l o7lVarE4 = phw.e(l7lVar2, 1.0f);
            idu iduVarA2 = hdu.a(al6.h, jy9.m, wceVar3, 54);
            i3 = i5;
            int iHashCode4 = Long.hashCode(wceVar3.T);
            q2q q2qVarP4 = wceVar3.p();
            o7l o7lVarF4 = e78.F(wceVar3, o7lVarE4);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, iduVarA2, wa1Var5);
            h7z.f(wceVar3, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar3, wa1Var7, wceVar3, qa0Var2);
            h7z.f(wceVar3, o7lVarF4, wa1Var8);
            vlf.u.y(bpyVar, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar3, (i3 & 14) | 24576, 0, 1006);
            wceVar2 = wceVar3;
            if (function6 == null) {
                wceVar2.F0(2138295146);
            } else {
                wceVar2.F0(346071927);
                function6.invoke(wceVar2, Integer.valueOf((i3 >> 12) & 14));
            }
            wceVar2.w(false);
            wceVar2.w(true);
            y3e y3eVar3 = gh5Var;
            y3eVar3.invoke(y05.a, wceVar2, 54);
            wceVar2.w(true);
            o7lVar2 = l7lVar2;
            function4 = function6;
            wceVar = wceVar2;
            y3eVar = y3eVar3;
        } else {
            y3eVar = gh5Var;
            wce wceVar5 = wceVar3;
            wceVar5.w0();
            o7lVar2 = o7lVar;
            function4 = function3;
            wceVar = wceVar5;
        }
        function5 = function4;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i2r(bpyVar, csoVar, f, o7lVar2, function5, y3eVar, i, i2, (byte) 0);
        }
    }
}
