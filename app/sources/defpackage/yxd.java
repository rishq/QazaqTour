package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yxd implements dj20 {
    public final /* synthetic */ byte a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final Object e;

    public /* synthetic */ yxd(ViewGroup viewGroup, View view, View view2, Object obj, byte b) {
        this.a = b;
        this.b = viewGroup;
        this.c = view;
        this.d = view2;
        this.e = obj;
    }

    public static yxd a(View view) {
        int i = R.id.divider;
        View viewA = h7z.a(view, R.id.divider);
        if (viewA != null) {
            i = R.id.textTitle;
            TextView textView = (TextView) h7z.a(view, R.id.textTitle);
            if (textView != null) {
                i = R.id.toolbarLayout;
                View viewA2 = h7z.a(view, R.id.toolbarLayout);
                if (viewA2 != null) {
                    Toolbar toolbar = (Toolbar) viewA2;
                    return new yxd((ConstraintLayout) view, viewA, textView, new ei(toolbar, toolbar, (byte) 7), (byte) 1);
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static yxd b(View view) {
        int i = R.id.numberOfStarsShimmer;
        View viewA = h7z.a(view, R.id.numberOfStarsShimmer);
        if (viewA != null) {
            i = R.id.ratingProgress;
            View viewA2 = h7z.a(view, R.id.ratingProgress);
            if (viewA2 != null) {
                i = R.id.starShimmer;
                View viewA3 = h7z.a(view, R.id.starShimmer);
                if (viewA3 != null) {
                    return new yxd((ShimmerFrameLayout) view, viewA, viewA2, viewA3, (byte) 2);
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static yxd d(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_photo_edit, viewGroup, false);
        int i = R.id.photoSaveButton;
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) h7z.a(viewInflate, R.id.photoSaveButton);
        if (denaliButtonPrimaryMedium != null) {
            i = R.id.trail_photo;
            ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.trail_photo);
            if (imageView != null) {
                i = R.id.trail_photo_caption;
                TextInputEditText textInputEditText = (TextInputEditText) h7z.a(viewInflate, R.id.trail_photo_caption);
                if (textInputEditText != null) {
                    i = R.id.trail_photo_container;
                    if (((CardView) h7z.a(viewInflate, R.id.trail_photo_container)) != null) {
                        return new yxd((ScrollView) viewInflate, denaliButtonPrimaryMedium, imageView, textInputEditText, (byte) 0);
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public ScrollView c() {
        return (ScrollView) this.b;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                return (ScrollView) viewGroup;
            case 1:
                return (ConstraintLayout) viewGroup;
            case 2:
                return (ShimmerFrameLayout) viewGroup;
            case 3:
                return (FrameLayout) viewGroup;
            default:
                return (ConstraintLayout) viewGroup;
        }
    }
}
