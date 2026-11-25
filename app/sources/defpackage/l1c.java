package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.FilterKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l1c implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ q3c d;

    public /* synthetic */ l1c(add addVar, q3c q3cVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = q3cVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        k1c k1cVar;
        t1c t1cVar;
        byte b = this.b;
        add addVar = this.c;
        q3c q3cVar = this.d;
        bj3 bj3Var = null;
        switch (b) {
            case 0:
                if (continuation instanceof k1c) {
                    k1cVar = (k1c) continuation;
                    int i = k1cVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        k1cVar.i = i - Level.ALL_INT;
                    } else {
                        k1cVar = new k1c(this, continuation);
                    }
                } else {
                    k1cVar = new k1c(this, continuation);
                }
                Object obj2 = k1cVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = k1cVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    if (((h5n) obj).c || q3cVar.X1 || q3cVar.Y1) {
                        k1cVar.i = 1;
                        if (addVar.emit(obj, k1cVar) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            default:
                if (continuation instanceof t1c) {
                    t1cVar = (t1c) continuation;
                    int i3 = t1cVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        t1cVar.i = i3 - Level.ALL_INT;
                    } else {
                        t1cVar = new t1c(this, continuation);
                    }
                } else {
                    t1cVar = new t1c(this, continuation);
                }
                Object obj3 = t1cVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = t1cVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    Filter filter = (Filter) obj;
                    rje distanceAwayIsochrone = filter.getDistanceAwayIsochrone();
                    String str = distanceAwayIsochrone != null ? distanceAwayIsochrone.a : null;
                    if (FilterKt.isDistanceAwayApplied(filter) && str != null) {
                        q3cVar.E6();
                        gj3 gj3VarA = q3cVar.M1.a(str);
                        if (gj3VarA != null) {
                            bj3Var = new bj3(gj3VarA);
                        }
                    }
                    t1cVar.i = 1;
                    if (addVar.emit(bj3Var, t1cVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
