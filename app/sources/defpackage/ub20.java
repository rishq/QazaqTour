package defpackage;

import android.app.Application;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ub20 {
    public final Application a;

    public ub20(Application application) {
        this.a = application;
    }

    public final boolean a(File file) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            Application application = this.a;
            Uri uriFromFile = Uri.fromFile(file);
            uriFromFile.getClass();
            mediaMetadataRetriever.setDataSource(application, uriFromFile);
            fctVar = Boolean.valueOf(Intrinsics.f(mediaMetadataRetriever.extractMetadata(17), "yes"));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Object obj = Boolean.FALSE;
        if (fctVar instanceof fct) {
            fctVar = obj;
        }
        return ((Boolean) fctVar).booleanValue();
    }
}
