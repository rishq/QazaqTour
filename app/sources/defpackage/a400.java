package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a400 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ n500 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a400(byte b, n500 n500Var, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = n500Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        n500 n500Var = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                a400 a400Var = new a400((byte) 0, n500Var, continuation);
                a400Var.j = addVar;
                a400Var.k = obj2;
                return a400Var.invokeSuspend(Unit.a);
            case 1:
                a400 a400Var2 = new a400((byte) 1, n500Var, continuation);
                a400Var2.j = addVar;
                a400Var2.k = obj2;
                return a400Var2.invokeSuspend(Unit.a);
            default:
                a400 a400Var3 = new a400((byte) 2, n500Var, continuation);
                a400Var3.j = addVar;
                a400Var3.k = obj2;
                return a400Var3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        n500 n500Var = this.l;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    t60 t60Var = ((eb00) obj2).a;
                    long j = t60Var.f.b;
                    n500 n500Var2 = this.l;
                    dbe dbeVarB = n500Var2.o.b(j);
                    ycd ycdVarB = n500Var2.s.b(0L);
                    byte b2 = 2;
                    ced cedVar = new ced(j740.v(new p2d(n500Var2.t.a.g(pqf.h), (byte) 8)), new ywz(b2, n500Var2, continuation), (byte) 2);
                    p2d p2dVarL = n500Var2.y.l();
                    mr4 mr4VarG = a930.G(n500Var2);
                    ftg ftgVar = n500Var2.d;
                    ftgVar.getClass();
                    oh4 oh4VarC = ued.c(new ced((m4w) ftgVar.g, new cb9(b2, continuation, (byte) 12)), new jz(continuation, ftgVar, t60Var, (byte) 8));
                    ws10 ws10Var = ((s9) ftgVar.d).a.k;
                    ws10Var.getClass();
                    Continuation continuation2 = null;
                    ycd ycdVarV = j740.v(new nfd(oh4VarC, new ced(j740.v(new vog(((p320) ((o220) ftgVar.e)).d(ws10Var.p()), (byte) 1)), new cb9(b2, continuation2, (byte) 14)), new fd(3, continuation2, (byte) 27)));
                    y60 y60Var = t60Var.f;
                    xk4 xk4VarG = ml6.G(t60Var);
                    ArrayList arrayList = xk4VarG != null ? xk4VarG.a : null;
                    d400 d400Var = new d400(new ycd[]{dbeVarB, ycdVarB, cedVar, p2dVarL, oo3.U(new qm(j740.v(new nfd(ycdVarV, (arrayList == null || arrayList.isEmpty()) ? new gv6(Boolean.FALSE, (byte) 2) : j740.v(new ced(new mdl(((om9) ftgVar.f).a(y60Var.b, y60Var.d), (byte) 0), new cb9(2, null, HttpConstants.CR))), new v61(3, (Continuation) null, (byte) 9))), ftgVar, mr4VarG, HttpConstants.CR), mr4VarG, new t4x(5000L, Long.MAX_VALUE), zdl.a), new ced(j740.v(new k0(n500Var2.u.b.g(az2.h), (byte) 9)), new ywz((byte) 3, n500Var2, null), (byte) 2), n500Var2.f.s(j), n500Var2.B.G(), j740.v(n500Var2.v.a.a(ggc.MultiDayBundledChildMaps))}, n500Var2, j, t60Var);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, d400Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                add addVar2 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ycd ycdVarM = n500Var.f.m(((v30) obj3).a);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, ycdVarM, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar3 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    uof uofVar = new uof(n500Var.o.b(((v30) obj4).a), (byte) 1);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, uofVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
