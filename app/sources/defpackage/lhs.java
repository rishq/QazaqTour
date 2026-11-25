package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lhs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingSaveFlowFragment c;

    public /* synthetic */ lhs(RecordingSaveFlowFragment recordingSaveFlowFragment, byte b) {
        this.b = b;
        this.c = recordingSaveFlowFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        RecordingSaveFlowFragment recordingSaveFlowFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = recordingSaveFlowFragment.requireActivity().getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 1:
                ll20 viewModelStore2 = recordingSaveFlowFragment.requireActivity().getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
            case 2:
                ll20 viewModelStore3 = recordingSaveFlowFragment.requireActivity().getViewModelStore();
                viewModelStore3.getClass();
                return viewModelStore3;
            default:
                ll20 viewModelStore4 = recordingSaveFlowFragment.requireActivity().getViewModelStore();
                viewModelStore4.getClass();
                return viewModelStore4;
        }
    }
}
