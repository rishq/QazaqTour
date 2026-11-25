package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.video.upload.android.worker.VideoUploadWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xi20 extends yk6 {
    public wi20 h;
    public hh20 i;
    public /* synthetic */ Object j;
    public final /* synthetic */ VideoUploadWorker k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi20(VideoUploadWorker videoUploadWorker, yk6 yk6Var) {
        super(yk6Var);
        this.k = videoUploadWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.b(null, null, this);
    }
}
