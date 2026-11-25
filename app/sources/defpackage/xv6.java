package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.video.upload.android.worker.CreateVideoUploadWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xv6 extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ CreateVideoUploadWorker i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv6(CreateVideoUploadWorker createVideoUploadWorker, yk6 yk6Var) {
        super(yk6Var);
        this.i = createVideoUploadWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        return this.i.c(null, null, this);
    }
}
