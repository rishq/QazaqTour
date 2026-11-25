package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonPrimarySmall;
import com.google.android.gms.ads.admanager.AdManagerAdView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hi implements dj20 {
    public final /* synthetic */ byte a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final View f;

    public /* synthetic */ hi(ViewGroup viewGroup, View view, View view2, View view3, View view4, byte b) {
        this.a = b;
        this.b = viewGroup;
        this.c = view;
        this.d = view2;
        this.e = view3;
        this.f = view4;
    }

    public static hi b(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_interstitial_ad, (ViewGroup) null, false);
        int i = R.id.ad_view;
        AdManagerAdView adManagerAdView = (AdManagerAdView) h7z.a(viewInflate, R.id.ad_view);
        if (adManagerAdView != null) {
            i = R.id.ad_view_holder;
            FrameLayout frameLayout = (FrameLayout) h7z.a(viewInflate, R.id.ad_view_holder);
            if (frameLayout != null) {
                i = R.id.close_button;
                ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.close_button);
                if (imageView != null) {
                    i = R.id.plus_button;
                    DenaliButtonPrimarySmall denaliButtonPrimarySmall = (DenaliButtonPrimarySmall) h7z.a(viewInflate, R.id.plus_button);
                    if (denaliButtonPrimarySmall != null) {
                        i = R.id.trail_detail_ad_label;
                        if (((TextView) h7z.a(viewInflate, R.id.trail_detail_ad_label)) != null) {
                            return new hi((ViewGroup) viewInflate, (View) adManagerAdView, (View) frameLayout, (View) imageView, (View) denaliButtonPrimarySmall, (byte) 0);
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static hi c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.search_suggestion_list_item, viewGroup, false);
        int i = R.id.suggestion_container;
        LinearLayout linearLayout = (LinearLayout) h7z.a(viewInflate, R.id.suggestion_container);
        if (linearLayout != null) {
            i = R.id.suggestion_icon;
            ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.suggestion_icon);
            if (imageView != null) {
                i = R.id.suggestion_text;
                TextView textView = (TextView) h7z.a(viewInflate, R.id.suggestion_text);
                if (textView != null) {
                    i = R.id.suggestion_text2;
                    TextView textView2 = (TextView) h7z.a(viewInflate, R.id.suggestion_text2);
                    if (textView2 != null) {
                        return new hi((ConstraintLayout) viewInflate, (View) linearLayout, imageView, (View) textView, (View) textView2, (byte) 3);
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public ConstraintLayout a() {
        return (ConstraintLayout) this.b;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        switch (this.a) {
            case 0:
                return (ConstraintLayout) this.b;
            case 1:
                return (LinearLayout) this.b;
            case 2:
                return (ConstraintLayout) this.b;
            case 3:
                return (ConstraintLayout) this.b;
            default:
                return (ConstraintLayout) this.b;
        }
    }

    public /* synthetic */ hi(ConstraintLayout constraintLayout, View view, ImageView imageView, View view2, View view3, byte b) {
        this.a = b;
        this.b = constraintLayout;
        this.c = view;
        this.e = imageView;
        this.d = view2;
        this.f = view3;
    }
}
