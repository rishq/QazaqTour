package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r520 extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ w520 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ r56.a k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r520(w520 w520Var, String str, r56.a aVar, Continuation continuation) {
        super(1, continuation);
        this.i = w520Var;
        this.j = str;
        this.k = aVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new r520(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((r520) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        p56 p56Var = this.i.c;
        r56 r56Var = new r56(this.j, this.k);
        this.h = true;
        Object userSearchResult = p56Var.getUserSearchResult(r56Var, this);
        return userSearchResult == vo6Var ? vo6Var : userSearchResult;
    }
}
