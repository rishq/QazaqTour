package defpackage;

import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ryr implements dj20 {
    public final ShimmerFrameLayout a;
    public final View b;
    public final View c;
    public final View d;

    public ryr(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3) {
        this.a = shimmerFrameLayout;
        this.b = view;
        this.c = view2;
        this.d = view3;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
