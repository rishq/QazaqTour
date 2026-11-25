package defpackage;

import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rbs implements add {
    public final /* synthetic */ RecordingDetailFragment b;

    public rbs(RecordingDetailFragment recordingDetailFragment) {
        this.b = recordingDetailFragment;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).getClass();
        cv5 cv5Var = RecordingDetailFragment.P;
        RecordingDetailFragment recordingDetailFragment = this.b;
        recordingDetailFragment.e0().w.b(false);
        baw bawVar = recordingDetailFragment.A;
        if (bawVar == null) {
            Intrinsics.l("showUpsellUseCase");
            throw null;
        }
        q qVarRequireActivity = recordingDetailFragment.requireActivity();
        qVarRequireActivity.getClass();
        ((car) bawVar).c(qVarRequireActivity, new UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta(3, null), null);
        return Unit.a;
    }
}
