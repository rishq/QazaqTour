package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a1c extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ q3c i;
    public final /* synthetic */ List j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1c(q3c q3cVar, Continuation continuation, List list, long j, long j2, long j3) {
        super(2, continuation);
        this.i = q3cVar;
        this.j = list;
        this.k = j;
        this.l = j2;
        this.m = j3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1c(this.i, continuation, this.j, this.k, this.l, this.m);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            List list = this.j;
            long size = list.size();
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((yob) it.next()).b == dpb.POI && (i = i + 1) < 0) {
                        iz4.o();
                        throw null;
                    }
                }
            }
            ozb ozbVar = new ozb(size, i, this.k, this.l, this.m);
            y.a("ExploreViewModel", "Sending " + ozbVar);
            sm3 sm3Var = this.i.N1;
            this.h = true;
            if (sm3Var.send(ozbVar, this) == vo6Var) {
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
