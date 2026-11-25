package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class byf implements dj20 {
    public final FrameLayout a;
    public final ComposeView b;
    public final FragmentContainerView c;
    public final ComposeView d;
    public final ExtendedFloatingActionButton e;
    public final ComposeView f;
    public final ComposeView g;

    public byf(FrameLayout frameLayout, ComposeView composeView, FragmentContainerView fragmentContainerView, ComposeView composeView2, ExtendedFloatingActionButton extendedFloatingActionButton, ComposeView composeView3, ComposeView composeView4) {
        this.a = frameLayout;
        this.b = composeView;
        this.c = fragmentContainerView;
        this.d = composeView2;
        this.e = extendedFloatingActionButton;
        this.f = composeView3;
        this.g = composeView4;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
