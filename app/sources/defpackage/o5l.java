package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o5l extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ List j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o5l(List list, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = list;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                o5l o5lVar = new o5l(this.j, continuation, (byte) 0);
                o5lVar.i = obj;
                return o5lVar;
            default:
                o5l o5lVar2 = new o5l(this.j, continuation, (byte) 1);
                o5lVar2.i = obj;
                return o5lVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((o5l) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((o5l) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        List list = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ghl) obj2).e(q5l.b, CollectionsKt.b0(list, ",", null, null, new bek((byte) 25), 30));
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    x0p x0pVar = (x0p) ((t9k) ((v0p) it.next())).invoke(obj2);
                    if (x0pVar instanceof w0p) {
                        return ((w0p) x0pVar).b;
                    }
                }
                return obj2;
        }
    }
}
