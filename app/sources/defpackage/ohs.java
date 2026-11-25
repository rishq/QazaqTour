package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ohs extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ RecordingSaveFlowFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ohs(RecordingSaveFlowFragment recordingSaveFlowFragment, byte b) {
        super(0);
        this.h = b;
        this.i = recordingSaveFlowFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        RecordingSaveFlowFragment recordingSaveFlowFragment = this.i;
        switch (b) {
            case 0:
                return recordingSaveFlowFragment.requireActivity().getViewModelStore();
            case 1:
                return recordingSaveFlowFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return recordingSaveFlowFragment.requireActivity().getViewModelStore();
            default:
                return recordingSaveFlowFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
