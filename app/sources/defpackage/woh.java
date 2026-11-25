package defpackage;

import androidx.compose.runtime.b;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class woh implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ az1 c;
    public final /* synthetic */ os1 d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ woh(os1 os1Var, Function1 function1, az1 az1Var) {
        this.d = os1Var;
        this.e = function1;
        this.c = az1Var;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0321  */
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
        pk5 pk5Var;
        az1 az1Var;
        boolean zH;
        Object objO0;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO1 = wceVar.o0();
                    pk5 pk5Var2 = qk5.a;
                    if (objO1 == pk5Var2) {
                        objO1 = b.a(1.0f);
                        wceVar.R0(objO1);
                    }
                    fqw fqwVar = (fqw) objO1;
                    os1 os1Var = this.d;
                    boolean zH2 = wceVar.h(os1Var.i()) | wceVar.h(os1Var.h());
                    Object objO2 = wceVar.o0();
                    if (zH2 || objO2 == pk5Var2) {
                        objO2 = pqw.b(new rog(os1Var, (byte) 7));
                        wceVar.R0(objO2);
                    }
                    w5x w5xVar = (w5x) objO2;
                    Object objO3 = wceVar.o0();
                    Continuation continuation = null;
                    if (objO3 == pk5Var2) {
                        objO3 = b.d(null, vlf.t);
                        wceVar.R0(objO3);
                    }
                    uhl uhlVar = (uhl) objO3;
                    Float fValueOf = Float.valueOf(fqwVar.g());
                    Object objO4 = wceVar.o0();
                    if (objO4 == pk5Var2) {
                        objO4 = new h2f(fqwVar, continuation, (byte) 17);
                        wceVar.R0(objO4);
                    }
                    isg.k(wceVar, fValueOf, (Function2) objO4);
                    Object objO5 = wceVar.o0();
                    if (objO5 == pk5Var2) {
                        objO5 = new xfy();
                        wceVar.R0(objO5);
                    }
                    xfy xfyVar = (xfy) objO5;
                    Object objO6 = wceVar.o0();
                    if (objO6 == pk5Var2) {
                        objO6 = new mek(null, null, ModuleDescriptor.MODULE_VERSION);
                        wceVar.R0(objO6);
                    }
                    mek mekVar = (mek) objO6;
                    vie vieVar = (vie) w5xVar.getValue();
                    boolean zH3 = wceVar.h(w5xVar) | wceVar.j(xfyVar);
                    Object objO7 = wceVar.o0();
                    if (zH3 || objO7 == pk5Var2) {
                        objO7 = new tzf(w5xVar, xfyVar, continuation, (byte) 6);
                        wceVar.R0(objO7);
                    }
                    isg.k(wceVar, vieVar, (Function2) objO7);
                    Double d = os1Var.d();
                    float fDoubleValue = d != null ? (float) d.doubleValue() : 0.0f;
                    Object objO8 = wceVar.o0();
                    if (objO8 == pk5Var2) {
                        objO8 = b.a(fDoubleValue);
                        wceVar.R0(objO8);
                    }
                    fqw fqwVar2 = (fqw) objO8;
                    e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
                    int size = os1Var.c().b.size();
                    Function1 function1 = this.e;
                    boolean zH4 = wceVar.h(function1);
                    Object objO9 = wceVar.o0();
                    if (zH4 || objO9 == pk5Var2) {
                        objO9 = new de(function1, HttpConstants.CR);
                        wceVar.R0(objO9);
                    }
                    Function2 function2 = (Function2) objO9;
                    e1iVarA.getClass();
                    function2.getClass();
                    boolean zH5 = wceVar.h(e1iVarA);
                    Object objO10 = wceVar.o0();
                    if (zH5 || objO10 == pk5Var2) {
                        objO10 = new xp9(size, e1iVarA, function2);
                        wceVar.R0(objO10);
                    }
                    xp9 xp9Var = (xp9) objO10;
                    boolean zJ = wceVar.j(xp9Var) | wceVar.h(e1iVarA);
                    Object objO11 = wceVar.o0();
                    byte b = 25;
                    if (zJ || objO11 == pk5Var2) {
                        objO11 = new gw(xp9Var, e1iVarA, continuation, b);
                        wceVar.R0(objO11);
                    }
                    isg.k(wceVar, xp9Var, (Function2) objO11);
                    float fG = fqwVar.g();
                    l7l l7lVar = l7l.b;
                    o7l o7lVarK = a930.k(l7lVar, fG);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarF0 = ut3.F0(phw.e(yg8.n(o7lVarK, py8.d.d(wceVar), bb20.k), 1.0f), 24.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
                    ja3 ja3Var = jy9.m;
                    ofj ofjVar = al6.h;
                    o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                    idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
                    vlf.u.J(new apy("Debug settings"), ut3.J0(l7lVar, 0.0f, 0.0f, 8.0f, 0.0f, 11), null, null, null, 0, 0, null, null, null, wceVar, 48, 1020);
                    vlf vlfVar = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    bx8 bx8Var = bx8.D;
                    a8g a8gVar = a8g.SMALL;
                    boolean zH6 = wceVar.h(function1);
                    Object objO12 = wceVar.o0();
                    if (zH6) {
                        pk5Var = pk5Var2;
                    } else {
                        pk5Var = pk5Var2;
                        if (objO12 == pk5Var) {
                        }
                        pk5 pk5Var3 = pk5Var;
                        vlfVar.r(bx8Var, null, null, null, true, a8gVar, null, null, (Function0) objO12, wceVar, 221616, 200);
                        wceVar.w(true);
                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                        j42 j42Var = new j42(12.0f, true, new b31((byte) 25));
                        cso csoVarM = ut3.M(1, 0.0f, 24.0f);
                        xp9Var.getClass();
                        o7l o7lVarB = phd.b(1.0f, owx.a(l7lVar, xp9Var, new s51(xp9Var, (byte) 1)), true);
                        az1Var = this.c;
                        zH = wceVar.h(az1Var) | wceVar.h(function1) | wceVar.h(os1Var) | wceVar.j(xp9Var) | wceVar.h(w5xVar) | wceVar.j(xfyVar);
                        objO0 = wceVar.o0();
                        if (zH || objO0 == pk5Var3) {
                            xoh xohVar = new xoh(os1Var, xp9Var, az1Var, function1, fqwVar2, fqwVar, mekVar, xfyVar, w5xVar, uhlVar);
                            wceVar.R0(xohVar);
                            objO0 = xohVar;
                        }
                        p45.d(o7lVarB, e1iVarA, csoVarM, j42Var, null, null, false, null, (Function1) objO0, wceVar, 24960, 488);
                        wceVar.w(true);
                    }
                    objO12 = new fsf(function1, (byte) 8);
                    wceVar.R0(objO12);
                    pk5 pk5Var4 = pk5Var;
                    vlfVar.r(bx8Var, null, null, null, true, a8gVar, null, null, (Function0) objO12, wceVar, 221616, 200);
                    wceVar.w(true);
                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                    j42 j42Var2 = new j42(12.0f, true, new b31((byte) 25));
                    cso csoVarM2 = ut3.M(1, 0.0f, 24.0f);
                    xp9Var.getClass();
                    o7l o7lVarB2 = phd.b(1.0f, owx.a(l7lVar, xp9Var, new s51(xp9Var, (byte) 1)), true);
                    az1Var = this.c;
                    zH = wceVar.h(az1Var) | wceVar.h(function1) | wceVar.h(os1Var) | wceVar.j(xp9Var) | wceVar.h(w5xVar) | wceVar.j(xfyVar);
                    objO0 = wceVar.o0();
                    if (zH) {
                        xoh xohVar2 = new xoh(os1Var, xp9Var, az1Var, function1, fqwVar2, fqwVar, mekVar, xfyVar, w5xVar, uhlVar);
                        wceVar.R0(xohVar2);
                        objO0 = xohVar2;
                    } else {
                        xoh xohVar3 = new xoh(os1Var, xp9Var, az1Var, function1, fqwVar2, fqwVar, mekVar, xfyVar, w5xVar, uhlVar);
                        wceVar.R0(xohVar3);
                        objO0 = xohVar3;
                    }
                    p45.d(o7lVarB2, e1iVarA, csoVarM2, j42Var2, null, null, false, null, (Function1) objO0, wceVar, 24960, 488);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                sao.q(this.c, this.d, this.e, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ woh(az1 az1Var, os1 os1Var, Function1 function1, int i) {
        this.c = az1Var;
        this.d = os1Var;
        this.e = function1;
    }
}
