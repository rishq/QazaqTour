package defpackage;

import android.content.res.Configuration;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gbf implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ xbf c;
    public final /* synthetic */ q31 d;
    public final /* synthetic */ q2e e;
    public final /* synthetic */ jv1 f;

    public /* synthetic */ gbf(xbf xbfVar, q31 q31Var, q2e q2eVar, jv1 jv1Var, int i) {
        this.c = xbfVar;
        this.d = q31Var;
        this.e = q2eVar;
        this.f = jv1Var;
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        yp8 yp8Var;
        vuh vuhVar;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    final xbf xbfVar = this.c;
                    ArrayList arrayList = xbfVar.c;
                    Configuration configuration = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
                    WeakHashMap weakHashMap = p530.x;
                    gog gogVarJ = uq50.j(wsy.a(wceVar).l, wceVar);
                    float fA = gogVarJ.a() + gogVarJ.d();
                    final float f = configuration.screenWidthDp;
                    final float f2 = configuration.screenHeightDp - fA;
                    boolean zJ = wceVar.j(arrayList);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new gf4(arrayList, (byte) 2);
                        wceVar.R0(objO0);
                    }
                    yp8 yp8VarB = k0p.b(0, 0, 3, wceVar, (Function0) objO0);
                    boolean zH = wceVar.h(yp8VarB);
                    jv1 jv1Var = this.f;
                    boolean zH2 = zH | wceVar.h(jv1Var) | wceVar.j(arrayList);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        z1c z1cVar = new z1c((Object) yp8VarB, (Object) jv1Var, (Object) arrayList, (Continuation) null, (byte) 15);
                        yp8Var = yp8VarB;
                        wceVar.R0(z1cVar);
                        objO1 = z1cVar;
                    } else {
                        yp8Var = yp8VarB;
                    }
                    isg.k(wceVar, yp8Var, (Function2) objO1);
                    l7l l7lVar = l7l.b;
                    o7l o7lVarN = yg8.n(phw.r(phw.g(l7lVar, f2), f), uq50.c(4280427042L), bb20.k);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar2);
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
                    final yp8 yp8Var2 = yp8Var;
                    final q31 q31Var = this.d;
                    ln1.c(yp8Var2, null, null, null, 1, 0.0f, null, null, false, null, null, null, null, szr.K(571879200, wceVar, new a4e() { // from class: hbf
                        @Override // defpackage.a4e
                        public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                            int iIntValue2 = ((Integer) obj4).intValue();
                            rk5 rk5Var2 = (rk5) obj5;
                            int iIntValue3 = ((Integer) obj6).intValue();
                            ((wzo) obj3).getClass();
                            if ((iIntValue3 & 48) == 0) {
                                iIntValue3 |= ((wce) rk5Var2).f(iIntValue2) ? 32 : 16;
                            }
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                xbf xbfVar2 = xbfVar;
                                c5s c5sVar = (c5s) xbfVar2.c.get(iIntValue2);
                                boolean zH3 = wceVar2.h(c5sVar);
                                Object objO2 = wceVar2.o0();
                                if (zH3 || objO2 == qk5.a) {
                                    objO2 = new y5(q31Var, c5sVar, iIntValue2, (byte) 3);
                                    wceVar2.R0(objO2);
                                }
                                hj30.p(yp8Var2, iIntValue2, c5sVar, nw4.q(u84.O(f, wceVar2), u84.O(f2, wceVar2), ((c5s) xbfVar2.c.get(iIntValue2)).d), (Function0) objO2, wceVar2, iIntValue3 & SyslogConstants.LOG_ALERT);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 24576, 24576, 16366);
                    o7l o7lVarI0 = ut3.I0(l7lVar, 24.0f, 96.0f, 24.0f, 24.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
                    wceVar.J0();
                    if (wceVar.S) {
                        vuhVar = vuhVar2;
                        wceVar.o(vuhVar);
                    } else {
                        vuhVar = vuhVar2;
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    vlf vlfVar = vlf.u;
                    cpy bpyVar = new bpy(R.string.guides_rerouting_title);
                    mx8 mx8Var = zfx.a;
                    vuh vuhVar3 = vuhVar;
                    m29 m29Var = m29.d;
                    vlfVar.y(bpyVar, null, null, m29Var, riy.Size500, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                    o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 16.0f, 0.0f, 0.0f, 13);
                    idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, o7lVarJ0);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar3);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA, wa1Var);
                    h7z.f(wceVar, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF3, wa1Var4);
                    vlfVar.I(new bpy(R.string.guides_rerouting_message), b.c(l7lVar, false, null, null, this.e, 15), null, m29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 996);
                    oo3.h(cn3.o0(R.drawable.ic_denali_chevron_sm, wceVar, 0), null, new tf20(jy9.m), null, null, 0.0f, new ee3(m29Var.d(wceVar), 5), wceVar, 56, 56);
                    wceVar.w(true);
                    e78.d(wceVar, new uvh(1.0f, true));
                    wceVar.w(true);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                hj30.q(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gbf(xbf xbfVar, jv1 jv1Var, q31 q31Var, q2e q2eVar) {
        this.c = xbfVar;
        this.f = jv1Var;
        this.d = q31Var;
        this.e = q2eVar;
    }
}
