package defpackage;

import android.view.View;
import com.qazaqtour.tagcloud.TagCloud;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jjz implements dj20 {
    public final ShimmerFrameLayout a;
    public final ShimmerFrameLayout b;
    public final TagCloud c;

    public jjz(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, TagCloud tagCloud) {
        this.a = shimmerFrameLayout;
        this.b = shimmerFrameLayout2;
        this.c = tagCloud;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
