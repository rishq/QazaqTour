package defpackage;

import androidx.media3.common.PlaybackException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o3j implements xhq {
    public final /* synthetic */ d74 b;
    public final /* synthetic */ q3j c;

    public o3j(d74 d74Var, q3j q3jVar) {
        this.b = d74Var;
        this.c = q3jVar;
    }

    @Override // defpackage.xhq
    public final void n() {
        y.e("EducationVideoPlayer", "Rendered first frame");
        ect ectVar = gct.c;
        this.b.resumeWith(Boolean.TRUE);
        this.c.g();
    }

    @Override // defpackage.xhq
    public final void w(PlaybackException playbackException) {
        playbackException.getClass();
        y.b("EducationVideoPlayer", "Player error", playbackException);
        ect ectVar = gct.c;
        this.b.resumeWith(Boolean.FALSE);
        this.c.g();
    }
}
