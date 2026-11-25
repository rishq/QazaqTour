package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tad extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tad(uad uadVar, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.l = uadVar;
        this.j = z;
        this.k = z2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        boolean z = this.k;
        boolean z2 = this.j;
        switch (b) {
            case 0:
                return new tad((uad) obj2, z2, z, continuation);
            case 1:
                return new tad(z2, (gxj) obj2, z, continuation);
            default:
                return new tad(z2, z, (pur) obj2, continuation);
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
        return ((tad) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        CoordinateBounds coordinateBoundsWorld;
        f44 z34Var;
        byte b = this.h;
        Object obj2 = this.l;
        boolean z = this.k;
        boolean z2 = this.j;
        CoordinateBounds coordinateBoundsSingleton = null;
        switch (b) {
            case 0:
                uad uadVar = (uad) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    yif yifVar = uadVar.l;
                    ufe ufeVar = ufe.b;
                    this.i = true;
                    obj = ((zif) yifVar).b(ufeVar, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.a;
                }
                uadVar.J4(new a8d(z2, z));
                return Unit.a;
            case 1:
                gxj gxjVar = (gxj) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    dgh[] dghVarArr = gxj.M1;
                    if (z2) {
                        coordinateBoundsWorld = gxjVar.G6();
                    } else {
                        CopyOnWriteArrayList<wtj> copyOnWriteArrayList = gxjVar.C;
                        ArrayList arrayList = new ArrayList();
                        for (wtj wtjVar : copyOnWriteArrayList) {
                            vpj vpjVar = wtjVar instanceof vpj ? (vpj) wtjVar : null;
                            CoordinateBounds coordinateBounds = vpjVar != null ? vpjVar.c : null;
                            if (coordinateBounds != null) {
                                arrayList.add(coordinateBounds);
                            }
                        }
                        int size = arrayList.size();
                        if (size == 0) {
                            vie vieVarU = gxjVar.f.u();
                            Point pointR = vieVarU != null ? tsi.R(vieVarU) : null;
                            if (pointR != null) {
                                coordinateBoundsSingleton = CoordinateBounds.singleton(pointR);
                            }
                        } else if (size != 1) {
                            Object objU = CollectionsKt.U(arrayList);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                objU = ((CoordinateBounds) objU).extend((CoordinateBounds) it.next());
                                objU.getClass();
                            }
                            coordinateBoundsSingleton = (CoordinateBounds) objU;
                        } else {
                            coordinateBoundsSingleton = (CoordinateBounds) CollectionsKt.U(arrayList);
                        }
                        y.a("MapDisplayFragmentViewModel", "VM getContentBounds: " + coordinateBoundsSingleton);
                        coordinateBoundsWorld = coordinateBoundsSingleton;
                    }
                    g7 g7Var = gxjVar.i;
                    if (z) {
                        if (coordinateBoundsWorld == null) {
                            coordinateBoundsWorld = CoordinateBounds.world();
                            coordinateBoundsWorld.getClass();
                        }
                        ((hxj) gxjVar.J.b.getValue()).getClass();
                        z34Var = new a44(coordinateBoundsWorld, 0.0d);
                    } else {
                        if (coordinateBoundsWorld == null) {
                            coordinateBoundsWorld = CoordinateBounds.world();
                            coordinateBoundsWorld.getClass();
                        }
                        z34Var = new z34(coordinateBoundsWorld);
                    }
                    this.i = true;
                    if (g7Var.v(z34Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    if (z2 && !z) {
                        pur purVar = (pur) obj2;
                        this.i = true;
                        Object objR = cn3.r(purVar.a(), ixr.c(0.0f, purVar.a.g(), 0.0f), null, new f8q(purVar, (byte) 19), this, 12);
                        if (objR != obj3) {
                            objR = Unit.a;
                        }
                        if (objR == obj3) {
                            return obj3;
                        }
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tad(boolean z, gxj gxjVar, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.j = z;
        this.l = gxjVar;
        this.k = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tad(boolean z, boolean z2, pur purVar, Continuation continuation) {
        super(2, continuation);
        this.j = z;
        this.k = z2;
        this.l = purVar;
    }
}
