package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class igs extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public final /* synthetic */ mgs i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ igs(byte b, mgs mgsVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.i = mgsVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        mgs mgsVar = this.i;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                return new igs((byte) 0, mgsVar, continuation).invokeSuspend(Unit.a);
            default:
                return new igs((byte) 1, mgsVar, continuation).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        mgs mgsVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = mgsVar.l;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, ngs.a((ngs) value, null, null, null, null, false, null, false, 239)));
                mgsVar.o.b(new gfs((byte) 0));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = mgsVar.l;
                e6xVar2.getClass();
                e6xVar2.m(null, ngs.a((ngs) e6xVar2.getValue(), null, null, null, null, false, null, false, 239));
                break;
        }
        return Unit.a;
    }
}
