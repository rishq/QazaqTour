package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class weq {
    public static final IntRange a = new IntRange(6, 18, 1);
    public static final List b;
    public static final int c;

    static {
        Float fValueOf = Float.valueOf(0.16f);
        Float fValueOf2 = Float.valueOf(0.6f);
        Float fValueOf3 = Float.valueOf(0.69f);
        List listJ = iz4.j(fValueOf, fValueOf2, fValueOf3, Float.valueOf(0.31f), fValueOf3, Float.valueOf(0.87f), Float.valueOf(0.97f), Float.valueOf(0.75f), Float.valueOf(0.45f), Float.valueOf(0.36f), fValueOf, fValueOf, fValueOf);
        b = listJ;
        List list = listJ;
        list.getClass();
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            ea20.f();
            return;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        c = listJ.indexOf(Float.valueOf(fFloatValue));
    }

    public static final void a(l2r l2rVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        pk5 pk5Var;
        List list;
        boolean z = l2rVar.a;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1581120882);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l2rVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2;
        byte b2 = 7;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            pk5 pk5Var2 = qk5.a;
            if (z) {
                wceVar.F0(-265683914);
                boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var2) {
                    objO0 = new hxn(function1, (byte) 24);
                    wceVar.R0(objO0);
                }
                b((Function0) objO0, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-265562828);
                wceVar.w(false);
            }
            um umVar = l2rVar.b;
            tm tmVar = umVar instanceof tm ? (tm) umVar : null;
            List list2 = tmVar != null ? tmVar.a : null;
            if (list2 == null) {
                list2 = y9a.b;
            }
            if (list2.isEmpty()) {
                wceVar.F0(-264925964);
                wceVar.w(false);
            } else {
                wceVar.F0(-265431450);
                if (z) {
                    wceVar.F0(-265403240);
                    pk5Var = pk5Var2;
                    list = list2;
                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                    wceVar.w(false);
                } else {
                    pk5Var = pk5Var2;
                    list = list2;
                    wceVar.F0(-265345580);
                    wceVar.w(false);
                }
                bpy bpyVar = new bpy(R.string.trail_details_premium_insights_trail_features);
                boolean z3 = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new hxn(function1, (byte) 25);
                    wceVar.R0(objO1);
                }
                j2r.c(bpyVar, (Function0) objO1, null, szr.K(-1261944253, wceVar, new d01(list, b2)), wceVar, 3072);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(l2rVar, function1, i, b2);
        }
    }

    public static final void b(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1276241666);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bpy bpyVar = new bpy(R.string.visitations_section_title);
            zfx.b.getClass();
            float f = y29.E;
            float f2 = y29.G;
            j2r.d(bpyVar, new cso(f, f, f, f2), f2, null, szr.K(-2132298459, wceVar, new fgp(function0, (byte) 8)), szr.K(-38092106, wceVar, new kn(function0, (byte) 20)), wceVar, 221184, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 9);
        }
    }
}
