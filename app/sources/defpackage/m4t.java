package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m4t {
    static {
        List listJ = iz4.j(to5.Obstructions, to5.Wildlife, to5.Overgrown, to5.PoisonousPlants, to5.Flooded, to5.Eroded, to5.Muddy, to5.Snow, to5.Icy);
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        int i = 0;
        for (Object obj : listJ) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            to5 to5Var = (to5) obj;
            arrayList.add(new qo5(to5Var, to5Var.name(), i));
            i = i2;
        }
        isg.c0(arrayList);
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
    public static final void a(y4t y4tVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2;
        tfg tfgVar = y4tVar.c;
        function1.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(49269149);
        int i2 = i | (wceVar3.h(y4tVar) ? 4 : 2) | (wceVar3.j(function1) ? 32 : 16) | (wceVar3.h(o7lVar) ? 256 : 128);
        if (wceVar3.t0(i2 & 1, (i2 & 147) != 146)) {
            to5 to5Var = y4tVar.d;
            boolean zH = wceVar3.h(tfgVar);
            Object objO0 = wceVar3.o0();
            pk5 pk5Var = qk5.a;
            Object obj = objO0;
            if (zH || objO0 == pk5Var) {
                int iA = rjk.a(jz4.q(10, tfgVar));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                for (qo5 qo5Var : tfgVar.b) {
                    to5 to5Var2 = qo5Var.a;
                    linkedHashMap.put(to5Var2, new jl4(qo5Var.b, d0f.Y0(to5Var2)));
                }
                wceVar3.R0(linkedHashMap);
                obj = linkedHashMap;
            }
            Map map = (Map) obj;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarE, f, 0.0f, 2);
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, ik5.g);
            h7z.f(wceVar3, q2qVarP, ik5.f);
            h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar3, ik5.k);
            h7z.f(wceVar3, o7lVarF, ik5.d);
            u3t u3tVar = y4tVar.a;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO1 = wceVar3.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new jrr(function1, (byte) 8);
                wceVar3.R0(objO1);
            }
            b(u3tVar, (Function0) objO1, wceVar3, 0);
            egc egcVar = egc.j;
            tfg tfgVarC0 = isg.c0(map.values());
            jl4 jl4Var = to5Var != null ? (jl4) map.get(to5Var) : null;
            boolean zJ = wceVar3.j(map) | (i3 == 32);
            Object objO2 = wceVar3.o0();
            if (zJ || objO2 == pk5Var) {
                objO2 = new ha0(map, function1);
                wceVar3.R0(objO2);
            }
            egcVar.A(tfgVarC0, null, jl4Var, (Function1) objO2, c9g.b, wceVar3, 1769472, 6);
            wce wceVar4 = wceVar3;
            j740.b(y05.a, to5Var != null, null, null, null, null, szr.K(173213931, wceVar4, new xun(y4tVar, function1, (byte) 14)), wceVar4, 1572870, 30);
            if (y4tVar.f) {
                wceVar4.F0(306133136);
                e3o e3oVar = e3o.u;
                bpy bpyVar = new bpy(R.string.report_conditions_toast_error);
                boolean z2 = i3 == 32;
                Object objO3 = wceVar4.o0();
                if (z2 || objO3 == pk5Var) {
                    objO3 = new jrr(function1, (byte) 9);
                    wceVar4.R0(objO3);
                }
                e3oVar.f(bpyVar, (Function0) objO3, null, c39.LONG, null, null, null, null, null, null, null, false, wceVar4, 3072, 0, 4084);
                wce wceVar5 = wceVar4;
                wceVar5.w(false);
                wceVar2 = wceVar5;
            } else {
                wceVar4.F0(306408943);
                wceVar4.w(false);
                wceVar2 = wceVar4;
            }
            wceVar2.w(true);
            wceVar = wceVar2;
        } else {
            wceVar3.w0();
            wceVar = wceVar3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q(y4tVar, function1, o7lVar, i, (byte) 20);
        }
    }

    public static final void b(u3t u3tVar, Function0 function0, rk5 rk5Var, int i) {
        cpy cpyVarE;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-774814009);
        int i2 = (wceVar.h(u3tVar) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            float f = y29.C;
            o7l o7lVarH0 = ut3.H0(o7lVarE, 0.0f, f, 1);
            idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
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
            vlfVar.y(new bpy(R.string.report_conditions_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            if (u3tVar.equals(s3t.a)) {
                cpyVarE = new bpy(R.string.report_conditions_subtitle_current_location);
            } else if (!(u3tVar instanceof t3t)) {
                k530.a();
                return;
            } else {
                vie vieVar = ((t3t) u3tVar).a;
                cpyVarE = dpy.e(R.string.condition_report_sheet_coordinates, new apy(k4q.I(vieVar.b)), new apy(k4q.I(vieVar.c)));
            }
            cpy cpyVar = cpyVarE;
            tiy tiyVar = tiy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.C(cpyVar, tiyVar, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar = wceVar;
            wceVar.w(true);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            vlfVar2.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), null, false, a8g.SMALL, null, null, function0, wceVar, ((i2 << 21) & 234881024) | 196608, 216);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(u3tVar, function0, i, (byte) 8);
        }
    }
}
