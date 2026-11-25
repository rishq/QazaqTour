package defpackage;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class td00 {
    public final Animation a;
    public final Animation b;
    public final PhotoView c;
    public final unm d;
    public final BasePhotoFragment e;
    public final /* synthetic */ ud00 f;

    public td00(ud00 ud00Var, View view, BasePhotoFragment basePhotoFragment) {
        this.f = ud00Var;
        this.e = basePhotoFragment;
        PhotoView photoView = (PhotoView) view.findViewById(R.id.pager_photo_detail_large_photo);
        this.c = photoView;
        this.a = AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_down_out);
        this.b = AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_up_in);
        photoView.setOnPhotoTapListener(new ozz(this, (byte) 1));
        this.d = new unm((z5q) z68.a(view.findViewById(R.id.photoBottomDetailsView)));
    }

    public final void a(boolean z) {
        PhotoView photoView = this.c;
        unm unmVar = this.d;
        if (z) {
            ((z5q) unmVar.c).s.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = photoView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
                return;
            }
            return;
        }
        ((z5q) unmVar.c).s.setVisibility(0);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 120.0f, photoView.getResources().getDisplayMetrics());
        ViewGroup.LayoutParams layoutParams2 = photoView.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, iApplyDimension);
        }
    }
}
