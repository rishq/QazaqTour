package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mp7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public yq7 i;
    public h50 j;
    public boolean k;
    public final /* synthetic */ h50 l;
    public final /* synthetic */ yq7 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mp7(h50 h50Var, yq7 yq7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = h50Var;
        this.m = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        yq7 yq7Var = this.m;
        h50 h50Var = this.l;
        switch (b) {
            case 0:
                return new mp7(h50Var, yq7Var, continuation, (byte) 0);
            default:
                return new mp7(h50Var, yq7Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((mp7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        yq7 yq7Var = this.m;
        h50 h50Var = this.l;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.k;
                if (!z) {
                    hzg.W(obj);
                    if (h50Var != null) {
                        wu7 wu7Var = yq7Var.s;
                        this.i = yq7Var;
                        this.j = h50Var;
                        this.k = true;
                        obj = ((jv7) wu7Var).i.c(h50Var, this);
                        if (obj == vo6Var) {
                            return vo6Var;
                        }
                    }
                    return Unit.a;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                h50Var = this.j;
                yq7Var = this.i;
                hzg.W(obj);
                yq7 yq7Var2 = yq7Var;
                h50 h50Var2 = h50Var;
                h50 h50Var3 = (h50) obj;
                if (h50Var3 != null) {
                    yq7Var2.e6(h50Var3.a, h50Var3.b, h50Var2);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.k;
                if (!z2) {
                    hzg.W(obj);
                    if (h50Var != null) {
                        wu7 wu7Var2 = yq7Var.s;
                        this.i = yq7Var;
                        this.j = h50Var;
                        this.k = true;
                        obj = ((jv7) wu7Var2).i.c(h50Var, this);
                        if (obj == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                    return Unit.a;
                }
                if (!z2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                h50Var = this.j;
                yq7Var = this.i;
                hzg.W(obj);
                yq7 yq7Var3 = yq7Var;
                h50 h50Var4 = h50Var;
                h50 h50Var5 = (h50) obj;
                if (h50Var5 != null) {
                    yq7Var3.e6(h50Var5.a, h50Var5.b, h50Var4);
                }
                return Unit.a;
        }
    }
}
