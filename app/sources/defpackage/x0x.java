package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x0x extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ y0x j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x0x(y0x y0xVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = y0xVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new x0x(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new x0x(this.j, this.k, continuation, (byte) 1);
            case 2:
                return new x0x(this.j, this.k, continuation, (byte) 2);
            default:
                return new x0x(this.j, this.k, continuation, (byte) 3);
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
        return ((x0x) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.k;
        y0x y0xVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                long j2 = this.k;
                if (!z) {
                    hzg.W(obj);
                    ov9 ov9Var = y0xVar.c;
                    this.i = true;
                    obj = ln1.K0((io6) ov9Var.e, new fip((byte) 0, j2, ov9Var, null), this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                y0xVar.E6();
                y0xVar.D6((qf10) obj, j2, true);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    m4w m4wVar = y0xVar.g;
                    s0x s0xVar = new s0x(j);
                    this.i = true;
                    if (m4wVar.emit(s0xVar, this) == vo6Var2) {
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
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                long j3 = this.k;
                if (!z3) {
                    hzg.W(obj);
                    ov9 ov9Var2 = y0xVar.c;
                    this.i = true;
                    obj = ln1.K0((io6) ov9Var2.e, new fip((byte) 1, j3, ov9Var2, null), this);
                    if (obj == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                y0xVar.E6();
                y0xVar.D6((qf10) obj, j3, false);
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    m4w m4wVar2 = y0xVar.g;
                    u0x u0xVar = new u0x(j);
                    this.i = true;
                    if (m4wVar2.emit(u0xVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
