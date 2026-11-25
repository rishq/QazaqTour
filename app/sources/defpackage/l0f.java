package defpackage;

import android.widget.ImageView;
import android.widget.ProgressBar;
import com.bumptech.glide.load.engine.GlideException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l0f implements k7t {
    public final /* synthetic */ String b;
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ ProgressBar e;
    public final /* synthetic */ Function0 f;

    public l0f(String str, ImageView imageView, Function0 function0, ProgressBar progressBar, Function0 function1) {
        this.b = str;
        this.c = imageView;
        this.d = function0;
        this.e = progressBar;
        this.f = function1;
    }

    @Override // defpackage.k7t
    public final void b(Object obj) {
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        Function0 function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // defpackage.k7t
    public final boolean f(GlideException glideException) {
        Function0 function0 = this.d;
        ProgressBar progressBar = this.e;
        String str = this.b;
        if (str != null) {
            ImageView imageView = this.c;
            imageView.post(new fr8(imageView, str, progressBar, function0, (byte) 4));
            return true;
        }
        if (function0 != null) {
            function0.invoke();
        }
        if (progressBar == null) {
            return false;
        }
        progressBar.setVisibility(8);
        return false;
    }
}
