package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fmb extends lwx implements d4e {
    public /* synthetic */ r3c h;
    public /* synthetic */ aub i;
    public /* synthetic */ List j;
    public /* synthetic */ elb k;
    public /* synthetic */ Pair l;
    public final /* synthetic */ i550 m;
    public final /* synthetic */ q3c n;
    public final /* synthetic */ Context o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmb(i550 i550Var, q3c q3cVar, Context context, Continuation continuation) {
        super(6, continuation);
        this.m = i550Var;
        this.n = q3cVar;
        this.o = context;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        jlb jlbVar;
        flb flbVar;
        r3c r3cVar = this.h;
        aub aubVar = this.i;
        List list = this.j;
        elb elbVar = this.k;
        Pair pair = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        vrb vrbVar = (vrb) pair.b;
        boolean zBooleanValue = ((Boolean) pair.c).booleanValue();
        if (vrbVar != null || zBooleanValue) {
            jlbVar = null;
        } else {
            dlb dlbVar = elbVar instanceof dlb ? (dlb) elbVar : null;
            if (dlbVar != null) {
                jlbVar = new jlb(dlbVar);
            } else {
                jlbVar = null;
            }
        }
        if (aubVar instanceof wtb) {
            flbVar = r3cVar.g.d ? flb.SortLoading : flb.FullLoading;
        } else {
            flbVar = flb.Loaded;
        }
        cpy cpyVar = r3cVar.g.c;
        q3c q3cVar = this.n;
        aue aueVar = q3cVar.u;
        r3c r3cVar2 = (r3c) q3cVar.d.d.b.getValue();
        aueVar.getClass();
        r3cVar2.getClass();
        List list2 = r3cVar2.b;
        String string = r3cVar2.e.a;
        if (list2.isEmpty() || string.length() == 0) {
            string = aueVar.a.getString(R.string.no_results_short);
            string.getClass();
        }
        boolean z = ((dab) q3cVar.k).d().getNlsQuery() != null;
        flbVar.getClass();
        cpyVar.getClass();
        return CollectionsKt.s0(w52.v(new olb[]{(r3cVar.b.isEmpty() && flbVar == flb.Loaded) ? null : new glb(flbVar, string, cpyVar, z), jlbVar, vrbVar != null ? new ilb(lwi.j0(vrbVar, this.o, ma4.Subtle)) : null}), list);
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        q3c q3cVar = this.n;
        Context context = this.o;
        fmb fmbVar = new fmb(this.m, q3cVar, context, (Continuation) obj6);
        fmbVar.h = (r3c) obj;
        fmbVar.i = (aub) obj2;
        fmbVar.j = (List) obj3;
        fmbVar.k = (elb) obj4;
        fmbVar.l = (Pair) obj5;
        return fmbVar.invokeSuspend(Unit.a);
    }
}
