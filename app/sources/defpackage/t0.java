package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t0 {
    public static final void a(k2r k2rVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(977798180);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(k2rVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            azz azzVar = k2rVar.a;
            pk5 pk5Var = qk5.a;
            if (azzVar == null) {
                wceVar.F0(1117565746);
                wceVar.w(false);
            } else {
                wceVar.F0(1117565747);
                boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z || objO0 == pk5Var) {
                    objO0 = new mc10(function1);
                    wceVar.R0(objO0);
                }
                syi.r(azzVar, k2rVar.b, (mc10) objO0, jvz.g, null, wceVar, 4096, 16);
                wceVar = wceVar;
                wceVar.w(false);
            }
            jrq jrqVar = k2rVar.c;
            irq irqVar = jrqVar instanceof irq ? (irq) jrqVar : null;
            irq irqVar2 = (irqVar == null || irqVar.a.isEmpty()) ? null : irqVar;
            sux suxVar = k2rVar.d;
            rux ruxVar = suxVar instanceof rux ? (rux) suxVar : null;
            if (irqVar2 == null) {
                wceVar.F0(1118099752);
                wceVar.w(false);
            } else {
                bpy bpyVarH = yjx.h(1118099753, R.string.trail_details_poi_section_title, wceVar);
                boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new q0(function1, (byte) 0);
                    wceVar.R0(objO1);
                }
                j2r.c(bpyVarH, (Function0) objO1, null, szr.K(435039830, wceVar, new r0(irqVar2, (byte) 0)), wceVar, 3072);
                wceVar.w(false);
            }
            if (irqVar2 == null || ruxVar == null) {
                wceVar.F0(1118586174);
                wceVar.w(false);
            } else {
                wceVar.F0(1118536202);
                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                wceVar.w(false);
            }
            if (ruxVar == null) {
                wceVar.F0(1118612833);
                wceVar.w(false);
            } else {
                bpy bpyVarH2 = yjx.h(1118612834, R.string.surface_type_title, wceVar);
                boolean z3 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO2 = wceVar.o0();
                if (z3 || objO2 == pk5Var) {
                    objO2 = new q0(function1, (byte) 1);
                    wceVar.R0(objO2);
                }
                j2r.c(bpyVarH2, (Function0) objO2, null, szr.K(604183605, wceVar, new r0(ruxVar, (byte) 1)), wceVar, 3072);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(k2rVar, function1, i, (byte) 0);
        }
    }
}
