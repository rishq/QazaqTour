package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mhs extends r5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ RecordingSaveFlowFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mhs(RecordingSaveFlowFragment recordingSaveFlowFragment, RecordingSaveFlowFragment recordingSaveFlowFragment2, byte b) {
        super(recordingSaveFlowFragment, null);
        this.d = b;
        this.e = recordingSaveFlowFragment2;
    }

    @Override // defpackage.r5
    public final bl20 e(String str, Class cls, spu spuVar) {
        byte b = this.d;
        RecordingSaveFlowFragment recordingSaveFlowFragment = this.e;
        switch (b) {
            case 0:
                z18 z18Var = recordingSaveFlowFragment.w;
                if (z18Var != null) {
                    return z18Var.a(recordingSaveFlowFragment.e0());
                }
                Intrinsics.l("reviewRatingViewModelFactory");
                throw null;
            case 1:
                t18 t18Var = recordingSaveFlowFragment.y;
                if (t18Var != null) {
                    return t18Var.a(recordingSaveFlowFragment.e0());
                }
                Intrinsics.l("reviewCommentViewModelFactory");
                throw null;
            case 2:
                u18 u18Var = recordingSaveFlowFragment.A;
                if (u18Var != null) {
                    return u18Var.a(recordingSaveFlowFragment.e0());
                }
                Intrinsics.l("recordingSaveFlowViewModelFactory");
                throw null;
            default:
                Bundle arguments = recordingSaveFlowFragment.getArguments();
                Serializable serializable = arguments != null ? arguments.getSerializable("BUNDLE_KEY_REVIEW_FLOW_TYPE") : null;
                serializable.getClass();
                mjt mjtVar = (mjt) serializable;
                a28 a28Var = recordingSaveFlowFragment.C;
                if (a28Var != null) {
                    return new shu((hz0) a28Var.a.b.T2.get(), recordingSaveFlowFragment.e0(), mjtVar);
                }
                Intrinsics.l("saveFlowViewModelFactory");
                throw null;
        }
    }
}
