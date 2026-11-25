package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonAccentSmall;
import com.alltrails.denali.view.DenaliButtonPrimarySmall;
import com.google.android.gms.ads.admanager.AdManagerAdView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ho extends v4e implements y3e {
    public static final ho b = new ho(3, ejz.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/alltrails/trails/ui/databinding/TrailComponentAdContentBinding;", 0);

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.trail_component_ad_content, viewGroup, false);
        if (zBooleanValue) {
            viewGroup.addView(viewInflate);
        }
        int i = R.id.trail_detail_ad_label;
        if (((TextView) h7z.a(viewInflate, R.id.trail_detail_ad_label)) != null) {
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            i = R.id.trail_detail_ad_pro_button;
            DenaliButtonPrimarySmall denaliButtonPrimarySmall = (DenaliButtonPrimarySmall) h7z.a(viewInflate, R.id.trail_detail_ad_pro_button);
            if (denaliButtonPrimarySmall != null) {
                i = R.id.trail_detail_ad_pro_button_accent;
                DenaliButtonAccentSmall denaliButtonAccentSmall = (DenaliButtonAccentSmall) h7z.a(viewInflate, R.id.trail_detail_ad_pro_button_accent);
                if (denaliButtonAccentSmall != null) {
                    i = R.id.trail_detail_ad_view_holder;
                    FrameLayout frameLayout = (FrameLayout) h7z.a(viewInflate, R.id.trail_detail_ad_view_holder);
                    if (frameLayout != null) {
                        i = R.id.trail_details_ad_view;
                        AdManagerAdView adManagerAdView = (AdManagerAdView) h7z.a(viewInflate, R.id.trail_details_ad_view);
                        if (adManagerAdView != null) {
                            return new ejz(linearLayout, linearLayout, denaliButtonPrimarySmall, denaliButtonAccentSmall, frameLayout, adManagerAdView);
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }
}
