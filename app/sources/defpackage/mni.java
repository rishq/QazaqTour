package defpackage;

import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mni extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ nni i;
    public final /* synthetic */ fy10 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mni(nni nniVar, fy10 fy10Var, Continuation continuation) {
        super(2, continuation);
        this.i = nniVar;
        this.j = fy10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new mni(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((mni) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        k8r k8rVar = this.i.c;
        PrivacyPreferenceType.List list = new PrivacyPreferenceType.List(this.j.getLocalId());
        this.h = true;
        Object objF = k8rVar.f(list, this);
        return objF == vo6Var ? vo6Var : objF;
    }
}
