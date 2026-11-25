package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m1m extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ b40 i;
    public /* synthetic */ a4u j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m1m(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.h) {
            case 0:
                m1m m1mVar = new m1m(3, (Continuation) obj3, (byte) 0);
                m1mVar.j = (a4u) obj;
                m1mVar.i = (b40) obj2;
                return m1mVar.invokeSuspend(Unit.a);
            default:
                m1m m1mVar2 = new m1m(3, (Continuation) obj3, (byte) 1);
                m1mVar2.i = (b40) obj;
                m1mVar2.j = (a4u) obj2;
                return m1mVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        y3u y3uVar;
        b40 b40Var;
        b40 b40Var2;
        switch (this.h) {
            case 0:
                a4u a4uVar = this.j;
                b40 b40Var3 = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y3uVar = a4uVar instanceof y3u ? (y3u) a4uVar : null;
                return (y3uVar == null || (b40Var = y3uVar.b) == null) ? b40Var3 : b40Var;
            default:
                b40 b40Var4 = this.i;
                a4u a4uVar2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y3uVar = a4uVar2 instanceof y3u ? (y3u) a4uVar2 : null;
                return (y3uVar == null || (b40Var2 = y3uVar.b) == null) ? b40Var4 : b40Var2;
        }
    }
}
