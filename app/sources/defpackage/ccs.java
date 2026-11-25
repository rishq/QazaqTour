package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ccs extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ RecordingDetailFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ccs(RecordingDetailFragment recordingDetailFragment, byte b) {
        super(0);
        this.h = b;
        this.i = recordingDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        RecordingDetailFragment recordingDetailFragment = this.i;
        switch (b) {
            case 0:
                return recordingDetailFragment.requireActivity().getViewModelStore();
            case 1:
                return recordingDetailFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return recordingDetailFragment.requireActivity().getViewModelStore();
            case 3:
                return recordingDetailFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 4:
                return recordingDetailFragment.requireActivity().getViewModelStore();
            case 5:
                return recordingDetailFragment.requireActivity().getDefaultViewModelCreationExtras();
            default:
                return recordingDetailFragment;
        }
    }
}
