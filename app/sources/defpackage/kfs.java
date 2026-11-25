package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kfs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingEditActivity c;

    public /* synthetic */ kfs(RecordingEditActivity recordingEditActivity, byte b) {
        this.b = b;
        this.c = recordingEditActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Continuation continuation = null;
        RecordingEditActivity recordingEditActivity = this.c;
        switch (b) {
            case 0:
                int i = RecordingEditActivity.A;
                x93 x93Var = recordingEditActivity.y;
                Boolean bool = Boolean.TRUE;
                x93Var.g(bool);
                recordingEditActivity.x.g(bool);
                ln1.f0(vbh.B(recordingEditActivity.getLifecycle()), null, null, new bio((Object) recordingEditActivity, continuation, (byte) 23), 3);
                return Unit.a;
            case 1:
                int i2 = RecordingEditActivity.A;
                x93 x93Var2 = recordingEditActivity.y;
                Boolean bool2 = Boolean.TRUE;
                x93Var2.g(bool2);
                recordingEditActivity.x.g(bool2);
                return Unit.a;
            case 2:
                int i3 = RecordingEditActivity.A;
                Serializable serializableExtra = recordingEditActivity.getIntent().getSerializableExtra("this is the recording id key");
                serializableExtra.getClass();
                return (tcs) serializableExtra;
            default:
                el20 el20Var = recordingEditActivity.r;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
