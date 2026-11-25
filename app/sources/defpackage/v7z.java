package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v7z extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ pyi i;
    public /* synthetic */ lb10 j;
    public final /* synthetic */ a8z k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v7z(byte b, a8z a8zVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.k = a8zVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        a8z a8zVar = this.k;
        pyi pyiVar = (pyi) obj;
        lb10 lb10Var = (lb10) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                v7z v7zVar = new v7z((byte) 0, a8zVar, continuation);
                v7zVar.i = pyiVar;
                v7zVar.j = lb10Var;
                return v7zVar.invokeSuspend(Unit.a);
            default:
                v7z v7zVar2 = new v7z((byte) 1, a8zVar, continuation);
                v7zVar2.i = pyiVar;
                v7zVar2.j = lb10Var;
                return v7zVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        byte b = this.h;
        a8z a8zVar = this.k;
        switch (b) {
            case 0:
                pyi pyiVar = this.i;
                lb10 lb10Var = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                u7z u7zVar = new u7z(a8zVar, lb10Var);
                pyiVar.getClass();
                if (pyiVar instanceof oyi) {
                    objInvoke = u7zVar.invoke(((oyi) pyiVar).a);
                } else {
                    if (!(pyiVar instanceof lyi)) {
                        k530.a();
                        return null;
                    }
                    y.b("TourCacheUseCase", "Error while get route photo tour data", ((lyi) pyiVar).a);
                    objInvoke = p7z.a;
                }
                e6x e6xVar = a8zVar.l;
                e6xVar.getClass();
                e6xVar.m(null, (s7z) objInvoke);
                return Unit.a;
            default:
                pyi pyiVar2 = this.i;
                lb10 lb10Var2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pyiVar2.a(new u7z(lb10Var2, a8zVar), new lqw((Object) a8zVar, (byte) 17));
                return Unit.a;
        }
    }
}
