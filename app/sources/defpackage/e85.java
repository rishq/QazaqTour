package defpackage;

import com.alltrails.invalid.localmunity.service.feed.models.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e85 extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ Boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e85(Boolean bool, Continuation continuation) {
        super(2, continuation);
        this.i = bool;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        e85 e85Var = new e85(this.i, continuation);
        e85Var.h = obj;
        return e85Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e85) create((kig) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        kig kigVar = (kig) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        a aVar = kigVar.b;
        a.C0030a c0030a = aVar instanceof a.C0030a ? (a.C0030a) aVar : null;
        return Boolean.valueOf((this.i.booleanValue() && (c0030a != null ? c0030a.getDismissible() : false)) ? false : true);
    }
}
