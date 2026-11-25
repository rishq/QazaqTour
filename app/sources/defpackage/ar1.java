package defpackage;

import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ar1 extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar1() {
        super(4, null);
        this.h = (byte) 2;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 4;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ar1 ar1Var = new ar1(i, (Continuation) obj4, (byte) 0);
                ar1Var.i = (Set) obj;
                ar1Var.k = (cr1) obj2;
                ar1Var.j = zBooleanValue;
                return ar1Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                ar1 ar1Var2 = new ar1(i, (Continuation) obj4, (byte) 1);
                ar1Var2.k = (ioh) obj;
                ar1Var2.i = (Set) obj2;
                ar1Var2.j = zBooleanValue2;
                return ar1Var2.invokeSuspend(Unit.a);
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                ar1 ar1Var3 = new ar1(i, (Continuation) obj4, (byte) 2);
                ar1Var3.i = (l7v) obj;
                ar1Var3.k = (u5s) obj2;
                ar1Var3.j = zBooleanValue3;
                return ar1Var3.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                ar1 ar1Var4 = new ar1(i, (Continuation) obj4, (byte) 3);
                ar1Var4.j = zBooleanValue4;
                ar1Var4.i = (eez) obj2;
                ar1Var4.k = (ggz) obj3;
                return ar1Var4.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object obj2 = null;
        switch (this.h) {
            case 0:
                Set setH = (Set) this.i;
                cr1 cr1Var = (cr1) this.k;
                boolean z2 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cr1Var.getClass();
                setH.getClass();
                if (!cr1Var.b()) {
                    Set setF = nuv.f(setH, CollectionsKt.Q0(cr1Var.a));
                    Object obj3 = cr1Var.b;
                    if (obj3 != null && setH.contains(obj3)) {
                        obj2 = obj3;
                    }
                    setH = nuv.h(setF, obj2 != null ? luv.b(obj2) : jaa.b);
                }
                return new Pair(setH, Boolean.valueOf(z2));
            case 1:
                ioh iohVar = (ioh) this.k;
                Set set = (Set) this.i;
                boolean z3 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return (!set.contains(qlo.LandBoundariesOverlay) || z3) ? uor.c : new uor(iohVar.e);
            case 2:
                l7v l7vVar = (l7v) this.i;
                u5s u5sVar = (u5s) this.k;
                boolean z4 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new qpx(l7vVar, u5sVar, z4);
            default:
                boolean z5 = this.j;
                eez eezVar = (eez) this.i;
                ggz ggzVar = (ggz) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z5 && eezVar.isRecording()) {
                    if (CollectionsKt.O(ggzVar != null ? ggzVar.getUid() : null, yim.b)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar1(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
