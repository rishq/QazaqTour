package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ihm {
    public final ofy a;

    public ihm(ofy ofyVar, byte b) {
        ofyVar.getClass();
        switch (b) {
            case 1:
                this.a = ofyVar;
                break;
            case 2:
                this.a = ofyVar;
                break;
            default:
                this.a = ofyVar;
                break;
        }
    }

    public Uri a() {
        Uri contentUri;
        if (Build.VERSION.SDK_INT < 29) {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            uri.getClass();
            return uri;
        }
        try {
            contentUri = MediaStore.Images.Media.getContentUri("external_primary");
        } catch (IllegalArgumentException e) {
            tfj.h(this.a.a(), "GetPhotosTakenOnRecordingUseCase--MediaStore", "Failed to get external primary volume URI, falling back to external volume", e, null, null, 24);
            contentUri = MediaStore.Images.Media.getContentUri("external");
        }
        contentUri.getClass();
        return contentUri;
    }

    public void b(Context context, un8 un8Var, m7t m7tVar, c6x c6xVar) {
        m7tVar.getClass();
        c6xVar.getClass();
        tkc tkcVar = new tkc(context, c6xVar);
        k7i k7iVar = k7i.RESUMED;
        ln1.f0(szr.x((l8i) un8Var.c), null, null, new wxo(un8Var, k7iVar, (ycd) tkcVar.b, (Continuation) null, (Object) this, (Object) m7tVar, (byte) 3), 3);
    }
}
