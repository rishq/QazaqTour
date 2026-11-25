package defpackage;

import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oty extends lwx implements Function2 {
    public final /* synthetic */ qty h;
    public final /* synthetic */ long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oty(qty qtyVar, long j, Continuation continuation) {
        super(2, continuation);
        this.h = qtyVar;
        this.i = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new oty(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((oty) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        qty qtyVar = this.h;
        if (!uq50.p(qtyVar.e)) {
            return null;
        }
        Iterator it = jz4.r(((Map) khg.x0(qtyVar.d().B().a, true, false, new n9(this.i, (byte) 11))).values()).iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        long j = ((c1k) next).b;
        do {
            Object next2 = it.next();
            long j2 = ((c1k) next2).b;
            if (j < j2) {
                next = next2;
                j = j2;
            }
        } while (it.hasNext());
        return next;
    }
}
