package defpackage;

import com.qazaqtour.shared.premium.upsell.ui.embedded.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class udb extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ f3r i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ udb(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 4;
        f3r f3rVar = (f3r) obj;
        Boolean bool = (Boolean) obj2;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                udb udbVar = new udb(i, (Continuation) obj4, (byte) 0);
                udbVar.i = f3rVar;
                udbVar.j = zBooleanValue;
                udbVar.k = zBooleanValue2;
                return udbVar.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj3).booleanValue();
                udb udbVar2 = new udb(i, (Continuation) obj4, (byte) 1);
                udbVar2.i = f3rVar;
                udbVar2.j = zBooleanValue3;
                udbVar2.k = zBooleanValue4;
                return udbVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                f3r f3rVar = this.i;
                boolean z = this.j;
                boolean z2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((f3rVar instanceof b3r) && z && !z2) ? new sdb(a.b) : rdb.a;
            default:
                f3r f3rVar2 = this.i;
                boolean z3 = this.j;
                boolean z4 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z3 || z4) {
                    return null;
                }
                return f3rVar2;
        }
    }
}
