package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rdm extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ a i;
    public final /* synthetic */ cm0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rdm(a aVar, cm0 cm0Var, Continuation continuation) {
        super(2, continuation);
        this.i = aVar;
        this.j = cm0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new rdm(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((rdm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        b40.c cVarM29boximpl;
        b40 map;
        b40 map2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        v30 v30Var = null;
        if (!z) {
            hzg.W(obj);
            a aVar = this.i;
            i3m i3mVar = aVar.b2;
            Long l = aVar.f2;
            bf20 bf20Var = aVar.U1;
            if (bf20Var == null || (map2 = bf20Var.getMap()) == null) {
                cVarM29boximpl = null;
            } else {
                Long l2 = new Long(map2.getLocalId());
                if (l2.longValue() <= 0) {
                    l2 = null;
                }
                if (l2 != null) {
                    cVarM29boximpl = b40.c.m29boximpl(b40.c.m30constructorimpl(l2.longValue()));
                } else {
                    cVarM29boximpl = null;
                }
            }
            bf20 bf20Var2 = aVar.U1;
            if (bf20Var2 != null && (map = bf20Var2.getMap()) != null) {
                Long l3 = new Long(map.getTrailId());
                if (l3.longValue() <= 0) {
                    l3 = null;
                }
                if (l3 != null) {
                    v30Var = new v30(l3.longValue());
                }
            }
            this.h = true;
            if (i3mVar.i(l, this.j, cVarM29boximpl, v30Var, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
