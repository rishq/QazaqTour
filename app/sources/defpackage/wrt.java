package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wrt extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ast j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wrt(ast astVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = astVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new wrt(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new wrt(this.j, this.k, continuation, (byte) 1);
            default:
                return new wrt(this.j, this.k, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((wrt) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object userRatingsBreakdown;
        byte b = this.h;
        long j = this.k;
        ast astVar = this.j;
        switch (b) {
            case 0:
                nht nhtVar = astVar.y;
                vnt vntVar = astVar.x;
                ynt yntVar = astVar.w;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    byte b2 = 11;
                    List list = (List) khg.x0(yntVar.a, true, false, new f9s(j, b2));
                    yntVar.getClass();
                    list.getClass();
                    khg.x0(yntVar.a, false, true, new lgt(yntVar, list, b2));
                    byte b3 = 9;
                    List list2 = (List) khg.x0(vntVar.a, true, false, new f9s(j, b3));
                    vntVar.getClass();
                    list2.getClass();
                    khg.x0(vntVar.a, false, true, new lgt(vntVar, list2, b3));
                    List list3 = (List) khg.x0(nhtVar.a, true, false, new f9s(j, (byte) 7));
                    nhtVar.getClass();
                    list3.getClass();
                    khg.x0(nhtVar.a, false, true, new lgt(nhtVar, list3, (byte) 3));
                    m7j m7jVar = astVar.A;
                    this.i = true;
                    if (m7jVar.a(j, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                astVar.Y(new urt(this.k, 0L, 0L, 0L, vrt.c));
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    b7j b7jVar = astVar.z;
                    this.i = true;
                    objC = b7jVar.c(j, this);
                    if (objC == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = obj;
                }
                het hetVar = (het) objC;
                if (hetVar != null) {
                    return bst.b(hetVar);
                }
                return null;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                try {
                    if (!z3) {
                        hzg.W(obj);
                        IAllTrailsService iAllTrailsService = astVar.t;
                        this.i = true;
                        userRatingsBreakdown = iAllTrailsService.getUserRatingsBreakdown(j, this);
                        if (userRatingsBreakdown == vo6Var3) {
                            return vo6Var3;
                        }
                    } else {
                        if (!z3) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        userRatingsBreakdown = obj;
                    }
                    return new kyi(userRatingsBreakdown);
                } catch (Exception e) {
                    return new myi(e);
                }
        }
    }
}
