package defpackage;

import com.alltrails.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c1c extends lwx implements Function2 {
    public mlq h;
    public al0 i;
    public ArrayList j;
    public long k;
    public boolean l;
    public final /* synthetic */ q3c m;
    public final /* synthetic */ long n;
    public final /* synthetic */ i43 o;
    public final /* synthetic */ List p;
    public final /* synthetic */ Double q;
    public final /* synthetic */ long r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1c(q3c q3cVar, long j, i43 i43Var, List list, Double d, long j2, Continuation continuation) {
        super(2, continuation);
        this.m = q3cVar;
        this.n = j;
        this.o = i43Var;
        this.p = list;
        this.q = d;
        this.r = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1c(this.m, this.n, this.o, this.p, this.q, this.r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c1c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        mlq mlqVar;
        al0 al0Var;
        al0 al0Var2;
        ArrayList arrayList;
        long j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.l;
        if (!z) {
            hzg.W(obj);
            q3c q3cVar = this.m;
            mlqVar = q3cVar.w;
            i43 i43VarFromLegacyEquivalent = this.o;
            if (i43VarFromLegacyEquivalent.isLegacyType()) {
                i43VarFromLegacyEquivalent = i43VarFromLegacyEquivalent.fromLegacyEquivalent();
            }
            switch (cz0.c[i43VarFromLegacyEquivalent.ordinal()]) {
                case 1:
                    al0Var = al0.Alltrailsv2;
                    break;
                case 2:
                    al0Var = al0.Osm;
                    break;
                case 3:
                    al0Var = al0.Ocm;
                    break;
                case 4:
                    al0Var = al0.Road;
                    break;
                case 5:
                    al0Var = al0.Satellite;
                    break;
                case 6:
                    al0Var = al0.Topo;
                    break;
                case 7:
                    al0Var = al0.Terrain;
                    break;
                case 8:
                    al0Var = al0.Worldtopo;
                    break;
                case 9:
                    al0Var = al0.IgnPlan;
                    break;
                case 10:
                    al0Var = al0.IgnScan25;
                    break;
                case 11:
                    al0Var = al0.BritishOs;
                    break;
                default:
                    al0Var = al0.Unknown;
                    break;
            }
            al0Var2 = al0Var;
            List list = this.p;
            ArrayList arrayListV = list != null ? j62.V(list) : null;
            nw3 nw3Var = q3cVar.W1;
            this.h = mlqVar;
            this.i = al0Var2;
            this.j = arrayListV;
            long j2 = this.n;
            this.k = j2;
            this.l = true;
            obj = cn3.O(nw3Var, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
            arrayList = arrayListV;
            j = j2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.k;
            ArrayList arrayList2 = this.j;
            al0Var2 = this.i;
            mlqVar = this.h;
            hzg.W(obj);
            arrayList = arrayList2;
        }
        mlq mlqVar2 = mlqVar;
        al0 al0Var3 = al0Var2;
        Filter filter = (Filter) obj;
        mlqVar2.a.b(new rkb(filter != null ? nyc.d(filter) : null, al0Var3, arrayList, Long.valueOf(this.r), Long.valueOf(j), Long.valueOf((long) this.q.doubleValue())));
        return Unit.a;
    }
}
