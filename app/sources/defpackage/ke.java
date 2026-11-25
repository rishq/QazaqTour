package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.bindgen.Value;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ke {
    public static final void a(String str, Function1 function1, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        Function1 function3;
        Function2 function4;
        str.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-230654639);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function3 = function1;
            i2 |= wceVar.j(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        if ((i & 384) == 0) {
            function4 = function2;
            i2 |= wceVar.j(function4) ? 256 : 128;
        } else {
            function4 = function2;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 << 3;
            b(new vd20(5L, 22L, u.j("https://", str, "/wmts/overlay/wildfireBoundaries/{z}/{x}/{y}?key=", z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=")), "overlay.wildfireBoundaries"), null, function3, function4, wceVar, (i3 & 896) | 48 | (i3 & 7168));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) str, (Object) function1, (Object) function2, i, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(vd20 vd20Var, Double d, Function1 function1, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        Function2 function3;
        wce wceVar;
        boolean z;
        String str = vd20Var.b;
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1012609624);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(vd20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function3 = function2;
            i2 |= wceVar2.j(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            ce ceVar = new ce(vd20Var, (byte) 0);
            wceVar2.G0(-1894474827);
            ud20 ud20Var = (ud20) al6.K0(new Object[0], ud20.B, null, new ge(str, ceVar, (byte) 0), wceVar2, 72, 0);
            wceVar2.w(false);
            pgj.j(str, vd20Var.c, vd20Var.d, function3, true, Long.valueOf(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME), wceVar2, (i2 & 7168) | 221184, 0);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                y4c y4cVar = new y4c("case");
                y4c y4cVar2 = new y4c("==");
                y4cVar2.e("isActive");
                y4cVar2.j(true);
                Unit unit = Unit.a;
                y4cVar.b.add(y4cVar2.c());
                y4cVar.l(224.0d, 73.0d, 46.0d, 1.0d);
                y4cVar.l(128.0d, 128.0d, 128.0d, 1.0d);
                Unit unit2 = Unit.a;
                objO0 = y4cVar.c();
                wceVar2.R0(objO0);
            }
            b5c b5cVar = (b5c) objO0;
            uex uexVarR = wgj.R("overlay.wildfireBoundaries.marker.active", R.drawable.marker_wildfire_active, null, null, null, null, wceVar2, 6, 124);
            uex uexVarR2 = wgj.R("overlay.wildfireBoundaries.marker.inactive", R.drawable.marker_wildfire_inactive, null, null, null, null, wceVar2, 6, 124);
            Unit unit3 = Unit.a;
            boolean zH = wceVar2.h(uexVarR) | wceVar2.h(uexVarR2);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new ie(uexVarR, uexVarR2, null);
                wceVar2.R0(objO1);
            }
            f6j.b(unit3, (y3e) objO1, wceVar2, 6);
            Object objD = d6e.d(-700871750, -492369756, wceVar2);
            if (objD == pk5Var) {
                objD = new iyc();
                wceVar2.R0(objD);
            }
            wceVar2.w(false);
            iyc iycVar = (iyc) objD;
            ((nqw) iycVar.F).setValue(new jdx("wildfireBoundaries"));
            ((nqw) iycVar.i).setValue(new s05(b5cVar));
            ((nqw) iycVar.n).setValue(new rl9((d != null ? d.doubleValue() : 1.0d) * 0.25d));
            d0f.g(ud20Var, "overlay.wildfireBoundaries.fill", iycVar, wceVar2, 56);
            wceVar2.w(false);
            wceVar2.G0(986585308);
            wceVar2.G0(-492369756);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new ybi();
                wceVar2.R0(objO2);
            }
            wceVar2.w(false);
            ybi ybiVar = (ybi) objO2;
            ((nqw) ybiVar.c0).setValue(new jdx("wildfireBoundaries"));
            ((nqw) ybiVar.r).setValue(new s05((Value) b5cVar));
            ((nqw) ybiVar.X).setValue(new rl9(3.0d));
            if (d != null) {
                ((nqw) ybiVar.L).setValue(new rl9(d.doubleValue()));
            }
            wceVar = wceVar2;
            yqk.l(ud20Var, "overlay.wildfireBoundaries.line", ybiVar, wceVar, 56);
            wceVar.w(false);
            wceVar.G0(830656548);
            wceVar.G0(-492369756);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new cyx();
                wceVar.R0(objO3);
            }
            wceVar.w(false);
            cyx cyxVar = (cyx) objO3;
            ((nqw) cyxVar.T0).setValue(new jdx("wildfireBoundaries"));
            String str2 = uexVarR.a;
            String str3 = uexVarR2.a;
            y4c y4cVar3 = new y4c("case");
            y4c y4cVar4 = new y4c("==");
            y4cVar4.e("isActive");
            y4cVar4.j(true);
            Unit unit4 = Unit.a;
            y4cVar3.b.add(y4cVar4.c());
            y4cVar3.h(str2);
            y4cVar3.h(str3);
            ((nqw) cyxVar.e).setValue(new peg(y4cVar3.c(), null));
            cyxVar.b(t7g.d);
            ((nqw) cyxVar.b).setValue(new lg3(true));
            ((nqw) cyxVar.d).setValue(new lg3(true));
            if (d != null) {
                ((nqw) cyxVar.p0).setValue(new rl9(d.doubleValue()));
            }
            e9j.z(ud20Var, "overlay.wildfireBoundaries.marker", cyxVar, wceVar, 56);
            wceVar.w(false);
            if (function1 != null) {
                wceVar.F0(1199522351);
                boolean z2 = (i2 & 896) == 256;
                Object objO4 = wceVar.o0();
                if (z2 || objO4 == pk5Var) {
                    z = false;
                    objO4 = new de(function1, 0 == true ? 1 : 0);
                    wceVar.R0(objO4);
                } else {
                    z = false;
                }
                wv7.g("overlay.wildfireBoundaries.fill", function1, (Function2) objO4, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 6);
                wceVar.w(z);
            } else {
                wceVar.F0(1199901946);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) vd20Var, (Object) d, (Object) function1, (Object) function2, i, (byte) 0);
        }
    }
}
