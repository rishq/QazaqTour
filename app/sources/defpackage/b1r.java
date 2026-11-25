package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b1r extends lwx implements Function2 {
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ HashSet i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Context l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1r(ArrayList arrayList, HashSet hashSet, int i, int i2, Context context, Continuation continuation) {
        super(2, continuation);
        this.h = arrayList;
        this.i = hashSet;
        this.j = i;
        this.k = i2;
        this.l = context;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1r(this.h, this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b1r) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        HashSet hashSet;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        y.a("TryPreloadRecommendedGuideImages", "Starting recommended guide image preload");
        List listF0 = CollectionsKt.F0(10, this.h);
        ArrayList<c5s> arrayList = new ArrayList();
        Iterator it = listF0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            hashSet = this.i;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (!hashSet.contains(new Long(((c5s) next).b))) {
                arrayList.add(next);
            }
        }
        for (c5s c5sVar : arrayList) {
            y.a("TryPreloadRecommendedGuideImages", "Preloading image for recommended guide " + c5sVar.b);
            pgj.L(this.l, nw4.q(this.j, this.k, c5sVar.d), new yyq(hashSet, c5sVar, (byte) 1));
        }
        return Unit.a;
    }
}
