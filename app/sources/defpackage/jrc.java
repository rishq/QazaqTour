package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jrc extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ bhp i;
    public final /* synthetic */ mrc j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrc(bhp bhpVar, mrc mrcVar, long j, Continuation continuation) {
        super(1, continuation);
        this.i = bhpVar;
        this.j = mrcVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new jrc(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((jrc) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        uip uipVar;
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
        bhp bhpVar = this.i;
        bhpVar.getClass();
        switch (rip.a[bhpVar.ordinal()]) {
            case 1:
                uipVar = sip.a;
                break;
            case 2:
                uipVar = tip.a;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                ea20.h("park section ", bhpVar, " does not have photo query parameters set");
                return null;
            default:
                k530.a();
                return null;
        }
        mpv mpvVar = this.j.a;
        String strA = uipVar.a();
        this.h = true;
        Object objC = mpvVar.c(this.k, strA, 20, this);
        return objC == vo6Var ? vo6Var : objC;
    }
}
