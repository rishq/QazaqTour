package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ltq extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ otq i;
    public final /* synthetic */ j020 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ to6 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltq(otq otqVar, j020 j020Var, long j, to6 to6Var, Continuation continuation) {
        super(2, continuation);
        this.i = otqVar;
        this.j = j020Var;
        this.k = j;
        this.l = to6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ltq ltqVar = new ltq(this.i, this.j, this.k, this.l, continuation);
        ltqVar.h = obj;
        return ltqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ltq) create((mx4) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        mx4 mx4Var = (mx4) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        boolean z = mx4Var instanceof lx4;
        otq otqVar = this.i;
        if (z) {
            List list = ((lx4) mx4Var).a;
            otqVar.getClass();
            j020 j020Var = this.j;
            long j = this.k;
            if (otq.c(j020Var, j, list) && list.size() > 1) {
                tfj.i(otqVar.e.a(), "PollForCollaborativeListUseCase", "Other collaborators have joined list, switching to sync polling", null, 12);
                y1x y1xVar = otqVar.f;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                otqVar.d.l(new ktq(otqVar, j020Var, j, this.l, null));
            }
        } else if (mx4Var instanceof kx4) {
            int i = otqVar.g + 1;
            otqVar.g = i;
            if (i >= 2) {
                tfj.h(otqVar.e.a(), "PollForCollaborativeListUseCase", "Failed to fetch collaborators too many times, stopping polling. Error: " + ((kx4) mx4Var), null, null, null, 28);
                y1x y1xVar2 = otqVar.f;
                if (y1xVar2 != null) {
                    y1xVar2.a(null);
                }
            }
        }
        return Unit.a;
    }
}
