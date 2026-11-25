package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jzd implements dj20 {
    public final FrameLayout a;
    public final ComposeView b;
    public final View c;

    public jzd(FrameLayout frameLayout, ComposeView composeView, View view) {
        this.a = frameLayout;
        this.b = composeView;
        this.c = view;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
