package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ami extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ lxm j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ami(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        Boolean bool = (Boolean) obj;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                ami amiVar = new ami(i, (Continuation) obj3, (byte) 0);
                amiVar.i = zBooleanValue;
                amiVar.j = (lxm) obj2;
                return amiVar.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                ami amiVar2 = new ami(i, (Continuation) obj3, (byte) 1);
                amiVar2.i = zBooleanValue2;
                amiVar2.j = (lxm) obj2;
                return amiVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = true;
        switch (this.h) {
            case 0:
                boolean z2 = this.i;
                lxm lxmVar = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!z2 && lxmVar.b == mwm.Full);
            default:
                boolean z3 = this.i;
                lxm lxmVar2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z3 && !lxmVar2.a()) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
