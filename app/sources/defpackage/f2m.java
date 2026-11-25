package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f2m {
    public static final tbi a = tbi.a(tbi.d);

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
    public static final void a(m2m m2mVar, Function0 function0, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        nnx nnxVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1201511427);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(m2mVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i & 384;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            wceVar.F0(159288136);
            long jC = vz4.c(py8Var.a(wceVar, 0).a, 0.0f);
            wceVar.w(false);
            rci rciVarM = ofj.M(iz4.j(new vz4(jC), new vz4(py8Var.d(wceVar))), 0.0f, 0.0f, 14);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                i1r i1rVar = m2mVar.a;
                i1rVar.getClass();
                int i4 = n1r.a[i1rVar.ordinal()];
                if (i4 == 1) {
                    nnxVar = mnx.INSTANCE;
                } else {
                    if (i4 != 2) {
                        k530.a();
                        return;
                    }
                    nnxVar = lnx.INSTANCE;
                }
                i6a i6aVar = new i6a(new m6a(nnxVar), new bpy(R.string.sights_section_up_next), new bpy(R.string.sights_and_climb_upsell_variant_a_header), new bpy(R.string.sights_and_climb_upsell_variant_a_text), m2mVar.b);
                wceVar.R0(i6aVar);
                objO0 = i6aVar;
            }
            i6a i6aVar2 = (i6a) objO0;
            int i5 = i2;
            mhc mhcVar = mhc.a;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new prl((byte) 29);
                wceVar.R0(objO1);
            }
            o7l o7lVarI = phw.i(phw.e(l7lVar, 1.0f), 350.0f, 0.0f, 2);
            zfx.b.getClass();
            mhcVar.b(i6aVar2, (Function0) objO1, function0, p510.V(o7lVarI, y29.G), szr.K(1750337013, wceVar, new voh(rciVarM, gh5Var, (byte) 28)), wceVar, 221232 | ((i5 << 3) & 896));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m(m2mVar, function0, gh5Var, i);
        }
    }

    public static final void b(l2m l2mVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1827046052);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l2mVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i & 384;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            rci rciVarM = ofj.M(iz4.j(new vz4(py8.d.d(wceVar)), new vz4(ay8.d.d(wceVar))), 0.0f, 0.0f, 14);
            ia3 ia3Var = jy9.p;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarF0 = ut3.F0(yg8.m(p510.V(o7lVarE, f), rciVarM, null, 0.0f, 6), y29.H);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
            rzi.y(true, null, 2131232818, 2131232817, 2131232819, wceVar, 6, 2);
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.sights_and_climb_upsell_variant_b_header);
            riy riyVar = riy.Size400;
            uhy uhyVar = new uhy(3);
            Boolean bool = Boolean.FALSE;
            tbi tbiVar = tbi.d;
            tbi tbiVar2 = a;
            vlfVar.y(bpyVar, null, uhyVar, null, riyVar, null, tbiVar2, 0, 0, bool, wceVar, 805330944, 0, 426);
            vlfVar.I(new bpy(R.string.sights_and_climb_upsell_variant_b_text), null, new uhy(3), o29.d, uiy.Size150, 0, 0, null, bool, tbiVar2, wceVar, 100687872, 0, 226);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, f));
            jy9.r.t(l2mVar.a, null, function0, null, null, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 48, 0, 4088);
            jwo.t(l7lVar, 128.0f, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(l2mVar, function0, i);
        }
    }

    public static final void c(n2m n2mVar, Function0 function0, gh5 gh5Var, rk5 rk5Var, int i) {
        n2mVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2134015814);
        int i2 = (wceVar.h(n2mVar) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(l7l.b) ? 256 : 128) | (wceVar.j(gh5Var) ? 2048 : 1024);
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (n2mVar instanceof m2m) {
            wceVar.F0(-2089789110);
            a((m2m) n2mVar, function0, gh5Var, wceVar, i2 & 8190);
            wceVar.w(false);
        } else {
            if (!(n2mVar instanceof l2m)) {
                throw yjx.p(wceVar, -2089790764, false);
            }
            wceVar.F0(-2089782214);
            b((l2m) n2mVar, function0, wceVar, i2 & 1022);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi(n2mVar, function0, gh5Var, i, (byte) 11);
        }
    }
}
