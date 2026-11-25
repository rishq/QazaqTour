package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nti extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nti(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                nti ntiVar = new nti(i, (Continuation) obj3, (byte) 0);
                ntiVar.j = (jri) obj;
                ntiVar.i = zBooleanValue;
                return ntiVar.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                nti ntiVar2 = new nti(i, (Continuation) obj3, (byte) 1);
                ntiVar2.j = (nsy) obj;
                ntiVar2.i = zBooleanValue2;
                return ntiVar2.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                nti ntiVar3 = new nti(i, (Continuation) obj3, (byte) 2);
                ntiVar3.j = (Boolean) obj;
                ntiVar3.i = zBooleanValue3;
                return ntiVar3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                jri jriVar = (jri) this.j;
                boolean z = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(jriVar, Boolean.valueOf(z));
            case 1:
                nsy nsyVar = (nsy) this.j;
                boolean z2 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nsyVar.getClass();
                return nsy.a(nsyVar, z2);
            default:
                Boolean bool = (Boolean) this.j;
                boolean z3 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(bool.booleanValue() && z3);
        }
    }
}
