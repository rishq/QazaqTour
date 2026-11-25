package defpackage;

import com.alltrails.alltrails.ui.parks.b;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dmp extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ b l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dmp(byte b, b bVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = bVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        b bVar = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                dmp dmpVar = new dmp((byte) 0, bVar, continuation);
                dmpVar.j = addVar;
                dmpVar.k = obj2;
                return dmpVar.invokeSuspend(Unit.a);
            case 1:
                dmp dmpVar2 = new dmp((byte) 1, bVar, continuation);
                dmpVar2.j = addVar;
                dmpVar2.k = obj2;
                return dmpVar2.invokeSuspend(Unit.a);
            default:
                dmp dmpVar3 = new dmp((byte) 2, bVar, continuation);
                dmpVar3.j = addVar;
                dmpVar3.k = obj2;
                return dmpVar3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        xfu xfuVar;
        ycd cguVar;
        byte b = this.h;
        b bVar = this.l;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ((Number) obj2).intValue();
                    oh4 oh4VarC = ued.c(bVar.u, new emp((byte) 0, bVar, null));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, oh4VarC, this) == vo6Var) {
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
            case 1:
                add addVar2 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((Number) obj3).intValue();
                    b bVar2 = this.l;
                    long jC6 = bVar2.C6();
                    iop iopVar = bVar2.e;
                    if (jC6 > 0) {
                        long jC7 = bVar2.C6();
                        iopVar.getClass();
                        xfuVar = null;
                        cguVar = iopVar.a.q(jC7, new xtf(iopVar, jC7, null, (byte) 2), new cop(iopVar, null), new znp(iopVar, jC7, null, (byte) 2));
                    } else {
                        xfuVar = null;
                        spu spuVar = bVar2.d;
                        spuVar.getClass();
                        String str = (String) spuVar.b.h("ParkSlugKey");
                        if (str == null) {
                            k530.l("Park opened without an id or a slug");
                            return null;
                        }
                        iopVar.getClass();
                        cguVar = new cgu(new tqg(iopVar, str, null, (byte) 15));
                    }
                    ced cedVar = new ced(new ced(new ced(cguVar, new y61(2, bVar2, b.class, "updateAvailableGalleries", "updateAvailableGalleries(Lcom/alltrails/parks/domain/page/ParkPageSectionsResult;)V", 4, HttpConstants.CR), (byte) 2), new y61(2, bVar2, b.class, "cacheResolvedParkId", "cacheResolvedParkId(Lcom/alltrails/parks/domain/page/ParkPageSectionsResult;)V", 4, (byte) 14), (byte) 2), new cb9(2, xfuVar, (byte) 24));
                    this.j = xfuVar;
                    this.k = xfuVar;
                    this.i = true;
                    if (uq50.B(addVar2, cedVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar3 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ((Number) obj4).intValue();
                    oh4 oh4VarC2 = ued.c(bVar.u, new emp((byte) 2, bVar, null));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, oh4VarC2, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
