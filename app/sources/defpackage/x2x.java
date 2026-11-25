package defpackage;

import com.alltrails.alltrails.StartActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x2x extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ StartActivity i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2x(StartActivity startActivity, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.i = startActivity;
        this.j = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        StartActivity startActivity = this.i;
        switch (b) {
            case 0:
                return new x2x(startActivity, continuation, (byte) 0);
            case 1:
                return new x2x(startActivity, this.j, continuation);
            case 2:
                return new x2x(startActivity, continuation, (byte) 2);
            default:
                return new x2x(startActivity, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((x2x) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objB;
        byte b = this.h;
        StartActivity startActivity = this.i;
        vj8 vj8Var = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.j;
                if (!z) {
                    hzg.W(obj);
                    int i = StartActivity.K1;
                    rf2 rf2Var = (rf2) startActivity.N.getValue();
                    this.j = true;
                    if (rf2Var.a(this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                int i2 = StartActivity.K1;
                m2q m2qVar = (m2q) startActivity.L.getValue();
                m2qVar.b.setValue(m2qVar, m2q.c[0], Boolean.FALSE);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i3 = StartActivity.K1;
                ((sol) startActivity.z1.getValue()).a(jn3.a((jn3) startActivity.i1.getValue(), bl2.INSTANCE, Boolean.valueOf(this.j), 4));
                startActivity.finish();
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    y1x y1xVar = startActivity.H1;
                    if (y1xVar != null) {
                        this.j = true;
                        if (y1xVar.w(this) == vo6Var3) {
                            return vo6Var3;
                        }
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ofy ofyVarJ = startActivity.J();
                w2x w2xVar = w2x.StartExploreTraceIfNoDeeplink;
                ofyVarJ.f(w2xVar);
                try {
                    new laz(ofyVarJ, w2xVar);
                    xj8 xj8Var = startActivity.G1;
                    vj8 vj8Var2 = xj8Var instanceof vj8 ? (vj8) xj8Var : null;
                    if (vj8Var2 != null && !vj8Var2.a().isEmpty()) {
                        vj8Var = vj8Var2;
                    }
                    if (vj8Var == null && !startActivity.I1) {
                        startActivity.J().f(ykb.FromAppLaunchTimeToInteractive);
                    }
                    ofyVarJ.c(w2xVar);
                    return Unit.a;
                } catch (Exception e) {
                    ofyVarJ.e(w2xVar);
                    throw e;
                }
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.j;
                if (!z3) {
                    hzg.W(obj);
                    int i4 = StartActivity.K1;
                    rf2 rf2Var2 = (rf2) startActivity.N.getValue();
                    this.j = true;
                    objB = rf2Var2.b(this);
                    if (objB == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = ((gct) obj).b;
                }
                return new gct(objB);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x2x(StartActivity startActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = startActivity;
    }
}
