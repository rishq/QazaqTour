package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.tagcloud.TagCloud;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class km extends v4e implements y3e {
    public static final km b = new km(3, jjz.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/qazaqtour/trails/ui/databinding/TrailComponentTrailDetailsTagsBinding;", 0);

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.trail_component_trail_details_tags, viewGroup, false);
        if (zBooleanValue) {
            viewGroup.addView(viewInflate);
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        TagCloud tagCloud = (TagCloud) h7z.a(viewInflate, R.id.trail_details_activity_tags);
        if (tagCloud != null) {
            return new jjz(shimmerFrameLayout, shimmerFrameLayout, tagCloud);
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.trail_details_activity_tags)));
        return null;
    }
}
