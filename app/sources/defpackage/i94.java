package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.qazaqtour.privacylineitem.PrivacyLineItem;
import com.github.chrisbanes.photoview.PhotoView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i94 implements dj20 {
    public final /* synthetic */ byte a;
    public final ViewGroup b;
    public final Object c;
    public final Object d;

    public i94(ConstraintLayout constraintLayout, PhotoView photoView, ProgressBar progressBar, z5q z5qVar) {
        this.a = (byte) 7;
        this.b = constraintLayout;
        this.d = photoView;
        this.c = z5qVar;
    }

    public static i94 c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_error_dialog, viewGroup, false);
        int i = R.id.error_dialog_button_ok;
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) h7z.a(viewInflate, R.id.error_dialog_button_ok);
        if (denaliButtonPrimaryMedium != null) {
            i = R.id.error_dialog_textview;
            TextView textView = (TextView) h7z.a(viewInflate, R.id.error_dialog_textview);
            if (textView != null) {
                return new i94((ViewGroup) viewInflate, (Object) denaliButtonPrimaryMedium, (View) textView, (byte) 2);
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static i94 d(LayoutInflater layoutInflater, PrivacyLineItem privacyLineItem) {
        View viewInflate = layoutInflater.inflate(R.layout.privacy_line_item, (ViewGroup) privacyLineItem, false);
        privacyLineItem.addView(viewInflate);
        int i = R.id.infoIconImage;
        if (((ImageView) h7z.a(viewInflate, R.id.infoIconImage)) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
            int i2 = R.id.privacyLabel;
            TextView textView = (TextView) h7z.a(viewInflate, R.id.privacyLabel);
            if (textView != null) {
                i2 = R.id.privacyValueContainer;
                if (((ConstraintLayout) h7z.a(viewInflate, R.id.privacyValueContainer)) != null) {
                    i2 = R.id.privacyValueLabel;
                    TextView textView2 = (TextView) h7z.a(viewInflate, R.id.privacyValueLabel);
                    if (textView2 != null) {
                        i2 = R.id.privacyValueLabelDropdownIcon;
                        if (((ImageView) h7z.a(viewInflate, R.id.privacyValueLabelDropdownIcon)) != null) {
                            return new i94((ViewGroup) constraintLayout, (Object) textView, (View) textView2, (byte) 8);
                        }
                    }
                }
            }
            i = i2;
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static i94 e(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_recent_reviews_dialog, viewGroup, false);
        int i = R.id.close_button;
        ImageButton imageButton = (ImageButton) h7z.a(viewInflate, R.id.close_button);
        if (imageButton != null) {
            i = R.id.recent_reviews_title;
            if (((TextView) h7z.a(viewInflate, R.id.recent_reviews_title)) != null) {
                i = R.id.reviewRecyclerView;
                RecyclerView recyclerView = (RecyclerView) h7z.a(viewInflate, R.id.reviewRecyclerView);
                if (recyclerView != null) {
                    return new i94((ViewGroup) viewInflate, (Object) imageButton, (View) recyclerView, (byte) 3);
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static i94 f(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_record_stats, viewGroup, false);
        int i = R.id.recorderInfoToolbar;
        Toolbar toolbar = (Toolbar) h7z.a(viewInflate, R.id.recorderInfoToolbar);
        if (toolbar != null) {
            i = R.id.recorderTelemetryContent;
            RecyclerView recyclerView = (RecyclerView) h7z.a(viewInflate, R.id.recorderTelemetryContent);
            if (recyclerView != null) {
                return new i94((ViewGroup) viewInflate, (Object) toolbar, (View) recyclerView, (byte) 4);
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public LinearLayout a() {
        switch (this.a) {
            case 2:
                break;
        }
        return (LinearLayout) this.b;
    }

    public CardView b() {
        return (CardView) this.b;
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
                return (LinearLayout) viewGroup;
            case 3:
                return (CardView) viewGroup;
            case 4:
                return (LinearLayout) viewGroup;
            case 5:
                return (ConstraintLayout) viewGroup;
            case 6:
                return (LinearLayout) viewGroup;
            case 7:
                return (ConstraintLayout) viewGroup;
            case 8:
                return (ConstraintLayout) viewGroup;
            case 9:
                return (ConstraintLayout) viewGroup;
            case 10:
                return (MaterialCardView) viewGroup;
            case 11:
                return (FrameLayout) viewGroup;
            default:
                return (ConstraintLayout) viewGroup;
        }
    }

    public /* synthetic */ i94(ViewGroup viewGroup, Object obj, View view, byte b) {
        this.a = b;
        this.b = viewGroup;
        this.d = obj;
        this.c = view;
    }
}
