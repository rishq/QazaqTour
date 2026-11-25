package defpackage;

import com.alltrails.alltrails.ui.trail.recordings.TrailDetailsRecordingListFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class izz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ TrailDetailsRecordingListFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ izz(TrailDetailsRecordingListFragment trailDetailsRecordingListFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = trailDetailsRecordingListFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.j;
        switch (b) {
            case 0:
                return new izz(trailDetailsRecordingListFragment, continuation, (byte) 0);
            default:
                return new izz(trailDetailsRecordingListFragment, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((izz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    dbu dbuVar = TrailDetailsRecordingListFragment.H;
                    if (trailDetailsRecordingListFragment.c0(this) == vo6Var) {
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
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ti00 ti00Var = trailDetailsRecordingListFragment.g;
                    if (ti00Var == null) {
                        Intrinsics.l("trailReader");
                        throw null;
                    }
                    yh00 yh00Var = new yh00(trailDetailsRecordingListFragment.a0(), null, null, null, 30);
                    this.i = true;
                    obj = ti00Var.b(yh00Var, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return aij.O((xkz) obj);
        }
    }
}
