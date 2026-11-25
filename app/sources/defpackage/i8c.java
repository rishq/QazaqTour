package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i8c implements wb {
    public final /* synthetic */ byte b;

    public /* synthetic */ i8c(byte b) {
        this.b = b;
    }

    @Override // defpackage.wb
    public final void run() {
        switch (this.b) {
            case 0:
                y.a("FacebookConnectionViewModel", "upload facebook token complete");
                break;
            case 1:
                break;
            case 2:
                int i = RecordingDetailActivity.B1;
                y.a("RecordingDetailActivity", "completed map photo creation");
                break;
            case 3:
                int i2 = RecordingDetailActivity.B1;
                y.a("RecordingDetailActivity", "completed save map");
                break;
            default:
                int i3 = RecordingEditActivity.A;
                y.a("RecordingDetailActivity", "completed map photo creation");
                break;
        }
    }

    private final void a() {
    }
}
