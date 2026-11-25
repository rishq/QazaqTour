package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gwj extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ gxj i;
    public final /* synthetic */ MapPageContext j;
    public final /* synthetic */ MapOptionsArgs.InitialTab k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gwj(gxj gxjVar, MapPageContext mapPageContext, MapOptionsArgs.InitialTab initialTab, Continuation continuation) {
        super(2, continuation);
        this.i = gxjVar;
        this.j = mapPageContext;
        this.k = initialTab;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new gwj(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gwj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        gxj gxjVar = this.i;
        anc ancVar = gxjVar.r;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            m4w m4wVar = gxjVar.L;
            sxj sxjVar = new sxj(ancVar.r() && ((ymg) ancVar.c).n() && ((jrj) ((g1s) gxjVar.i.f).b.getValue()).p, ((hxj) gxjVar.I.getValue()).b, this.j, this.k);
            this.h = true;
            if (m4wVar.emit(sxjVar, this) == vo6Var) {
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
