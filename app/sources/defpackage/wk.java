package defpackage;

import androidx.compose.foundation.b;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wk implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wk(xx8 xx8Var, boolean z, Integer num, Integer num2, Function0 function0, int i) {
        this.b = HttpConstants.CR;
        this.e = xx8Var;
        this.c = z;
        this.f = num;
        this.g = num2;
        this.d = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v23 */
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
        ?? r0;
        wce wceVar;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        boolean z = this.c;
        Object obj3 = this.g;
        Object obj4 = this.d;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                wq60.a((apy) obj6, (x8g) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                si3.b((sv1) obj6, (g6d) obj5, this.c, (Function0) obj4, (Function0) obj3, l7l.b, (rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                oie.c((File) obj6, (Integer) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                o2o.c((wu5) obj6, this.c, (Function0) obj4, (o7l) obj3, (xp3) obj5, (rk5) obj, p45.i0(27649));
                break;
            case 4:
                ((Integer) obj2).getClass();
                o2o.j((cpy) obj6, this.c, (Function0) obj4, (xp3) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                uf30.r((String) obj6, (String) obj5, this.c, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(24577));
                break;
            case 6:
                p5b p5bVar = (p5b) obj6;
                Function0 function0 = (Function0) obj4;
                Function0 function1 = (Function0) obj5;
                Function0 function2 = (Function0) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ofj ofjVar = ofj.p;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    ja3 ja3Var = jy9.m;
                    idu iduVarA = hdu.a(al6.h, ja3Var, wceVar2, 54);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar2, iduVarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar2, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar2, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar2, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar2, o7lVarF, wa1Var4);
                    vlf vlfVar = vlf.u;
                    vf1 vf1VarZ = rzi.Z(p5bVar);
                    bah bahVar = p5bVar.d;
                    vlfVar.I(new toy(vf1VarZ), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1020);
                    wce wceVar3 = wceVar2;
                    idu iduVarA2 = hdu.a(al6.b, ja3Var, wceVar3, 48);
                    int iHashCode2 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP2 = wceVar3.p();
                    o7l o7lVarF2 = e78.F(wceVar3, l7lVar);
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, iduVarA2, wa1Var);
                    h7z.f(wceVar3, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                    h7z.f(wceVar3, o7lVarF2, wa1Var4);
                    if (p5bVar.f) {
                        wceVar3.F0(-724472752);
                        o7l o7lVarJ0 = ut3.J0(l7lVar, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                        boolean zH = wceVar3.h(function0);
                        Object objO0 = wceVar3.o0();
                        if (zH || objO0 == pk5Var) {
                            objO0 = new hua(function0, (byte) 4);
                            wceVar3.R0(objO0);
                        }
                        o7l o7lVarC = b.c(o7lVarJ0, false, null, null, (Function0) objO0, 15);
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        dx8 dx8Var = dx8.t;
                        m8g m8gVar = m8g.Small;
                        ofjVar.o(dx8Var, "Edit custom variant", o7lVarC, m8gVar, null, wceVar3, 3120, 16);
                        o7l o7lVarJ1 = ut3.J0(l7lVar, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                        boolean zH2 = wceVar3.h(function1);
                        Object objO1 = wceVar3.o0();
                        if (zH2 || objO1 == pk5Var) {
                            objO1 = new hua(function1, (byte) 5);
                            wceVar3.R0(objO1);
                        }
                        ofjVar.o(gx8.p, "Remove custom variant", b.c(o7lVarJ1, false, null, null, (Function0) objO1, 15), m8gVar, null, wceVar3, 3120, 16);
                        wce wceVar4 = wceVar3;
                        r0 = 0;
                        wceVar4.w(false);
                        wceVar = wceVar4;
                    } else if (!z || bahVar == null) {
                        r0 = 0;
                        wceVar3.F0(-722946777);
                        wceVar3.w(false);
                        wceVar = wceVar3;
                    } else {
                        wceVar3.F0(-723397052);
                        o7l o7lVarJ2 = ut3.J0(l7lVar, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                        boolean zH3 = wceVar3.h(function2);
                        Object objO2 = wceVar3.o0();
                        if (zH3 || objO2 == pk5Var) {
                            objO2 = new hua(function2, (byte) 6);
                            wceVar3.R0(objO2);
                        }
                        o7l o7lVarC2 = b.c(o7lVarJ2, false, null, null, (Function0) objO2, 15);
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        ofjVar.o(ex8.i, "View payload", o7lVarC2, m8g.Small, null, wceVar3, 3120, 16);
                        wce wceVar5 = wceVar3;
                        r0 = 0;
                        wceVar5.w(false);
                        wceVar = wceVar5;
                    }
                    if (!z || bahVar == null) {
                        wceVar.F0(-722789049);
                        wceVar.w(r0);
                    } else {
                        wceVar.F0(-722878422);
                        p510.E(p5bVar.e, wceVar, r0);
                        wceVar.w(r0);
                    }
                    wceVar.w(true);
                    wceVar.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                coj.h((bpy) obj6, (x8g) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                doj.i((qnt) obj6, (cot) obj5, (pjt) obj3, this.c, (Function0) obj4, (rk5) obj, p45.i0(24577));
                break;
            case 9:
                ((Integer) obj2).getClass();
                l3j.d((String) obj6, (String) obj4, (ufx) obj3, (x8g) obj5, this.c, (rk5) obj, p45.i0(1));
                break;
            case 10:
                p1a p1aVar = (p1a) obj6;
                ks ksVar = (ks) obj5;
                t6m t6mVar = (t6m) obj4;
                Function1 function3 = (Function1) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var2;
                if (!wceVar6.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wceVar6.w0();
                } else if (z) {
                    wceVar6.F0(-2062658250);
                    o7l o7lVarQ = yg8.Q(l7l.b, !p1aVar.a(), new ti5((byte) 24), wceVar6, 6);
                    boolean zH4 = wceVar6.h(ksVar);
                    Object objO3 = wceVar6.o0();
                    if (zH4 || objO3 == pk5Var) {
                        objO3 = new uq(ksVar, (byte) 7);
                        wceVar6.R0(objO3);
                    }
                    o7l o7lVarZ = ln1.Z(o7lVarQ, (Function1) objO3);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode3 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP3 = wceVar6.p();
                    o7l o7lVarF3 = e78.F(wceVar6, o7lVarZ);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar2);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, mokVarC, ik5.g);
                    h7z.f(wceVar6, q2qVarP3, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF3, ik5.d);
                    bgm.b(p1aVar, t6mVar, function3, wceVar6, 0);
                    wceVar6.w(true);
                    wceVar6.w(false);
                } else {
                    wceVar6.F0(-2061997082);
                    wceVar6.w(false);
                }
                break;
            case 11:
                ((Integer) obj2).getClass();
                a3j.b((mvp) obj5, (apy) obj6, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(24577));
                break;
            case 12:
                ((Integer) obj2).getClass();
                aij.d((o4q) obj6, (Function0) obj4, this.c, (Function0) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                r9j.q((xx8) obj6, this.c, (Integer) obj5, (Integer) obj3, (Function0) obj4, (rk5) obj, p45.i0(1));
                break;
            case 14:
                vxq vxqVar = (vxq) obj6;
                Function0 function4 = (Function0) obj4;
                Function1 function5 = (Function1) obj5;
                Function1 function6 = (Function1) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var3;
                if (wceVar7.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    waj.p(vxqVar, function4, function5, function6, this.c, wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                break;
            case 15:
                ((Integer) obj2).getClass();
                l3j.p(this.c, (cpy) obj6, (Function0) obj4, (Function0) obj5, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                p2j.q((String) obj6, this.c, (Function0) obj4, (Function0) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                scj.n(p45.i0(385), (rk5) obj, (o7l) obj3, (String) obj6, (String) obj5, (Function0) obj4, this.c);
                break;
            case 18:
                ((Integer) obj2).getClass();
                ((a0t) obj6).O((c5y) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(24577));
                break;
            case 19:
                ((Integer) obj2).getClass();
                mcj.A((skt) obj6, (cot) obj5, (cr0) obj3, this.c, (Function0) obj4, (rk5) obj, p45.i0(24961));
                break;
            case 20:
                ((Integer) obj2).getClass();
                mbj.U((ta00) obj6, this.c, (Function0) obj4, (Function0) obj5, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                pv00.a((dv00) obj6, this.c, (Function0) obj4, (Function0) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                u2j.x((rn) obj6, (Function1) obj5, this.c, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wk(wu5 wu5Var, boolean z, Function0 function0, o7l o7lVar, xp3 xp3Var, int i) {
        this.b = (byte) 3;
        this.e = wu5Var;
        this.c = z;
        this.d = function0;
        this.g = o7lVar;
        this.f = xp3Var;
    }

    public /* synthetic */ wk(p5b p5bVar, Function0 function0, Function0 function1, boolean z, Function0 function2) {
        this.b = (byte) 6;
        this.e = p5bVar;
        this.d = function0;
        this.f = function1;
        this.c = z;
        this.g = function2;
    }

    public /* synthetic */ wk(mvp mvpVar, apy apyVar, boolean z, Function0 function0, o7l o7lVar, int i) {
        this.b = (byte) 11;
        this.f = mvpVar;
        this.e = apyVar;
        this.c = z;
        this.d = function0;
        this.g = o7lVar;
    }

    public /* synthetic */ wk(o4q o4qVar, Function0 function0, boolean z, Function0 function1, o7l o7lVar, int i) {
        this.b = (byte) 12;
        this.e = o4qVar;
        this.d = function0;
        this.c = z;
        this.f = function1;
        this.g = o7lVar;
    }

    public /* synthetic */ wk(Object obj, cot cotVar, Enum r3, boolean z, Function0 function0, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = cotVar;
        this.g = r3;
        this.c = z;
        this.d = function0;
    }

    public /* synthetic */ wk(Object obj, Object obj2, boolean z, b4e b4eVar, Object obj3, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = z;
        this.d = b4eVar;
        this.g = obj3;
    }

    public /* synthetic */ wk(Object obj, boolean z, Function0 function0, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.d = function0;
        this.f = obj2;
        this.g = obj3;
    }

    public /* synthetic */ wk(String str, String str2, ufx ufxVar, x8g x8gVar, boolean z, int i) {
        this.b = (byte) 9;
        this.e = str;
        this.d = str2;
        this.g = ufxVar;
        this.f = x8gVar;
        this.c = z;
    }

    public /* synthetic */ wk(boolean z, p1a p1aVar, ks ksVar, t6m t6mVar, Function1 function1) {
        this.b = (byte) 10;
        this.c = z;
        this.e = p1aVar;
        this.f = ksVar;
        this.d = t6mVar;
        this.g = function1;
    }

    public /* synthetic */ wk(boolean z, vxq vxqVar, Function0 function0, Function1 function1, Function1 function2) {
        this.b = (byte) 14;
        this.c = z;
        this.e = vxqVar;
        this.d = function0;
        this.f = function1;
        this.g = function2;
    }

    public /* synthetic */ wk(boolean z, cpy cpyVar, Function0 function0, Function0 function1, Function0 function2, int i) {
        this.b = (byte) 15;
        this.c = z;
        this.e = cpyVar;
        this.d = function0;
        this.f = function1;
        this.g = function2;
    }
}
