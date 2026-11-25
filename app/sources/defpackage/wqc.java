package defpackage;

import com.qazaqtour.model.filter.Filter;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wqc extends lwx implements Function2 {
    public mil h;
    public ncj i;
    public Object j;
    public byte k;
    public final /* synthetic */ ncj l;
    public final /* synthetic */ sbb m;
    public final /* synthetic */ iu n;
    public final /* synthetic */ sob o;
    public final /* synthetic */ sbb p;
    public final /* synthetic */ psb q;
    public final /* synthetic */ wc5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqc(ncj ncjVar, sbb sbbVar, Continuation continuation, iu iuVar, sob sobVar, sbb sbbVar2, psb psbVar, wc5 wc5Var) {
        super(2, continuation);
        this.l = ncjVar;
        this.m = sbbVar;
        this.n = iuVar;
        this.o = sobVar;
        this.p = sbbVar2;
        this.q = psbVar;
        this.r = wc5Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new wqc(this.l, this.m, continuation, this.n, this.o, this.p, this.q, this.r);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((wqc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a8 A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, blocks: (B:7:0x0016, B:34:0x00a0, B:36:0x00a8, B:39:0x00af, B:40:0x00b9), top: B:50:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, blocks: (B:7:0x0016, B:34:0x00a0, B:36:0x00a8, B:39:0x00af, B:40:0x00b9), top: B:50:0x0016 }] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        ncj ncjVar;
        mil milVar;
        sbb sbbVar;
        mil milVar2;
        xsb xsbVar;
        Object objH;
        ncj ncjVar2;
        vpb vpbVar;
        upb upbVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.k;
        boolean z = true;
        try {
            if (b == 0) {
                hzg.W(obj);
                ncj ncjVar3 = this.l;
                oil oilVar = ncjVar3.c;
                this.h = oilVar;
                this.i = ncjVar3;
                sbb sbbVar2 = this.m;
                this.j = sbbVar2;
                this.k = (byte) 1;
                if (oilVar.a(this) != vo6Var) {
                    ncjVar = ncjVar3;
                    milVar = oilVar;
                    sbbVar = sbbVar2;
                }
                return vo6Var;
            }
            if (b != 1) {
                if (b != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xsb xsbVar2 = (xsb) this.j;
                ncjVar2 = this.i;
                milVar2 = this.h;
                try {
                    hzg.W(obj);
                    xsbVar = xsbVar2;
                    objH = obj;
                    vpbVar = (vpb) objH;
                    ofy ofyVar = ncjVar2.b;
                    if (vpbVar instanceof upb) {
                        upbVar = (upb) vpbVar;
                    } else {
                        upbVar = null;
                    }
                    ofyVar.m(new dvp("num_search_results", Integer.valueOf(upbVar != null ? ((ArrayList) upbVar.a()).size() : 0)), xsbVar);
                    ofyVar.c(xsbVar);
                    milVar2.c(null);
                    return vpbVar;
                } catch (Throwable th) {
                    th = th;
                    milVar2.c(null);
                    throw th;
                }
            }
            sbbVar = (sbb) this.j;
            ncj ncjVar4 = this.i;
            mil milVar3 = this.h;
            hzg.W(obj);
            ncjVar = ncjVar4;
            milVar = milVar3;
            xsbVar = xsb.ExploreApiSearch;
            ncjVar.a(xsbVar, sbbVar);
            iu iuVar = this.n;
            sob sobVar = this.o;
            Filter filter = this.p.a;
            psb psbVar = this.q;
            wc5 wc5Var = this.r;
            this.h = milVar;
            this.i = ncjVar;
            this.j = xsbVar;
            this.k = (byte) 2;
            if (Intrinsics.f((rje) iuVar.i, filter.getDistanceAwayIsochrone()) || filter.getDistanceAwayIsochrone() == null) {
                z = false;
            }
            if (z || filter.getDistanceAwayIsochrone() == null) {
                iuVar.i = filter.getDistanceAwayIsochrone();
            }
            objH = iuVar.h(sobVar, filter, psbVar, z, wc5Var, this);
            if (objH != vo6Var) {
                ncjVar2 = ncjVar;
                milVar2 = milVar;
                vpbVar = (vpb) objH;
                ofy ofyVar2 = ncjVar2.b;
                if (vpbVar instanceof upb) {
                    upbVar = (upb) vpbVar;
                } else {
                    upbVar = null;
                }
                ofyVar2.m(new dvp("num_search_results", Integer.valueOf(upbVar != null ? ((ArrayList) upbVar.a()).size() : 0)), xsbVar);
                ofyVar2.c(xsbVar);
                milVar2.c(null);
                return vpbVar;
            }
            return vo6Var;
        } catch (Throwable th2) {
            th = th2;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }
}
