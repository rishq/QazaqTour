package defpackage;

import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.FilterKt;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lyf extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ sbb i;
    public /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lyf(byte b) {
        super(3, null);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        sbb sbbVar = (sbb) obj;
        Boolean bool = (Boolean) obj2;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                lyf lyfVar = new lyf(i, (Continuation) obj3, (byte) 0);
                lyfVar.i = sbbVar;
                lyfVar.j = zBooleanValue;
                return lyfVar.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                lyf lyfVar2 = new lyf(i, (Continuation) obj3, (byte) 1);
                lyfVar2.i = sbbVar;
                lyfVar2.j = zBooleanValue2;
                return lyfVar2.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a0  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                sbb sbbVar = this.i;
                boolean z = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(sbbVar, Boolean.valueOf(z));
            default:
                sbb sbbVar2 = this.i;
                boolean z2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Filter filter = sbbVar2.a;
                tfg tfgVar = wyc.a;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (dzc bzcVar : tfgVar.b) {
                    bzc bzcVar2 = bzcVar instanceof bzc ? (bzc) bzcVar : null;
                    if (bzcVar2 != null) {
                        azc azcVar = bzcVar2.a;
                        boolean z3 = false;
                        if (!z2 || azcVar == azc.All) {
                            Filter filter2 = new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
                            switch (dzf.a[azcVar.ordinal()]) {
                                case 1:
                                    if (FilterKt.appliedFilterCount(filter) > 0) {
                                        z3 = true;
                                    }
                                    break;
                                case 2:
                                    if (!Intrinsics.f(filter.getDifficulties(), filter2.getDifficulties())) {
                                        z3 = true;
                                    }
                                    break;
                                case 3:
                                    if (!Intrinsics.f(filter.getLength(), filter2.getLength())) {
                                        z3 = true;
                                    }
                                    break;
                                case 4:
                                    if (!Intrinsics.f(filter.getElevationGain(), filter2.getElevationGain())) {
                                        z3 = true;
                                    }
                                    break;
                                case 5:
                                    if (!Intrinsics.f(filter.getActivityUids(), filter2.getActivityUids())) {
                                        z3 = true;
                                    }
                                    break;
                                case 6:
                                    if (!Intrinsics.f(filter.getFeatureUids(), filter2.getFeatureUids())) {
                                        z3 = true;
                                    }
                                    break;
                                default:
                                    k530.a();
                                    return null;
                            }
                        }
                        boolean z4 = z3;
                        cpy cpyVar = bzcVar2.b;
                        cpy cpyVar2 = bzcVar2.c;
                        u8g u8gVar = bzcVar2.e;
                        u8g u8gVar2 = bzcVar2.f;
                        azcVar.getClass();
                        cpyVar2.getClass();
                        u8gVar.getClass();
                        u8gVar2.getClass();
                        bzcVar = new bzc(azcVar, cpyVar, cpyVar2, z4, u8gVar, u8gVar2);
                    }
                    arrayList.add(bzcVar);
                }
                return isg.c0(arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lyf(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
