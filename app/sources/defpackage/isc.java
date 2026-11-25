package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class isc extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ src i;
    public final /* synthetic */ long j;
    public final /* synthetic */ tmp k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public isc(src srcVar, long j, tmp tmpVar, Continuation continuation) {
        super(1, continuation);
        this.i = srcVar;
        this.j = j;
        this.k = tmpVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new isc(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((isc) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        rfa rfaVar;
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
        mpv mpvVar = this.i.b;
        tmp tmpVar = this.k;
        tmpVar.getClass();
        int i = ump.a[tmpVar.ordinal()];
        if (i == 1) {
            rfaVar = rfa.Accessibility;
        } else if (i == 2) {
            rfaVar = rfa.HoursContact;
        } else {
            if (i != 3) {
                k530.a();
                return null;
            }
            rfaVar = rfa.PassesFees;
        }
        this.h = true;
        Object objB = mpvVar.b(this.j, rfaVar, this);
        return objB == vo6Var ? vo6Var : objB;
    }
}
