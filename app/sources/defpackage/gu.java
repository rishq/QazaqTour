package defpackage;

import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gu extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ iu i;
    public final /* synthetic */ SaveToListItem j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu(iu iuVar, SaveToListItem saveToListItem, Continuation continuation) {
        super(2, continuation);
        this.i = iuVar;
        this.j = saveToListItem;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new gu(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        iu iuVar = this.i;
        if (!z) {
            hzg.W(obj);
            w9t w9tVar = (w9t) iuVar.c;
            this.h = true;
            obj = w9tVar.a(this.j, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        UpsellTrigger.Behavioral behavioral = (UpsellTrigger.Behavioral) obj;
        if (behavioral != null) {
            ((car) ((baw) iuVar.f)).c((mk1) iuVar.e, behavioral, null);
        }
        return Unit.a;
    }
}
