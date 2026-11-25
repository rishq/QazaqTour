package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ab10 implements y3e {
    public final /* synthetic */ uhl b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ zn5 d;
    public final /* synthetic */ hqw e;
    public final /* synthetic */ Function1 f;

    public ab10(uhl uhlVar, tfg tfgVar, zn5 zn5Var, hqw hqwVar, Function1 function1) {
        this.b = uhlVar;
        this.c = tfgVar;
        this.d = zn5Var;
        this.e = hqwVar;
        this.f = function1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        fb10 fb10Var = (fb10) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Number) obj3).intValue();
        fb10Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(fb10Var) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.e(l7lVar, 1.0f), pwt.b(y29.m));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            oo3.h(cn3.o0(fb10Var.b(), wceVar, 0), null, fk3.a.b(l7lVar), null, ofj.g, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
            wceVar.F0(-903198381);
            elj eljVarV = shj.V(fb10Var.a(), wceVar, 0);
            rkj rkjVarW = jq6.W(wceVar);
            boolean zH = wceVar.h(rkjVarW);
            Object objO0 = wceVar.o0();
            uhl uhlVar = this.b;
            pk5 pk5Var = qk5.a;
            Continuation continuation = null;
            if (zH || objO0 == pk5Var) {
                objO0 = new wa10(rkjVarW, uhlVar, (Continuation) null);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, rkjVarW, (Function2) objO0);
            boolean zH2 = wceVar.h(rkjVarW);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new wa10(uhlVar, rkjVarW, (Continuation) null);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, rkjVarW, (Function2) objO1);
            boolean zH3 = wceVar.h(rkjVarW) | wceVar.j(eljVarV);
            Object objO2 = wceVar.o0();
            if (zH3 || objO2 == pk5Var) {
                objO2 = new qs00((Object) rkjVarW, (Object) eljVarV, continuation, (byte) 12);
                wceVar.R0(objO2);
            }
            isg.m(eljVarV, rkjVarW, (Function2) objO2, wceVar);
            float f = y29.G;
            o7l o7lVarJ0 = ut3.J0(l7lVar, f, f, f, 0.0f, 8);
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
            e0t.o.A(this.c.b.size(), this.e.g(), rkjVarW.f(), null, null, wceVar, 6);
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13);
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            zn5 zn5Var = this.d;
            v5g.k(l29Var, zn5Var.d, o7lVarJ1, false, wceVar, 0, 8);
            elj eljVarD = rkjVarW.d();
            float f2 = y29.C;
            e78.b(eljVarD, phw.v(phw.e(ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), 1.0f), 3), false, 0, null, wceVar, 0, 0, 4194300);
            zfj.b(fb10Var.getTitle(), phw.e(l7lVar, 1.0f), wceVar, 48);
            vlf.u.C(new bpy(R.string.trail_advanced_conditions_unentitled_card_subtitle), tiy.Size100, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, f2, 0.0f, 0.0f, 13), null, new uhy(3), l29Var, 0, 0, null, wceVar, 48, 0, 968);
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1454268668, wceVar, new erx(zn5Var, fb10Var, this.f, (byte) 1)), wceVar, 3120, 4);
            jwo.r(wceVar, true, false, true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}
