package defpackage;

import android.content.Intent;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditActivity;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jfs implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingEditActivity c;

    public /* synthetic */ jfs(RecordingEditActivity recordingEditActivity, byte b) {
        this.b = b;
        this.c = recordingEditActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        RecordingEditActivity recordingEditActivity = this.c;
        switch (b) {
            case 0:
                int i = RecordingEditActivity.A;
                ((Boolean) obj).getClass();
                tcs tcsVar = (tcs) recordingEditActivity.v.getValue();
                sfk sfkVar = recordingEditActivity.q;
                if (sfkVar != null) {
                    return szi.F(tcsVar, sfkVar);
                }
                Intrinsics.l("mapWorker");
                throw null;
            case 1:
                int i2 = RecordingEditActivity.A;
                y.a("RecordingDetailActivity", "processed map photo creation " + ((Integer) obj));
                x93 x93Var = recordingEditActivity.y;
                Boolean bool = Boolean.TRUE;
                x93Var.g(bool);
                recordingEditActivity.x.g(bool);
                return Unit.a;
            case 2:
                c4o c4oVar = (c4o) obj;
                int i3 = RecordingEditActivity.A;
                c4oVar.getClass();
                Serializable serializable = ((Boolean) recordingEditActivity.y.d()).booleanValue() ? ags.b : zfs.b;
                Intent intent = new Intent();
                intent.putExtra("RECORDING_EDIT_RESULT_KEY", serializable);
                recordingEditActivity.setResult(-1, intent);
                q6c.a(c4oVar, recordingEditActivity.getOnBackPressedDispatcher());
                return Unit.a;
            case 3:
                a8k a8kVar = (a8k) obj;
                int i4 = RecordingEditActivity.A;
                a8kVar.getClass();
                t8k t8kVar = recordingEditActivity.s;
                if (t8kVar != null) {
                    return t8kVar.a0(a8kVar.getLocalId());
                }
                Intrinsics.l("mapPhotoWorker");
                throw null;
            case 4:
                b40 b40Var = (b40) obj;
                int i5 = RecordingEditActivity.A;
                y.a("RecordingEditActivity", "map emitting with local id " + b40Var.getLocalId());
                recordingEditActivity.w.g(b40Var);
                return Unit.a;
            case 5:
                recordingEditActivity.w.g((b40) obj);
                return Unit.a;
            default:
                b40 b40Var2 = (b40) obj;
                int i6 = RecordingEditActivity.A;
                b40Var2.getClass();
                recordingEditActivity.w.g(b40Var2);
                ((mgs) recordingEditActivity.z.getValue()).B6(b40Var2.getLocalId(), Long.valueOf(b40Var2.getRemoteId()), false);
                return Unit.a;
        }
    }
}
