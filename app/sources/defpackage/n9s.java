package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n9s implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingDetailActivity c;

    public /* synthetic */ n9s(RecordingDetailActivity recordingDetailActivity, byte b) {
        this.b = b;
        this.c = recordingDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        RecordingDetailActivity recordingDetailActivity = this.c;
        switch (b) {
            case 0:
                return recordingDetailActivity.getViewModelStore();
            case 1:
                return recordingDetailActivity.getDefaultViewModelCreationExtras();
            case 2:
                return recordingDetailActivity.getViewModelStore();
            case 3:
                return recordingDetailActivity.getDefaultViewModelCreationExtras();
            case 4:
                return recordingDetailActivity.getViewModelStore();
            case 5:
                return recordingDetailActivity.getDefaultViewModelCreationExtras();
            case 6:
                return recordingDetailActivity.getViewModelStore();
            case 7:
                return recordingDetailActivity.getDefaultViewModelCreationExtras();
            case 8:
                return recordingDetailActivity.getViewModelStore();
            case 9:
                return recordingDetailActivity.getDefaultViewModelCreationExtras();
            case 10:
                return recordingDetailActivity.getViewModelStore();
            default:
                return recordingDetailActivity.getDefaultViewModelCreationExtras();
        }
    }
}
