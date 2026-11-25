package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jj20 {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = jk20.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }
}
