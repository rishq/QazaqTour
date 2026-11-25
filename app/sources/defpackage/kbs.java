package defpackage;

import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kbs extends lwx implements Function2 {
    public final /* synthetic */ RecordingDetailFragment h;
    public final /* synthetic */ MapIdentifier i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbs(RecordingDetailFragment recordingDetailFragment, MapIdentifier mapIdentifier, Continuation continuation) {
        super(2, continuation);
        this.h = recordingDetailFragment;
        this.i = mapIdentifier;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new kbs(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((kbs) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        RecordingDetailFragment recordingDetailFragment = this.h;
        da2 da2Var = recordingDetailFragment.w;
        if (da2Var == null) {
            Intrinsics.l("attemptDefaultLayerDownloadUseCase");
            throw null;
        }
        q qVarRequireActivity = recordingDetailFragment.requireActivity();
        qVarRequireActivity.getClass();
        y supportFragmentManager = recordingDetailFragment.requireActivity().getSupportFragmentManager();
        supportFragmentManager.getClass();
        da2Var.a(this.i, qVarRequireActivity, supportFragmentManager, recordingDetailFragment, new ymg(recordingDetailFragment, (byte) 16), UpsellTrigger.Feature.Paywall.RecordingDetailDownloadLayer, new au1((byte) 5), (320 & 128) != 0 ? new y92((byte) 1) : null);
        return Unit.a;
    }
}
