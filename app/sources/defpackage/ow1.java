package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ow1 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ float j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow1(yuu yuuVar, yy1 yy1Var, float f, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.k = yuuVar;
        this.l = yy1Var;
        this.j = f;
        this.m = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                return new ow1((yuu) this.k, (yy1) obj3, this.j, (uhl) obj2, continuation);
            default:
                ow1 ow1Var = new ow1(this.j, (te1) obj3, (bls) obj2, continuation);
                ow1Var.k = obj;
                return ow1Var;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ow1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ow1) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Continuation continuation = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    if (((Boolean) ((uhl) obj2).getValue()).booleanValue()) {
                        yuu yuuVar = (yuu) this.k;
                        ycd ycdVar = ((yy1) obj3).c.b;
                        this.i = true;
                        Object objR = uq50.r(new w8b(j740.w(new nfd(yuuVar.h, ycdVar, new v61(3, (Continuation) null, (byte) 18)), new gru((byte) 12), j740.g), (byte) 3), new mbb(yuuVar, this.j, continuation, b2), this);
                        if (objR != obj4) {
                            objR = Unit.a;
                        }
                        if (objR == obj4) {
                            return obj4;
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
            default:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    te1 te1Var = (te1) obj3;
                    y3s y3sVar = new y3s((bls) obj2, (xyu) this.k, (byte) 16);
                    this.i = true;
                    if (cn3.r(0.0f, this.j, te1Var, y3sVar, this, 4) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow1(float f, te1 te1Var, bls blsVar, Continuation continuation) {
        super(2, continuation);
        this.j = f;
        this.l = te1Var;
        this.m = blsVar;
    }
}
