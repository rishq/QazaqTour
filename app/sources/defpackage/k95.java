package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k95 extends lwx implements c4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ boolean k;
    public /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k95(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = 5;
        Boolean bool = (Boolean) obj;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                k95 k95Var = new k95(i, (Continuation) obj5, (byte) 0);
                k95Var.i = zBooleanValue;
                k95Var.k = zBooleanValue2;
                k95Var.l = zBooleanValue3;
                k95Var.j = (String) obj4;
                return k95Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue4 = bool.booleanValue();
                boolean zBooleanValue5 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj4).booleanValue();
                k95 k95Var2 = new k95(i, (Continuation) obj5, (byte) 1);
                k95Var2.i = zBooleanValue4;
                k95Var2.j = (String) obj2;
                k95Var2.k = zBooleanValue5;
                k95Var2.l = zBooleanValue6;
                return k95Var2.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue7 = bool.booleanValue();
                boolean zBooleanValue8 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue9 = ((Boolean) obj3).booleanValue();
                k95 k95Var3 = new k95(i, (Continuation) obj5, (byte) 2);
                k95Var3.i = zBooleanValue7;
                k95Var3.k = zBooleanValue8;
                k95Var3.l = zBooleanValue9;
                k95Var3.j = (eez) obj4;
                return k95Var3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = false;
        switch (this.h) {
            case 0:
                boolean z2 = this.i;
                boolean z3 = this.k;
                boolean z4 = this.l;
                String str = (String) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z2 && z4 && !StringsKt.T(str)) {
                    z = true;
                }
                if (z3) {
                    return j95.Loading;
                }
                return z ? j95.Enabled : j95.Disabled;
            case 1:
                boolean z5 = this.i;
                String str2 = (String) this.j;
                boolean z6 = this.k;
                boolean z7 = this.l;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new zm9(4, Boolean.valueOf(Intrinsics.f(str2, "wifi")), (z6 && z7) ? Boolean.valueOf(z5) : null);
            default:
                boolean z8 = this.i;
                boolean z9 = this.k;
                boolean z10 = this.l;
                eez eezVar = (eez) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z8 && z9 && z10 && eezVar == eez.OFF) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
