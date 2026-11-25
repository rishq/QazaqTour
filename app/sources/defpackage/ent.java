package defpackage;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ent extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ hnt j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ent(hnt hntVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = hntVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        hnt hntVar = this.j;
        switch (b) {
            case 0:
                return new ent(hntVar, continuation, (byte) 0);
            default:
                return new ent(hntVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ent) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        hnt hntVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ta2 ta2Var = hntVar.n;
                    this.i = true;
                    obj = ta2Var.Y();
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
                ArrayList arrayList = new ArrayList();
                for (ggz ggzVar : (Iterable) obj) {
                    Pair pair = ggzVar.getUid() != null ? new Pair(ggzVar.getUid(), ggzVar.getName()) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return sjk.l(arrayList);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ta2 ta2Var2 = hntVar.n;
                    this.i = true;
                    obj = ta2Var2.Z();
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ArrayList<ggz> arrayListR = jz4.r(((Map) obj).values());
                ArrayList arrayList2 = new ArrayList();
                for (ggz ggzVar2 : arrayListR) {
                    Pair pair2 = ggzVar2.getUid() != null ? new Pair(ggzVar2.getUid(), ggzVar2.getName()) : null;
                    if (pair2 != null) {
                        arrayList2.add(pair2);
                    }
                }
                return sjk.l(arrayList2);
        }
    }
}
