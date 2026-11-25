package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kjw extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ float j;
    public final /* synthetic */ float k;
    public final /* synthetic */ float l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjw(float f, float f2, float f3, Continuation continuation) {
        super(2, continuation);
        this.j = f;
        this.k = f2;
        this.l = f3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        kjw kjwVar = new kjw(this.j, this.k, this.l, continuation);
        kjwVar.i = obj;
        return kjwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((kjw) create((er9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        er9 er9Var = (er9) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        byte b = 1;
        if (!z) {
            hzg.W(obj);
            bls blsVar = new bls();
            float f = this.j;
            blsVar.b = f;
            hb1 hb1VarA = cn3.a(f);
            Float f2 = new Float(this.k);
            j210 j210Var = rjw.b;
            Float f3 = new Float(this.l);
            mdw mdwVar = new mdw(er9Var, blsVar, b);
            this.i = null;
            this.h = true;
            if (hb1VarA.a(f2, j210Var, f3, mdwVar, this) == vo6Var) {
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
    }
}
