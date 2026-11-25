package defpackage;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fbg extends bbg {
    public final /* synthetic */ els a;
    public final /* synthetic */ d74 b;

    public fbg(els elsVar, d74 d74Var) {
        this.a = elsVar;
        this.b = d74Var;
    }

    @Override // defpackage.bbg
    public final void c(icg icgVar) {
        icgVar.getClass();
        Object obj = this.a.b;
        if (obj == null) {
            Intrinsics.l("delegatingCallback");
            throw null;
        }
        ((au8) obj).a.set(null);
        ect ectVar = gct.c;
        this.b.resumeWith(icgVar);
    }

    @Override // defpackage.bbg
    public final void d(ImageCaptureException imageCaptureException) {
        Object obj = this.a.b;
        if (obj == null) {
            Intrinsics.l("delegatingCallback");
            throw null;
        }
        ((au8) obj).a.set(null);
        ect ectVar = gct.c;
        this.b.resumeWith(new fct(imageCaptureException));
    }

    @Override // defpackage.bbg
    public final void e(Bitmap bitmap) {
        bitmap.getClass();
    }

    @Override // defpackage.bbg
    public final void a() {
    }

    @Override // defpackage.bbg
    public final void b() {
    }
}
