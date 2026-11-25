package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a11 extends lwx implements a4e {
    public boolean h;
    public /* synthetic */ y11 i;
    public /* synthetic */ dzj j;
    public /* synthetic */ Object k;
    public final /* synthetic */ d21 l;
    public final /* synthetic */ float m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a11(d21 d21Var, float f, Continuation continuation) {
        super(4, continuation);
        this.l = d21Var;
        this.m = f;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        a11 a11Var = new a11(this.l, this.m, (Continuation) obj4);
        a11Var.i = (y11) obj;
        a11Var.j = (dzj) obj2;
        a11Var.k = obj3;
        return a11Var.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            y11 y11Var = this.i;
            float fC = this.j.c(this.k);
            if (!Float.isNaN(fC)) {
                bls blsVar = new bls();
                d21 d21Var = this.l;
                float fE = Float.isNaN(d21Var.e()) ? 0.0f : d21Var.e();
                blsVar.b = fE;
                te1 te1Var = d21Var.c;
                vc vcVar = new vc(y11Var, blsVar, HttpConstants.CR);
                this.i = null;
                this.j = null;
                this.h = true;
                if (cn3.p(fE, fC, this.m, te1Var, vcVar, this) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
