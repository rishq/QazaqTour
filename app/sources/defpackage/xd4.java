package defpackage;

import android.graphics.Color;
import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class xd4 {
    public static final Set a = w52.a0(new jd4[]{jd4.NotJoined, jd4.Left});
    public static final float b = 256.0f;
    public static final float c = 72.0f;
    public static final float d = 48.0f;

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
    public static final void a(rd4 rd4Var, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        boolean z;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(553342049);
        if ((i & 6) == 0) {
            i2 = i | (wceVar2.j(rd4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            ofj ofjVar = al6.h;
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(phw.i(phw.e(l7lVar, 1.0f), b, 0.0f, 2), y29.G);
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(ofjVar, ia3Var, wceVar2, 6);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            int i3 = i2;
            x05 x05VarA2 = v05.a(new j42(y29.D, true, new b31((byte) 25)), ia3Var, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            ja3 ja3Var = jy9.l;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar2, 54);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarE);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            ld4 ld4Var = rd4Var.a;
            String str = rd4Var.c;
            kd4 kd4Var = ld4Var.i;
            p45.c(ld4Var.e, null, phw.n(l7lVar, c), null, ofj.h, wceVar2, 1573296, 4024);
            if (str == null && kd4Var.a != jd4.Joined) {
                z = false;
                wceVar2.F0(933171830);
                fd4 fd4Var = ld4Var.j;
                if (fd4Var == null) {
                    wceVar2.F0(933171829);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(933171830);
                    d(fd4Var, wceVar2, 0);
                    Unit unit = Unit.a;
                    wceVar2.w(false);
                }
                wceVar2.w(false);
            } else {
                wceVar2.F0(933324536);
                if (str == null) {
                    wceVar2.F0(933324535);
                    z = false;
                    wceVar2.w(false);
                } else {
                    z = false;
                    wceVar2.F0(933324536);
                    c(str, wceVar2, 0);
                    Unit unit2 = Unit.a;
                    wceVar2.w(false);
                }
                wceVar2.w(z);
            }
            wceVar2.w(true);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(ld4Var.c);
            riy riyVar = riy.Size300;
            mx8 mx8Var = zfx.a;
            f29 f29Var = f29.d;
            boolean z2 = z;
            vlfVar.y(apyVarF, null, null, f29Var, riyVar, null, null, 2, 2, null, wceVar2, 113270784, 0, 614);
            lyw lywVar = rd4Var.g;
            if (lywVar == null) {
                wceVar2.F0(-1371835700);
                wceVar2.w(z2);
            } else {
                wceVar2.F0(-1371835699);
                e(lywVar.b, lywVar.a, lywVar.d, wceVar2, z2 ? 1 : 0);
                Unit unit3 = Unit.a;
                wceVar2.w(z2);
            }
            vlfVar.C(dpy.f(ld4Var.d), tiy.Size200, null, null, null, f29Var, 2, 3, null, wceVar2, 14155824, 0, 796);
            wceVar2.w(true);
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy(rd4Var.b);
            bpy bpyVar = new bpy((ld4Var.f == id4.Ended || !a.contains(kd4Var.a)) ? R.string.for_you_challenge_card_button_description : R.string.for_you_challenge_card_button_description_not_joined);
            xp3 xp3Var = xp3.MEDIUM;
            float f = bq3.a;
            jy9Var.v(apyVar, bpyVar, function0, new zp3(b29.d, c29.d), bq3.a(e19.d.d(wceVar2), l29.d.d(wceVar2), 0L, 0L, wceVar2, 12), xp3Var, true, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, y29.E, 0.0f, 0.0f, 13), null, false, null, null, 0, 0, wceVar2, ((i3 << 3) & 896) | 1769472, 0, 32512);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(rd4Var, function0, i, (byte) 8);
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
    public static final void b(rd4 rd4Var, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        Object fctVar;
        o7l o7lVarC;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1220632175);
        int i2 = i | (wceVar.j(rd4Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            String str = rd4Var.d;
            String str2 = rd4Var.e;
            if (((Boolean) wceVar.n(b39.g)).booleanValue() && str2 != null) {
                str = str2;
            }
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            boolean zH = wceVar.h(str) | wceVar.g(jD);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                if (str != null) {
                    try {
                        ect ectVar = gct.c;
                        fctVar = new vz4(uq50.b(Color.parseColor(str)));
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    if (fctVar instanceof fct) {
                        fctVar = null;
                    }
                    vz4 vz4Var = (vz4) fctVar;
                    if (vz4Var != null) {
                        jD = vz4Var.a;
                    }
                }
                objO0 = new vz4(jD);
                wceVar.R0(objO0);
            }
            long j = ((vz4) objO0).a;
            String strD0 = uq50.d0(wceVar, R.string.for_you_challenge_card_button_label);
            o7l o7lVarN = yg8.n(hzg.i(o7lVar, pwt.b(y29.m)), j, bb20.k);
            l7l l7lVar = l7l.b;
            if (function1 == null || (o7lVarC = b.c(l7lVar, false, strD0, null, function1, 13)) == null) {
                o7lVarC = l7lVar;
            }
            o7l o7lVarD = o7lVarN.d(o7lVarC);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new gq3((byte) 23);
                wceVar.R0(objO1);
            }
            o7l o7lVarC2 = yhv.c(o7lVarD, true, (Function1) objO1);
            mok mokVarC = rj3.c(jy9.c, true);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC2);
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
            String str3 = rd4Var.f;
            if (str3 == null) {
                wceVar.F0(786383365);
                wceVar.w(false);
            } else {
                wceVar.F0(786383366);
                p45.c(str3, null, fk3.a.b(l7lVar), null, ofj.g, wceVar, 1572912, 4024);
                wceVar.w(false);
            }
            a(rd4Var, function0, wceVar, i2 & 126);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) rd4Var, function0, (b4e) function1, (Object) o7lVar, i, (byte) 10);
        }
    }

    public static final void c(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(741302435);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            y8x y8xVar = y8x.a;
            apy apyVarF = dpy.f(str);
            mx8 mx8Var = zfx.a;
            y8xVar.a(apyVarF, new q8x(yx8.d, b29.d), null, j8x.Strong, m8x.Sm, null, false, wceVar, 27648, 228);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 2);
        }
    }

    public static final void d(fd4 fd4Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1264454318);
        int i2 = (wceVar.j(fd4Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            e3o e3oVar = e3o.c;
            List<String> list = fd4Var.a;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            for (String str : list) {
                str.getClass();
                arrayList.add(new uw2("", false, new sw2(str)));
            }
            e3oVar.k(arrayList, null, null, qw2.XSmall, wceVar, 27648, 6);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(fd4Var.b);
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVarF, null, null, f29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(fd4Var, i, (byte) 14);
        }
    }

    public static final void e(String str, String str2, pyw pywVar, rk5 rk5Var, int i) {
        boolean z;
        int i2;
        l7l l7lVar;
        String str3;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(330603743);
        int i3 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.j(pywVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (str == null) {
                wceVar.F0(1840957423);
                wceVar.w(false);
                i2 = i3;
                z = false;
                l7lVar = l7lVar2;
            } else {
                z = false;
                i2 = i3;
                l7lVar = l7lVar2;
                vlfVar.I(jg3.d(wceVar, 1840957424, str), null, null, f29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar = wceVar;
                wceVar.w(false);
            }
            String str4 = null;
            if (szr.D(wceVar)) {
                if (pywVar != null && (str3 = pywVar.b) != null) {
                    str4 = str3;
                } else if (pywVar != null) {
                    str4 = pywVar.a;
                }
            } else if (pywVar != null) {
                str4 = pywVar.a;
            }
            if (str4 != null) {
                wceVar.F0(1841386650);
                float f = d;
                p45.c(str4, str2, phw.w(phw.q(l7lVar, 0.0f, 0.0f, f, f, 3), 3), null, ofj.h, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 1573248, 4024);
                wceVar.w(z);
            } else {
                wceVar.F0(1841770616);
                if (str2 == null) {
                    wceVar.F0(1841770615);
                    wceVar.w(z);
                } else {
                    vlfVar.I(jg3.d(wceVar, 1841770616, str2), null, null, f29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    wceVar.w(z);
                    Unit unit = Unit.a;
                }
                wceVar.w(z);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me(str, str2, pywVar, i, (byte) 18);
        }
    }
}
