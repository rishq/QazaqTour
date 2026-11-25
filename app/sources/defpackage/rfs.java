package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rfs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingEditFragment c;

    public /* synthetic */ rfs(RecordingEditFragment recordingEditFragment, byte b) {
        this.b = b;
        this.c = recordingEditFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        RecordingEditFragment recordingEditFragment = this.c;
        switch (b) {
            case 0:
                el20 el20Var = recordingEditFragment.h;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                p9q.H(recordingEditFragment, true);
                return Unit.a;
        }
    }
}
