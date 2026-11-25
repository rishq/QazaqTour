package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w0x extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ y0x j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0x(y0x y0xVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = y0xVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        y0x y0xVar = this.j;
        switch (b) {
            case 0:
                return new w0x(y0xVar, continuation, (byte) 0);
            case 1:
                return new w0x(y0xVar, continuation, (byte) 1);
            default:
                return new w0x(y0xVar, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((w0x) create((q0x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((w0x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((w0x) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objP;
        byte b = this.h;
        y0x y0xVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ov9 ov9Var = y0xVar.c;
                    this.i = true;
                    objP = ov9Var.P(this);
                    if (objP == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objP = obj;
                }
                y0xVar.d.a.b(new oip(Long.valueOf(((List) objP).size())));
                return Unit.a;
            case 1:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ov9 ov9Var2 = y0xVar.c;
                    this.i = true;
                    Object objK0 = ln1.K0((io6) ov9Var2.e, new bio((Object) ov9Var2, continuation, (byte) 4), this);
                    if (objK0 != obj2) {
                        objK0 = Unit.a;
                    }
                    if (objK0 == obj2) {
                        return obj2;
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    y0xVar.d.a.b(new wyv(null, null, null, null, null, null, null, null, null, null, null, null, null, null, ys0.ParkPassport, 196607));
                    m4w m4wVar = y0xVar.g;
                    this.i = true;
                    if (m4wVar.emit(t0x.a, this) == vo6Var2) {
                        return vo6Var2;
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
