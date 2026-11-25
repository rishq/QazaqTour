package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yrc extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ ko40 i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yrc(ko40 ko40Var, String str, Continuation continuation) {
        super(1, continuation);
        this.i = ko40Var;
        this.j = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new yrc(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((yrc) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        mpv mpvVar = (mpv) this.i.d;
        this.h = true;
        Object objE = mpvVar.e(this.j, this);
        return objE == vo6Var ? vo6Var : objE;
    }
}
