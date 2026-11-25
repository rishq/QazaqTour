package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g2a extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ m2a j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g2a(m2a m2aVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = m2aVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        m2a m2aVar = this.j;
        switch (b) {
            case 0:
                g2a g2aVar = new g2a(m2aVar, continuation, (byte) 0);
                g2aVar.i = obj;
                return g2aVar;
            default:
                g2a g2aVar2 = new g2a(m2aVar, continuation, (byte) 1);
                g2aVar2.i = obj;
                return g2aVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        quq quqVar = (quq) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((g2a) create(quqVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 3;
        Continuation continuation = null;
        m2a m2aVar = this.j;
        byte b3 = 2;
        quq quqVar = (quq) this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new a9(new w8b(j740.v(new ced(new a9(oo3.r(((pcz) m2aVar.b).H), new y89((byte) 24), (byte) 29), new cb9(b3, continuation, b3))), (byte) 3), quqVar, (byte) 28);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ut3.g0(j740.v(new ced(new a90(oo3.r(((pcz) m2aVar.b).H), (byte) 5), new cb9(b3, continuation, b2))), m2aVar.i, m2aVar.k, new hx1(quqVar, continuation, (byte) 1));
        }
    }
}
