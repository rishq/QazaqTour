package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.bannertoolbar.BannerToolbar;
import com.alltrails.bannertoolbar.BannerToolbarItemCard;
import com.alltrails.denali.view.DenaliButtonDefaultMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p03 implements dj20 {
    public final /* synthetic */ byte a = 3;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final View f;
    public final View g;

    public p03(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.b = constraintLayout;
        this.d = imageView;
        this.e = imageView2;
        this.c = textView;
        this.f = textView2;
        this.g = textView3;
    }

    public static p03 a(LayoutInflater layoutInflater, BannerToolbar bannerToolbar) {
        View viewInflate = layoutInflater.inflate(R.layout.banner_toolbar, (ViewGroup) bannerToolbar, false);
        bannerToolbar.addView(viewInflate);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i = R.id.navigationIcon;
        BannerToolbarItemCard bannerToolbarItemCard = (BannerToolbarItemCard) h7z.a(viewInflate, R.id.navigationIcon);
        if (bannerToolbarItemCard != null) {
            i = R.id.overflowIcon;
            BannerToolbarItemCard bannerToolbarItemCard2 = (BannerToolbarItemCard) h7z.a(viewInflate, R.id.overflowIcon);
            if (bannerToolbarItemCard2 != null) {
                i = R.id.primaryActionIcon;
                BannerToolbarItemCard bannerToolbarItemCard3 = (BannerToolbarItemCard) h7z.a(viewInflate, R.id.primaryActionIcon);
                if (bannerToolbarItemCard3 != null) {
                    i = R.id.secondaryActionIcon;
                    BannerToolbarItemCard bannerToolbarItemCard4 = (BannerToolbarItemCard) h7z.a(viewInflate, R.id.secondaryActionIcon);
                    if (bannerToolbarItemCard4 != null) {
                        i = R.id.title;
                        TextView textView = (TextView) h7z.a(viewInflate, R.id.title);
                        if (textView != null) {
                            return new p03(constraintLayout, bannerToolbarItemCard, bannerToolbarItemCard2, bannerToolbarItemCard3, bannerToolbarItemCard4, textView);
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                return (ConstraintLayout) viewGroup;
            case 1:
                return (ConstraintLayout) viewGroup;
            case 2:
                return (ConstraintLayout) viewGroup;
            case 3:
                return (FrameLayout) viewGroup;
            default:
                return (ConstraintLayout) viewGroup;
        }
    }

    public p03(ConstraintLayout constraintLayout, BannerToolbarItemCard bannerToolbarItemCard, BannerToolbarItemCard bannerToolbarItemCard2, BannerToolbarItemCard bannerToolbarItemCard3, BannerToolbarItemCard bannerToolbarItemCard4, TextView textView) {
        this.b = constraintLayout;
        this.d = bannerToolbarItemCard;
        this.e = bannerToolbarItemCard2;
        this.f = bannerToolbarItemCard3;
        this.g = bannerToolbarItemCard4;
        this.c = textView;
    }

    public p03(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.b = constraintLayout;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
        this.f = textView4;
        this.g = textView5;
    }

    public p03(ConstraintLayout constraintLayout, View view, AppCompatTextView appCompatTextView, DenaliButtonDefaultMedium denaliButtonDefaultMedium, ProgressBar progressBar, RecyclerView recyclerView, AppCompatSpinner appCompatSpinner) {
        this.b = constraintLayout;
        this.d = view;
        this.e = denaliButtonDefaultMedium;
        this.f = progressBar;
        this.g = recyclerView;
        this.c = appCompatSpinner;
    }

    public p03(FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2, FrameLayout frameLayout2, RecyclerView recyclerView) {
        this.b = frameLayout;
        this.d = imageView;
        this.c = textView;
        this.e = textView2;
        this.f = frameLayout2;
        this.g = recyclerView;
    }
}
