package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.video.upload.android.worker.VideoUploadWorker;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zi20 extends yk6 {
    public wi20 h;
    public hh20 i;
    public CancellationException j;
    public /* synthetic */ Object k;
    public final /* synthetic */ VideoUploadWorker l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi20(VideoUploadWorker videoUploadWorker, yk6 yk6Var) {
        super(yk6Var);
        this.l = videoUploadWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.e(null, null, this);
    }
}
