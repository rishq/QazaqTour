package com.qazaqtour.multiuseravatar;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import defpackage.h7z;
import defpackage.iz4;
import defpackage.j740;
import defpackage.k530;
import defpackage.l86;
import defpackage.lv3;
import defpackage.myh;
import defpackage.oy2;
import defpackage.pfl;
import defpackage.tck;
import defpackage.v2y;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class MultiUserAvatar extends ConstraintLayout {
    public final v2y r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiUserAvatar(Context context, AttributeSet attributeSet) {
        super(j740.f0(context, attributeSet, R.attr.multiUserAvatarStyle, R.style.MultiUserAvatar), attributeSet);
        context.getClass();
        this.r = myh.b(new tck(this, (byte) 5));
    }

    private final pfl getBinding() {
        return (pfl) this.r.getValue();
    }

    public static final pfl p(MultiUserAvatar multiUserAvatar) {
        View viewInflate = LayoutInflater.from(multiUserAvatar.getContext()).inflate(R.layout.multi_user_avatar, (ViewGroup) multiUserAvatar, false);
        multiUserAvatar.addView(viewInflate);
        int i = R.id.firstImage;
        ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.firstImage);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
            ImageView imageView2 = (ImageView) h7z.a(viewInflate, R.id.secondImage);
            if (imageView2 != null) {
                return new pfl(constraintLayout, imageView, constraintLayout, imageView2);
            }
            i = R.id.secondImage;
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    private final void setUserProfilePictureUrlsOnImageViews(List<String> list) {
        l86 l86Var;
        lv3 lv3Var = lv3.b;
        pfl binding = getBinding();
        if (binding == null) {
            binding = null;
        }
        if (binding == null) {
            return;
        }
        List listF0 = CollectionsKt.F0(2, list);
        if (listF0.size() == 2) {
            l86Var = new l86();
            l86Var.e(R.layout.multi_user_avatar_2_image, getContext());
        } else {
            l86Var = new l86();
            l86Var.e(R.layout.multi_user_avatar_1_image, getContext());
        }
        l86Var.b(binding.c);
        List listJ = iz4.j(binding.b, binding.d);
        int i = 0;
        if (listF0.size() == 1) {
            Object obj = listJ.get(0);
            obj.getClass();
            oy2.S((ImageView) obj, (String) listF0.get(0), lv3Var);
            return;
        }
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.denaliColorBackgroundPrimary, typedValue, true);
        for (Object obj2 : listF0) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            Object obj3 = listJ.get(i);
            obj3.getClass();
            oy2.T((ImageView) obj3, (String) obj2, getResources().getDimension(R.dimen.avatar_border_width), typedValue.data);
            i = i2;
        }
    }

    public final void setUserProfileImages(List<String> list) {
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        setUserProfilePictureUrlsOnImageViews(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiUserAvatar(Context context) {
        super(context);
        context.getClass();
        this.r = myh.b(new tck(this, (byte) 5));
    }
}
