package defpackage;

import androidx.camera.core.ImageCaptureException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bqh extends bbg {
    public final /* synthetic */ bgu a;

    public bqh(bgu bguVar) {
        this.a = bguVar;
    }

    @Override // defpackage.bbg
    public final void c(icg icgVar) {
        icgVar.getClass();
        int iA = icgVar.S0().a();
        ect ectVar = gct.c;
        this.a.resumeWith(new Pair(icgVar, Integer.valueOf(iA)));
    }

    @Override // defpackage.bbg
    public final void d(ImageCaptureException imageCaptureException) {
        ect ectVar = gct.c;
        this.a.resumeWith(new fct(imageCaptureException));
    }
}
