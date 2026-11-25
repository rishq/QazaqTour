package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alltrails.denali.view.DenaliButtonElevatedMedium;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gjz implements dj20 {
    public final FrameLayout a;
    public final DenaliButtonElevatedMedium b;
    public final ShimmerFrameLayout c;
    public final ImageView d;

    public gjz(FrameLayout frameLayout, DenaliButtonElevatedMedium denaliButtonElevatedMedium, ShimmerFrameLayout shimmerFrameLayout, ImageView imageView) {
        this.a = frameLayout;
        this.b = denaliButtonElevatedMedium;
        this.c = shimmerFrameLayout;
        this.d = imageView;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
