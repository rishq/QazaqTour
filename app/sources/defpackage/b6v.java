package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import io.ktor.http.ContentDisposition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b6v extends h {
    public final hi a;
    public final v2y b;

    public b6v(hi hiVar) {
        super((ConstraintLayout) hiVar.b);
        this.a = hiVar;
        this.b = myh.b(new lju(this, (byte) 16));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x011f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0121  */
    public final void a(y3v y3vVar) {
        int i;
        String str;
        ViewGroup.LayoutParams layoutParams;
        String str2;
        y3vVar.getClass();
        hi hiVar = this.a;
        TextView textView = (TextView) hiVar.d;
        ConstraintLayout constraintLayout = (ConstraintLayout) hiVar.b;
        ImageView imageView = (ImageView) hiVar.e;
        textView.setText(Html.fromHtml(y3vVar.b(), 0));
        boolean z = y3vVar instanceof p3v;
        if (z) {
            ((TextView) hiVar.f).setText(((ConstraintLayout) hiVar.b).getContext().getString(R.string.guide));
            imageView.setPadding(0, 0, 0, 0);
            yob.b bVar = ((p3v) y3vVar).d;
            if (bVar == null || (str2 = bVar.h) == null) {
                return;
            }
            Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
            v2y v2yVar = this.b;
            String string = builderBuildUpon.appendQueryParameter(ContentDisposition.Parameters.Size, ((Number) v2yVar.getValue()).intValue() + "w" + ((Number) v2yVar.getValue()).intValue() + "h").build().toString();
            string.getClass();
            oy2.R(imageView, new String[]{string}, null, null, null, null, null, null, null, Integer.valueOf(constraintLayout.getResources().getDimensionPixelSize(R.dimen.card_corner_radius)), null, 3070);
            return;
        }
        boolean z2 = y3vVar instanceof r3v;
        if (z2) {
            imageView.setPadding(0, 0, 0, 0);
            ((TextView) hiVar.f).setText(((ConstraintLayout) hiVar.b).getContext().getString(R.string.guide));
            imageView.setImageResource(2131231253);
            return;
        }
        boolean z3 = y3vVar instanceof x3v;
        if (z3) {
            i = R.drawable.ic_denali_place_trail;
        } else if (y3vVar instanceof t3v) {
            i = R.drawable.ic_denali_place;
        } else if (y3vVar instanceof s3v) {
            i = ((s3v) y3vVar).h == xob.NATIONAL_PARK ? R.drawable.ic_denali_national_park : R.drawable.ic_denali_place_park;
        } else if (y3vVar instanceof u3v) {
            cpb cpbVar = ((u3v) y3vVar).g;
            if (cpbVar == null) {
                cpbVar = cpb.UNKNOWN;
            }
            int i2 = a6v.a[cpbVar.ordinal()];
            if (i2 == 1) {
                i = R.drawable.ic_denali_place_mountain;
            } else if (i2 != 2) {
                i = R.drawable.ic_denali_photo_subtle;
            } else {
                i = R.drawable.ic_denali_place_waterfall;
            }
        } else if (y3vVar instanceof o3v) {
            String str3 = ((o3v) y3vVar).e;
            if (Intrinsics.f(str3, Filter.SuitabilityType.Dogs.getId())) {
                i = R.drawable.ic_denali_trail_dog;
            } else if (Intrinsics.f(str3, Filter.AttractionType.Waterfall.getId())) {
                i = R.drawable.ic_denali_place_waterfall;
            } else if (Intrinsics.f(str3, an.Hiking.getId())) {
                i = R.drawable.ic_denali_hiking;
            } else {
                i = R.drawable.ic_denali_photo_subtle;
            }
        } else if (y3vVar instanceof q3v) {
            i = R.drawable.ic_denali_search_sparkle;
        } else {
            if (!(y3vVar instanceof w3v) && !(y3vVar instanceof n3v) && !z && !z2) {
                k530.a();
                return;
            }
            i = R.drawable.ic_denali_place;
        }
        TextView textView2 = (TextView) hiVar.f;
        int dimensionPixelSize = constraintLayout.getResources().getDimensionPixelSize(R.dimen.space_12);
        imageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        imageView.setImageResource(i);
        if (z3) {
            str = ((x3v) y3vVar).d;
        } else if (y3vVar instanceof s3v) {
            str = ((s3v) y3vVar).d;
        } else if (y3vVar instanceof t3v) {
            str = ((t3v) y3vVar).d;
        } else if (y3vVar instanceof u3v) {
            str = ((u3v) y3vVar).d;
        } else {
            if (!(y3vVar instanceof o3v) && !z && !z2 && !(y3vVar instanceof w3v) && !(y3vVar instanceof n3v) && !(y3vVar instanceof q3v)) {
                k530.a();
                return;
            }
            str = "";
        }
        textView2.setText(str);
        textView2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        if (y3vVar instanceof o3v) {
            LinearLayout linearLayout = (LinearLayout) hiVar.c;
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            r76 r76Var = layoutParams2 instanceof r76 ? (r76) layoutParams2 : null;
            if (r76Var != null) {
                r76Var.F = 0.5f;
                layoutParams = r76Var;
            } else {
                layoutParams = linearLayout.getLayoutParams();
            }
            linearLayout.setLayoutParams(layoutParams);
            textView2.setVisibility(8);
        }
    }
}
