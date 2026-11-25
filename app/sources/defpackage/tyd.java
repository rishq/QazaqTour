package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tyd implements dj20 {
    public final ConstraintLayout a;
    public final ImageView b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final ImageView e;
    public final ProgressBar f;
    public final CardView g;
    public final RecyclerView h;
    public final DenaliButtonPrimaryMedium i;

    public tyd(ConstraintLayout constraintLayout, ImageView imageView, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView2, ProgressBar progressBar, CardView cardView, RecyclerView recyclerView, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = frameLayout;
        this.d = frameLayout2;
        this.e = imageView2;
        this.f = progressBar;
        this.g = cardView;
        this.h = recyclerView;
        this.i = denaliButtonPrimaryMedium;
    }

    public static tyd b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_sharing_collection, viewGroup, false);
        int i = R.id.background_imageview;
        ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.background_imageview);
        if (imageView != null) {
            FrameLayout frameLayout = (FrameLayout) h7z.a(viewInflate, R.id.buttonContainer);
            FrameLayout frameLayout2 = (FrameLayout) h7z.a(viewInflate, R.id.button_layout);
            i = R.id.overlay_imageview;
            ImageView imageView2 = (ImageView) h7z.a(viewInflate, R.id.overlay_imageview);
            if (imageView2 != null) {
                i = R.id.progress_bar;
                ProgressBar progressBar = (ProgressBar) h7z.a(viewInflate, R.id.progress_bar);
                if (progressBar != null) {
                    i = R.id.share_image_card_view;
                    CardView cardView = (CardView) h7z.a(viewInflate, R.id.share_image_card_view);
                    if (cardView != null) {
                        i = R.id.share_item_recycler;
                        RecyclerView recyclerView = (RecyclerView) h7z.a(viewInflate, R.id.share_item_recycler);
                        if (recyclerView != null) {
                            i = R.id.share_next_button;
                            DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) h7z.a(viewInflate, R.id.share_next_button);
                            if (denaliButtonPrimaryMedium != null) {
                                return new tyd((ConstraintLayout) viewInflate, imageView, frameLayout, frameLayout2, imageView2, progressBar, cardView, recyclerView, denaliButtonPrimaryMedium);
                            }
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public final ConstraintLayout a() {
        return this.a;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
