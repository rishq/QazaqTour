package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kui extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kui(long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                kui kuiVar = new kui(this.j, continuation, (byte) 0);
                kuiVar.i = obj;
                return kuiVar;
            case 1:
                kui kuiVar2 = new kui(this.j, continuation, (byte) 1);
                kuiVar2.i = obj;
                return kuiVar2;
            case 2:
                kui kuiVar3 = new kui(this.j, continuation, (byte) 2);
                kuiVar3.i = obj;
                return kuiVar3;
            default:
                kui kuiVar4 = new kui(this.j, continuation, (byte) 3);
                kuiVar4.i = obj;
                return kuiVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((kui) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((kui) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((kui) create((szu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((kui) create((u7s) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.j;
        switch (b) {
            case 0:
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVar = pui.c;
                d0r d0rVar2 = new d0r(d6e.i(j, "end_time_notification_shown_"));
                Boolean bool = Boolean.TRUE;
                ghlVar.getClass();
                ghlVar.f(d0rVar2, bool);
                return Unit.a;
            case 1:
                ghl ghlVar2 = (ghl) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVar3 = pui.c;
                d0r d0rVar4 = new d0r(d6e.i(j, "live_share_intro_shown"));
                Boolean bool2 = Boolean.TRUE;
                ghlVar2.getClass();
                ghlVar2.f(d0rVar4, bool2);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uzu uzuVar = ((szu) this.i).a;
                uzuVar.c(uzuVar.k, j, 1);
                return Unit.a;
            default:
                u7s u7sVar = (u7s) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(u7sVar.a == j && u7sVar.e.isRecording());
        }
    }
}
