package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonElevatedMedium;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uck extends v4e implements y3e {
    public static final uck b = new uck(3, gjz.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/alltrails/trails/ui/databinding/TrailComponentMapThumbnailBinding;", 0);

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.trail_component_map_thumbnail, viewGroup, false);
        if (zBooleanValue) {
            viewGroup.addView(viewInflate);
        }
        int i = R.id.expandIcon;
        DenaliButtonElevatedMedium denaliButtonElevatedMedium = (DenaliButtonElevatedMedium) h7z.a(viewInflate, R.id.expandIcon);
        if (denaliButtonElevatedMedium != null) {
            i = R.id.mapShimmer;
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) h7z.a(viewInflate, R.id.mapShimmer);
            if (shimmerFrameLayout != null) {
                i = R.id.mapThumbnailLayout;
                if (((CardView) h7z.a(viewInflate, R.id.mapThumbnailLayout)) != null) {
                    i = R.id.thumbnailImage;
                    ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.thumbnailImage);
                    if (imageView != null) {
                        return new gjz((FrameLayout) viewInflate, denaliButtonElevatedMedium, shimmerFrameLayout, imageView);
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }
}
