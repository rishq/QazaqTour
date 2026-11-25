package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m9s extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ RecordingDetailActivity i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9s(RecordingDetailActivity recordingDetailActivity, yk6 yk6Var) {
        super(yk6Var);
        this.i = recordingDetailActivity;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        int i = RecordingDetailActivity.B1;
        return this.i.U(null, null, this);
    }
}
