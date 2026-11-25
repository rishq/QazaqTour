package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n1c extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Pair i;
    public /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n1c(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        Pair pair = (Pair) obj;
        Boolean bool = (Boolean) obj2;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                n1c n1cVar = new n1c(i, (Continuation) obj3, (byte) 0);
                n1cVar.i = pair;
                n1cVar.j = zBooleanValue;
                return n1cVar.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                n1c n1cVar2 = new n1c(i, (Continuation) obj3, (byte) 1);
                n1cVar2.i = pair;
                n1cVar2.j = zBooleanValue2;
                return n1cVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                Pair pair = this.i;
                boolean z = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(pair.c, Boolean.valueOf(z));
            default:
                Pair pair2 = this.i;
                boolean z2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) pair2.b).booleanValue();
                boolean zBooleanValue2 = ((Boolean) pair2.c).booleanValue();
                if (!zBooleanValue) {
                    return vuz.Hidden;
                }
                if (z2) {
                    return !zBooleanValue2 ? vuz.LotteryUnavailable : vuz.Online;
                }
                return vuz.Offline;
        }
    }
}
