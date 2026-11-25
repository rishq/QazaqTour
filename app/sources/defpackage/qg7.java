package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qg7 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ rj7 d;

    public /* synthetic */ qg7(add addVar, rj7 rj7Var, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = rj7Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        pg7 pg7Var;
        ug7 ug7Var;
        byte b = this.b;
        rj7 rj7Var = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof pg7) {
                    pg7Var = (pg7) continuation;
                    int i = pg7Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        pg7Var.i = i - Level.ALL_INT;
                    } else {
                        pg7Var = new pg7(this, continuation);
                    }
                } else {
                    pg7Var = new pg7(this, continuation);
                }
                Object obj2 = pg7Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = pg7Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    if (Intrinsics.f(rj7Var.c, ij7.a)) {
                        pg7Var.i = 1;
                        if (addVar.emit(obj, pg7Var) == vo6Var) {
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
                if (continuation instanceof ug7) {
                    ug7Var = (ug7) continuation;
                    int i3 = ug7Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        ug7Var.i = i3 - Level.ALL_INT;
                    } else {
                        ug7Var = new ug7(this, continuation);
                    }
                } else {
                    ug7Var = new ug7(this, continuation);
                }
                Object obj3 = ug7Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = ug7Var.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    ((Number) obj).floatValue();
                    qj7 qj7Var = rj7Var.c;
                    if (qj7Var == null || (!(qj7Var instanceof mj7) && !(qj7Var instanceof pj7) && !(qj7Var instanceof nj7) && !(qj7Var instanceof lj7))) {
                        ug7Var.i = 1;
                        if (addVar.emit(obj, ug7Var) == vo6Var2) {
                            return vo6Var2;
                        }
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
