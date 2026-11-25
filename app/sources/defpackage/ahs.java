package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ahs extends lwx implements d4e {
    public /* synthetic */ boolean h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;
    public /* synthetic */ boolean l;

    public ahs(Continuation continuation) {
        super(6, continuation);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.h;
        boolean z2 = this.i;
        boolean z3 = this.j;
        boolean z4 = this.k;
        boolean z5 = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return Boolean.valueOf(!z5 && (z || z2) && z3 && z4);
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue5 = ((Boolean) obj5).booleanValue();
        ahs ahsVar = new ahs((Continuation) obj6);
        ahsVar.h = zBooleanValue;
        ahsVar.i = zBooleanValue2;
        ahsVar.j = zBooleanValue3;
        ahsVar.k = zBooleanValue4;
        ahsVar.l = zBooleanValue5;
        return ahsVar.invokeSuspend(Unit.a);
    }
}
