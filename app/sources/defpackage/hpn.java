package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hpn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ wpn j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hpn(wpn wpnVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = wpnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        wpn wpnVar = this.j;
        switch (b) {
            case 0:
                hpn hpnVar = new hpn(wpnVar, continuation, (byte) 0);
                hpnVar.i = obj;
                return hpnVar;
            default:
                hpn hpnVar2 = new hpn(wpnVar, continuation, (byte) 1);
                hpnVar2.i = obj;
                return hpnVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((hpn) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((hpn) create((aqn) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        wpn wpnVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                Pair pair = (Pair) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lxm lxmVar = (lxm) pair.b;
                lxm lxmVar2 = (lxm) pair.c;
                jxm jxmVar = jxm.c;
                Continuation continuation = null;
                if (Intrinsics.f(lxmVar2, jxmVar) && !Intrinsics.f(lxmVar, jxmVar)) {
                    e6x e6xVar = wpnVar.s;
                    Boolean bool = Boolean.FALSE;
                    e6xVar.getClass();
                    e6xVar.m(null, bool);
                } else if (!Intrinsics.f(lxmVar2, jxmVar) && Intrinsics.f(lxmVar, jxmVar)) {
                    int i = wpn.y;
                    ln1.f0(a930.G(wpnVar), null, null, new kpn(wpnVar, continuation, (byte) 4), 3);
                }
                break;
            default:
                aqn aqnVar = (aqn) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = wpnVar.n;
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, aqnVar));
                break;
        }
        return Unit.a;
    }
}
