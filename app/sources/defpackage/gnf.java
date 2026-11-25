package defpackage;

import androidx.compose.foundation.b;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gnf implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ gnf(String str, Function0 function0) {
        this.b = (byte) 2;
        this.d = function0;
        this.c = str;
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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(-1492642746);
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                o7l o7lVarA = b.a(o7lVar, (lgl) objO0, null, true, this.c, new put(0), this.d);
                wceVar.w(false);
                return o7lVarA;
            case 1:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    zfx.b.getClass();
                    float f = y29.G;
                    o7l o7lVarH0 = ut3.H0(o7lVarD, f, 0.0f, 2);
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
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
                    e78.d(wceVar2, phw.g(l7lVar, f));
                    owt owtVarB = pwt.b(y29.m);
                    p45.c(this.c, null, e78.T(hzg.i(uq50.m(isg.X(phw.n(l7lVar, 88.0f), 20.0f, owtVarB, false, 28), 2.0f, e19.d.d(wceVar2), owtVarB), owtVarB), "trail_details_static_map_thumbnail"), null, ofj.g, wceVar2, 1572912, 4024);
                    e78.d(wceVar2, phw.g(l7lVar, f));
                    x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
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
                    vlf vlfVar = vlf.u;
                    vlfVar.y(new bpy(R.string.multi_day_route_download_confirmation_title), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1002);
                    vlfVar.I(new bpy(R.string.multi_day_route_download_confirmation_message), null, new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 1002);
                    wceVar2.w(true);
                    e78.d(wceVar2, new uvh(1.0f, true));
                    jy9.r.E(new bpy(R.string.multi_day_route_download_confirmation_cta), new bpy(R.string.multi_day_route_download_confirmation_cta), this.d, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar2, 3072, 4080);
                    jwo.t(l7lVar, y29.H, wceVar2, true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                    Object objO1 = wceVar3.o0();
                    if (objO1 == pk5Var) {
                        objO1 = u.d(wceVar3);
                    }
                    lgl lglVar = (lgl) objO1;
                    String strD0 = uq50.d0(wceVar3, R.string.observation_dismiss_modal_click_action);
                    Function0 function0 = this.d;
                    boolean zH = wceVar3.h(function0);
                    Object objO2 = wceVar3.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new k6k(function0, (byte) 10);
                        wceVar3.R0(objO2);
                    }
                    o7l o7lVarB = b.b(o7lVarD2, lglVar, null, false, strD0, null, (Function0) objO2, 20);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarB, x19.d.d(wceVar3), bb20.k);
                    String str = this.c;
                    boolean zH2 = wceVar3.h(str);
                    Object objO3 = wceVar3.o0();
                    if (zH2 || objO3 == pk5Var) {
                        objO3 = new nln(str, b2);
                        wceVar3.R0(objO3);
                    }
                    rj3.a(yhv.c(o7lVarN, false, (Function1) objO3), wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ gnf(String str, Function0 function0, byte b) {
        this.b = b;
        this.c = str;
        this.d = function0;
    }
}
