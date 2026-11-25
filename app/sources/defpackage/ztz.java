package defpackage;

import android.content.Context;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ztz implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailDetailsFragment c;

    public /* synthetic */ ztz(TrailDetailsFragment trailDetailsFragment, byte b) {
        this.b = b;
        this.c = trailDetailsFragment;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        TrailDetailsFragment trailDetailsFragment = this.c;
        switch (b) {
            case 0:
                zjz zjzVar = (zjz) obj;
                if (zjzVar instanceof xjz) {
                    qlo qloVar = ((xjz) zjzVar).a;
                    mm0 mm0Var = mm0.TrailDetails;
                    wtz wtzVar = TrailDetailsFragment.A2;
                    trailDetailsFragment.U0(null, qloVar, null, mm0Var);
                }
                return Unit.a;
            default:
                yr6 yr6Var = (yr6) obj;
                if (yr6Var instanceof wr6) {
                    if (trailDetailsFragment.I == null) {
                        Intrinsics.l("navigateToHikeTogetherEventUseCase");
                        throw null;
                    }
                    Context contextRequireContext = trailDetailsFragment.requireContext();
                    contextRequireContext.getClass();
                    String str = ((wr6) yr6Var).a;
                    ae0 ae0Var = ae0.TrailDetails;
                    str.getClass();
                    ae0Var.getClass();
                    int i = HikeTogetherEventActivity.t;
                    contextRequireContext.startActivity(us5.f(contextRequireContext, str, ae0Var, 16).addFlags(131072));
                }
                return Unit.a;
        }
    }
}
