package defpackage;

import com.alltrails.alltrails.community.service.feed.models.a;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t6q extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ u6q i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6q(u6q u6qVar, int i, Continuation continuation) {
        super(1, continuation);
        this.i = u6qVar;
        this.j = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new t6q(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((t6q) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        u6q u6qVar = this.i;
        ipc ipcVar = u6qVar.f;
        mnc mncVar = u6qVar.g;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            int i = u6q.n;
            ArrayList arrayList = ipcVar.c;
            int i2 = this.j;
            hpc hpcVar = (hpc) arrayList.get(i2);
            wic wicVar = mncVar.i;
            int size = arrayList.size();
            long j = hpcVar.a;
            mf0 mf0Var = mf0.Photo;
            double d = hpcVar.e;
            String createdAt = hpcVar.getCreatedAt();
            long remoteId = hpcVar.d.getRemoteId();
            long j2 = hpcVar.b;
            int i3 = u6qVar.e;
            mf0Var.getClass();
            wicVar.getClass();
            wicVar.a.b(new d95(size, String.valueOf(j), mf0Var, i2, Double.valueOf(d), createdAt, String.valueOf(remoteId), String.valueOf(j2), i3));
            a aVar = u6qVar.h;
            if ((aVar instanceof a.b ? (a.b) aVar : null) != null) {
                mncVar.i.b(new pc0((Long) null, u6qVar.e, (a.b) aVar, mncVar.p, (of0) null, 49));
            }
            pic picVar = mncVar.c;
            ArrayList arrayList2 = ipcVar.c;
            this.h = true;
            if (picVar.a(i2, arrayList2, this) == vo6Var) {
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
