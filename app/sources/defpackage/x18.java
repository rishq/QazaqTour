package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x18 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final w18 c;

    public /* synthetic */ x18(p28 p28Var, w18 w18Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = w18Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        w18 w18Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new xe7(p28Var, w18Var, new fv5(), (RecordingDetailFragment) obj);
            case 1:
                return new lng(p28Var, w18Var);
            case 2:
                return new ftg(p28Var, w18Var, new pw5(), (RecordingSaveFlowFragment) obj);
            default:
                return new gw7(p28Var, w18Var);
        }
    }
}
