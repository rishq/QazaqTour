package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class mu20 {
    public static final List a = iz4.j(g50.OVERNIGHT_SPOT, g50.WATER, g50.NAVIGATION, g50.LANDMARK, g50.EVENT_MARKER, g50.OTHER);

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
    public static final void a(ou20 ou20Var, hu20 hu20Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-947160634);
        int i2 = (i & 6) == 0 ? (wceVar.h(ou20Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(hu20Var) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.F0(311703681);
            List list = a;
            int iA = rjk.a(jz4.q(10, list));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
            for (Object obj : list) {
                g50 g50Var = (g50) obj;
                linkedHashMap.put(obj, new jl4(uq50.d0(wceVar, i(g50Var)), h(g50Var)));
            }
            wceVar.w(false);
            tfg tfgVarC0 = isg.c0(CollectionsKt.M0(linkedHashMap.values()));
            jl4 jl4Var = (jl4) linkedHashMap.get(ou20Var.b);
            egc egcVar = egc.j;
            o7l o7lVarH0 = ut3.H0(l7l.b, 0.0f, y29.G, 1);
            boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(linkedHashMap) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new y5z(linkedHashMap, hu20Var, ou20Var, (byte) 17);
                wceVar.R0(objO0);
            }
            egcVar.A(tfgVarC0, o7lVarH0, jl4Var, (Function1) objO0, a9g.b, wceVar, 1769472, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ju20(ou20Var, hu20Var, i, (byte) 1);
        }
    }

    public static final void b(ou20 ou20Var, hu20 hu20Var, rk5 rk5Var, int i) {
        int i2;
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1656149996);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(ou20Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(hu20Var) ? 32 : 16;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.l;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, y29.D, 0.0f, 11);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            b = 0;
            vlfVar.y(new bpy(ou20Var.a.getCategoryPickerTitle()), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            Integer categoryPickerSubtitle = ou20Var.a.getCategoryPickerSubtitle();
            if (categoryPickerSubtitle == null) {
                wceVar.F0(-190815464);
                wceVar.w(false);
            } else {
                wceVar.F0(-190815463);
                int iIntValue = categoryPickerSubtitle.intValue();
                zfx.b.getClass();
                vlfVar.I(jwo.g(l7lVar, y29.A, wceVar, iIntValue), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar.w(false);
            }
            wceVar.w(true);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            String strD0 = uq50.d0(wceVar, R.string.close_button_content_description);
            String strD1 = uq50.d0(wceVar, R.string.close_button_content_description);
            boolean z = ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new xp10(hu20Var, ou20Var, (byte) 10);
                wceVar.R0(objO0);
            }
            vlfVar2.r(bx8Var, strD0, strD1, null, false, null, null, null, (Function0) objO0, wceVar, 0, 248);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            b = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ju20(ou20Var, hu20Var, i, b);
        }
    }

    public static final void c(ou20 ou20Var, hu20 hu20Var, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1399994490);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ou20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(hu20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            w2l.k.N0(szr.K(1644251486, wceVar, new x9w(ou20Var, hu20Var, (byte) 18)), null, function1, 0L, wceVar, (i2 & 896) | 24582);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(ou20Var, hu20Var, function1, i, (byte) 17);
        }
    }

    public static final void d(ou20 ou20Var, hu20 hu20Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2125441770);
        int i2 = i | (wceVar.h(ou20Var) ? 4 : 2) | (wceVar.h(hu20Var) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            int i3 = i2 & 126;
            b(ou20Var, hu20Var, wceVar, i3);
            a(ou20Var, hu20Var, wceVar, i3);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iu20(ou20Var, hu20Var, o7lVar2, i, (byte) 0);
        }
    }

    public static final void e(pu20 pu20Var, hu20 hu20Var, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        pu20Var.getClass();
        hu20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1248241349);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pu20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(hu20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (pu20Var instanceof nu20) {
            wceVar.F0(1264068969);
            wceVar.w(false);
        } else {
            if (!(pu20Var instanceof ou20)) {
                throw yjx.p(wceVar, 1264067063, false);
            }
            wceVar.F0(531498996);
            c((ou20) pu20Var, hu20Var, function1, wceVar, i2 & 1022);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(pu20Var, hu20Var, function1, i, (byte) 16);
        }
    }

    public static final void f(pu20 pu20Var, hu20 hu20Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        hu20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1247131678);
        int i2 = i | (wceVar.h(pu20Var) ? 4 : 2) | (wceVar.h(hu20Var) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = pu20Var instanceof ou20;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-1832460152);
                o7l o7lVarH0 = ut3.H0(l7lVar, y29.G, 0.0f, 2);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
                a((ou20) pu20Var, hu20Var, wceVar, i2 & 126);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(-1832283328);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ku20(pu20Var, hu20Var, o7lVar2, i, (byte) 1);
        }
    }

    public static final void g(pu20 pu20Var, hu20 hu20Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        hu20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2006826036);
        int i2 = i | (wceVar.h(pu20Var) ? 4 : 2) | (wceVar.h(hu20Var) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = pu20Var instanceof ou20;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-590072075);
                o7l o7lVarH0 = ut3.H0(l7lVar, y29.G, 0.0f, 2);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
                b((ou20) pu20Var, hu20Var, wceVar, i2 & 126);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(-589894290);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ku20(pu20Var, hu20Var, o7lVar2, i, (byte) 0);
        }
    }

    public static final x8g h(g50 g50Var) {
        g50Var.getClass();
        switch (lu20.a[g50Var.ordinal()]) {
            case 1:
                mx8 mx8Var = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                return gx8.g;
            case 2:
                mx8 mx8Var3 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                return ax8.t;
            case 3:
                mx8 mx8Var5 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var6 = mx8.a;
                return bx8.H;
            case 4:
                mx8 mx8Var7 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var8 = mx8.a;
                return gx8.C;
            case 5:
                mx8 mx8Var9 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var10 = mx8.a;
                return gx8.f;
            case 6:
                mx8 mx8Var11 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var12 = mx8.a;
                return ax8.s;
            default:
                k530.a();
                return null;
        }
    }

    public static final int i(g50 g50Var) {
        g50Var.getClass();
        switch (lu20.a[g50Var.ordinal()]) {
            case 1:
                return R.string.custom_route_waypoints_category_other;
            case 2:
                return R.string.custom_route_waypoints_category_overnight_spot;
            case 3:
                return R.string.custom_route_waypoints_category_water;
            case 4:
                return R.string.custom_route_waypoints_category_navigation;
            case 5:
                return R.string.custom_route_waypoints_category_landmark;
            case 6:
                return R.string.custom_route_waypoints_category_event_marker;
            default:
                k530.a();
                return 0;
        }
    }
}
