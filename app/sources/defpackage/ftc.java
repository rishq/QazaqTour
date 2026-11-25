package defpackage;

import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ftc extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ htc i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ftc(htc htcVar, long j, Continuation continuation) {
        super(1, continuation);
        this.i = htcVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new ftc(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ftc) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        String language = Locale.getDefault().getLanguage();
        qpv qpvVar = this.i.b;
        language.getClass();
        this.h = true;
        Object objB = qpvVar.b(this.j, language, this);
        return objB == vo6Var ? vo6Var : objB;
    }
}
