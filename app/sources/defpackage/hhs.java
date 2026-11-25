package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.reviewedit.RecordingReviewEditBottomSheet;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hhs extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ RecordingReviewEditBottomSheet i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hhs(RecordingReviewEditBottomSheet recordingReviewEditBottomSheet, byte b) {
        super(0);
        this.h = b;
        this.i = recordingReviewEditBottomSheet;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = this.i;
        switch (b) {
            case 0:
                return recordingReviewEditBottomSheet.requireActivity().getViewModelStore();
            case 1:
                return recordingReviewEditBottomSheet.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return recordingReviewEditBottomSheet.requireActivity().getViewModelStore();
            case 3:
                return recordingReviewEditBottomSheet.requireActivity().getDefaultViewModelCreationExtras();
            default:
                return recordingReviewEditBottomSheet;
        }
    }
}
