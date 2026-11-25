package defpackage;

import com.qazaqtour.qazaqtour.apiclient.GlideResponseInterceptor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yv10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ jx10 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yv10(byte b, jx10 jx10Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.i = jx10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        jx10 jx10Var = this.i;
        switch (b) {
            case 0:
                return new yv10((byte) 0, jx10Var, continuation);
            default:
                return new yv10((byte) 1, jx10Var, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((yv10) create((kx10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((yv10) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        jx10 jx10Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cl20 cl20Var = jx10Var.H;
                iv10 iv10Var = jx10Var.d;
                b6j b6jVar = ((kx10) jx10Var.K.getValue()).q;
                GlideResponseInterceptor glideResponseInterceptor = jx10Var.l;
                g0r g0rVar = jx10Var.m;
                io6 io6Var = jx10Var.s;
                iv10Var.getClass();
                glideResponseInterceptor.getClass();
                g0rVar.getClass();
                io6Var.getClass();
                cl20Var.b(new tv10(b6jVar, glideResponseInterceptor, g0rVar, io6Var));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jx10Var.x.f(np1.ProfileHeaderFetch);
                e6x e6xVar = jx10Var.K;
                lx10 lx10Var = jx10Var.c;
                kx10 kx10Var = (kx10) e6xVar.getValue();
                lx10Var.getClass();
                e6xVar.m(null, lx10.b(kx10Var, true, null));
                break;
        }
        return Unit.a;
    }
}
