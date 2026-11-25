package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lfs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingEditActivity c;

    public /* synthetic */ lfs(RecordingEditActivity recordingEditActivity, byte b) {
        this.b = b;
        this.c = recordingEditActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        RecordingEditActivity recordingEditActivity = this.c;
        switch (b) {
            case 0:
                return recordingEditActivity.getViewModelStore();
            default:
                return recordingEditActivity.getDefaultViewModelCreationExtras();
        }
    }
}
