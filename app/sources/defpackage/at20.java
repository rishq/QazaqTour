package defpackage;

import com.alltrails.alltrails.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class at20 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at20(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                return new at20((WaypointListBottomSheetFragment) obj3, (br20) obj2, continuation, (byte) 0);
            case 1:
                return new at20((ycd) obj3, (AtomicReference) obj2, continuation, (byte) 1);
            default:
                return new at20((tg30) obj3, (bg30) obj2, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((at20) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                WaypointListBottomSheetFragment waypointListBottomSheetFragment = (WaypointListBottomSheetFragment) obj3;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    wku wkuVar = WaypointListBottomSheetFragment.u;
                    e6x e6xVar = ((gt20) waypointListBottomSheetFragment.s.getValue()).h;
                    ddz ddzVar = new ddz(obj2, (Object) waypointListBottomSheetFragment, (byte) 16);
                    this.i = true;
                    if (e6xVar.collect(ddzVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    rd10 rd10Var = new rd10((AtomicReference) obj2, (byte) 5);
                    this.i = true;
                    if (((ycd) obj3).collect(rd10Var, this) == vo6Var2) {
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
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                tg30 tg30Var = (tg30) obj3;
                this.i = true;
                d74 d74Var = new d74(1, ozg.b(this));
                d74Var.q();
                ge geVar = new ge(d74Var, tg30Var, (byte) 22);
                int i = tg30.y;
                if (!tg30Var.e.post(new w0v((bg30) obj2, geVar, (byte) 25))) {
                    dl30.i(tg30Var.u, "handler.post returned false for modal capture", "Main looper may be dead", null, null, 60);
                    ect ectVar = gct.c;
                    d74Var.resumeWith(y9a.b);
                }
                Object objO = d74Var.o();
                return objO == vo6Var3 ? vo6Var3 : objO;
        }
    }
}
