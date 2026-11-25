package defpackage;

import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gis extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ RecordingShareFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gis(RecordingShareFragment recordingShareFragment, Continuation continuation) {
        super(2, continuation);
        this.i = recordingShareFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new gis(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gis) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        RecordingShareFragment recordingShareFragment = this.i;
        k8r k8rVar = recordingShareFragment.j;
        if (k8rVar == null) {
            Intrinsics.l("privacyPreferenceWorker");
            throw null;
        }
        PrivacyPreferenceType.Recording recording = new PrivacyPreferenceType.Recording(((Number) recordingShareFragment.n.getValue()).longValue());
        this.h = true;
        Object objF = k8rVar.f(recording, this);
        return objF == vo6Var ? vo6Var : objF;
    }
}
