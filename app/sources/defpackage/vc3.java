package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.canhub.cropper.CropImageView;
import java.lang.ref.WeakReference;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vc3 implements to6 {
    public final Context b;
    public final Uri c;
    public final int d;
    public final int e;
    public final WeakReference f;
    public u7h g;

    public vc3(Context context, CropImageView cropImageView, Uri uri) {
        context.getClass();
        this.b = context;
        this.c = uri;
        this.f = new WeakReference(cropImageView);
        this.g = cn3.h();
        DisplayMetrics displayMetrics = cropImageView.getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        double d = f > 1.0f ? 1.0d / ((double) f) : 1.0d;
        this.d = (int) (((double) displayMetrics.widthPixels) * d);
        this.e = (int) (((double) displayMetrics.heightPixels) * d);
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        pi9 pi9Var = pi9.a;
        return boj.a.plus(this.g);
    }
}
