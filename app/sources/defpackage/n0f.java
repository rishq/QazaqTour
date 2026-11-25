package defpackage;

import android.widget.ImageView;
import android.widget.ProgressBar;
import com.bumptech.glide.load.engine.GlideException;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n0f implements k7t {
    public final /* synthetic */ String[] b;
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ String d;
    public final /* synthetic */ File e;
    public final /* synthetic */ ProgressBar f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ Function0 i;

    public n0f(String[] strArr, ImageView imageView, String str, File file, ProgressBar progressBar, Function0 function0, Function0 function1, Function0 function2) {
        this.b = strArr;
        this.c = imageView;
        this.d = str;
        this.e = file;
        this.f = progressBar;
        this.g = function0;
        this.h = function1;
        this.i = function2;
    }

    @Override // defpackage.k7t
    public final void b(Object obj) {
        Function0 function0 = this.i;
        if (function0 != null) {
            function0.invoke();
        }
        String str = this.d;
        if (str != null) {
            ImageView imageView = this.c;
            imageView.post(new m0f(imageView, str, this.h, (byte) 0));
        }
        ProgressBar progressBar = this.f;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        Function0 function1 = this.g;
        if (function1 != null) {
            function1.invoke();
        }
    }

    @Override // defpackage.k7t
    public final boolean f(GlideException glideException) {
        String[] strArr = this.b;
        int length = strArr.length;
        File file = this.e;
        ImageView imageView = this.c;
        Function0 function0 = this.h;
        if (length > 1) {
            imageView.post(new fr8(imageView, strArr, function0, file, (byte) 5));
            return true;
        }
        String str = this.d;
        if (str != null) {
            imageView.post(new m0f(imageView, str, function0, (byte) 1));
            return false;
        }
        if (file != null) {
            imageView.post(new h1(imageView, file, function0, (byte) 19));
            return false;
        }
        ProgressBar progressBar = this.f;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        Function0 function1 = this.g;
        if (function1 != null) {
            function1.invoke();
        }
        if (function0 == null) {
            return false;
        }
        function0.invoke();
        return false;
    }
}
