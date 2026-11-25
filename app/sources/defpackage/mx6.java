package defpackage;

import com.alltrails.crop.recording.ui.CropRecordingActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mx6 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ CropRecordingActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mx6(CropRecordingActivity cropRecordingActivity, byte b) {
        super(0);
        this.h = b;
        this.i = cropRecordingActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        CropRecordingActivity cropRecordingActivity = this.i;
        switch (b) {
            case 0:
                return cropRecordingActivity.getViewModelStore();
            default:
                return cropRecordingActivity.getDefaultViewModelCreationExtras();
        }
    }
}
