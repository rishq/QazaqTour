package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r6f extends lwx implements d4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;
    public /* synthetic */ boolean l;
    public /* synthetic */ eez m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r6f(Continuation continuation, byte b) {
        super(6, continuation);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = true;
        switch (this.h) {
            case 0:
                boolean z2 = this.i;
                eez eezVar = this.m;
                boolean z3 = this.j;
                boolean z4 = this.k;
                boolean z5 = this.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z2 || (!eezVar.isRecording() && (!z3 || (z4 && !z5)))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                boolean z6 = this.i;
                boolean z7 = this.j;
                boolean z8 = this.k;
                boolean z9 = this.l;
                eez eezVar2 = this.m;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z10 = eezVar2 == eez.OFF;
                return new kee(z10 && (z6 || z7), z10 && z6 && !z8 && !z9, z10 && z7);
        }
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Boolean bool = (Boolean) obj;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                r6f r6fVar = new r6f((Continuation) obj6, (byte) 0);
                r6fVar.i = zBooleanValue;
                r6fVar.m = (eez) obj2;
                r6fVar.j = zBooleanValue2;
                r6fVar.k = zBooleanValue3;
                r6fVar.l = zBooleanValue4;
                return r6fVar.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue5 = bool.booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue7 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue8 = ((Boolean) obj4).booleanValue();
                r6f r6fVar2 = new r6f((Continuation) obj6, (byte) 1);
                r6fVar2.i = zBooleanValue5;
                r6fVar2.j = zBooleanValue6;
                r6fVar2.k = zBooleanValue7;
                r6fVar2.l = zBooleanValue8;
                r6fVar2.m = (eez) obj5;
                return r6fVar2.invokeSuspend(Unit.a);
        }
    }
}
