package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j9s extends yk6 {
    public String h;
    public /* synthetic */ Object i;
    public final /* synthetic */ RecordingDetailActivity j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9s(RecordingDetailActivity recordingDetailActivity, Continuation continuation) {
        super(continuation);
        this.j = recordingDetailActivity;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        int i = RecordingDetailActivity.B1;
        return this.j.R(null, this);
    }
}
