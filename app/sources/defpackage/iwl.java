package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iwl extends lwx implements y3e {
    public /* synthetic */ boolean h;
    public /* synthetic */ boolean i;
    public final /* synthetic */ kwl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwl(kwl kwlVar, Continuation continuation) {
        super(3, continuation);
        this.j = kwlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        iwl iwlVar = new iwl(this.j, (Continuation) obj3);
        iwlVar.h = zBooleanValue;
        iwlVar.i = zBooleanValue2;
        return iwlVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.h;
        boolean z2 = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        this.j.n.m(null, Boolean.valueOf(z));
        return new cwl(z, z2);
    }
}
