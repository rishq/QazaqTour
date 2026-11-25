package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class khs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingSaveFlowFragment c;

    public /* synthetic */ khs(RecordingSaveFlowFragment recordingSaveFlowFragment, byte b) {
        this.b = b;
        this.c = recordingSaveFlowFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        RecordingSaveFlowFragment recordingSaveFlowFragment = this.c;
        switch (b) {
            case 0:
                Bundle arguments = recordingSaveFlowFragment.getArguments();
                if (arguments != null) {
                    return Long.valueOf(arguments.getLong("BUNDLE_KEY_RECORDING_LOCAL_ID"));
                }
                return null;
            case 1:
                Bundle arguments2 = recordingSaveFlowFragment.getArguments();
                if (arguments2 != null) {
                    qr0 qr0Var = qr0.values()[arguments2.getInt("BUNDLE_KEY_REVIEW_SOURCE", qr0.values()[0].ordinal())];
                    if (qr0Var != null) {
                        return qr0Var;
                    }
                }
                k530.f("reviewSource is required");
                return null;
            case 2:
                el20 el20Var = recordingSaveFlowFragment.t;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                el20 el20Var2 = recordingSaveFlowFragment.t;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                net netVarC0 = recordingSaveFlowFragment.c0();
                Long lE0 = recordingSaveFlowFragment.e0();
                netVarC0.c.getClass();
                ucs.a("flow");
                netVarC0.d.b(new dit(null, lE0));
                p9q.H(recordingSaveFlowFragment, true);
                return Unit.a;
        }
    }
}
