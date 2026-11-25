package defpackage;

import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hrw {
    static {
        isg.H(new uw2("", false, new sw2(d())), new uw2("", false, new sw2(d())), new uw2("", false, new sw2(d())));
        isg.H(new uw2("", false, new rw2(2131230935)), new uw2("", false, new rw2(2131230936)), new uw2("", false, new rw2(2131230937)));
    }

    public static final void a(im10 im10Var, irw irwVar, rk5 rk5Var, int i) {
        int i2;
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(625661526);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(im10Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(irwVar) ? 32 : 16;
        }
        int i3 = i & 384;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            jy9.t.C(null, null, 0.0f, wceVar, 3072, 7);
            ja3 ja3Var = jy9.m;
            j42 j42Var = new j42(irwVar.c, true, new b31((byte) 25));
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 20.0f, 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            wceVar = wceVar;
            e3o.c.k(im10Var.b, null, null, irwVar.a, wceVar, 24576, 6);
            vlf vlfVar = vlf.u;
            bpy bpyVar = im10Var.a;
            mx8 mx8Var = zfx.a;
            b = 1;
            vlfVar.I(bpyVar, null, new uhy(3), l29.d, irwVar.b, 0, 0, null, null, null, wceVar, 0, 0, 994);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new frw(im10Var, irwVar, i, b);
        }
    }

    public static final void b(im10 im10Var, o7l o7lVar, rk5 rk5Var, int i) {
        irw irwVar;
        im10Var.getClass();
        km10 km10Var = im10Var.c;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-606798177);
        int i2 = (wceVar.h(im10Var) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            irw irwVar2 = krw.a;
            km10Var.getClass();
            int i3 = jrw.a[km10Var.ordinal()];
            if (i3 == 1) {
                irwVar = krw.a;
            } else {
                if (i3 != 2) {
                    k530.a();
                    return;
                }
                irwVar = krw.b;
            }
            int i4 = grw.a[km10Var.ordinal()];
            if (i4 == 1) {
                wceVar.F0(982511980);
                c(im10Var, irwVar, wceVar, (i2 & 14) | 384);
                wceVar.w(false);
            } else {
                if (i4 != 2) {
                    throw yjx.p(wceVar, 982509518, false);
                }
                wceVar.F0(982515371);
                a(im10Var, irwVar, wceVar, (i2 & 14) | 384);
                wceVar.w(false);
            }
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(im10Var, o7lVar, i, (byte) 5);
        }
    }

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
    public static final void c(im10 im10Var, irw irwVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(895722976);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(im10Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(irwVar) ? 32 : 16;
        }
        int i3 = i & 384;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ia3 ia3Var = jy9.p;
            j42 j42Var = new j42(irwVar.c, true, new b31((byte) 25));
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            long jD = u09.d.d(wceVar);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(yg8.n(o7lVarE, jD, pwt.b(y29.E)), y29.D, y29.G);
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            e3o.c.k(im10Var.b, null, null, irwVar.a, wceVar, 24576, 6);
            vlf.u.I(im10Var.a, null, new uhy(3), l29.d, irwVar.b, 0, 0, null, null, null, wceVar, 0, 0, 994);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new frw(im10Var, irwVar, i, (byte) 0);
        }
    }

    public static final String d() {
        IntRange intRange = new IntRange(1000000, 9999999, 1);
        bxr bxrVar = cxr.b;
        bxrVar.getClass();
        try {
            return "https://api-v5.alltrails.com/api/alltrails/v3/profile_photos/" + gfj.e0(bxrVar, intRange) + "/image?size=small&key=" + z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=") + "&show_placeholder=yes";
        } catch (IllegalArgumentException e) {
            wg3.r(e.getMessage());
            return null;
        }
    }
}
