package com.qazaqtour.bannertoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.qazaqtour.qazaqtour.R;
import defpackage.fvr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class BannerToolbarItemCard extends CardView {
    public final ImageView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerToolbarItemCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.banner_toolbar_item_icon, (ViewGroup) this, false);
        addView(viewInflate);
        viewInflate.getClass();
        this.h = (ImageView) viewInflate;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fvr.b);
            typedArrayObtainStyledAttributes.getClass();
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            Integer numValueOf = resourceId == 0 ? null : Integer.valueOf(resourceId);
            if (numValueOf != null) {
                setImageResource(numValueOf.intValue());
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final Drawable getImage() {
        return this.h.getDrawable();
    }

    public final void setIconTint(int i) {
        this.h.setImageTintList(ColorStateList.valueOf(i));
    }

    public final void setImageDrawable(Drawable drawable) {
        this.h.setImageDrawable(drawable);
    }

    public final void setImageResource(int i) {
        this.h.setImageResource(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerToolbarItemCard(Context context) {
        super(context);
        context.getClass();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.banner_toolbar_item_icon, (ViewGroup) this, false);
        addView(viewInflate);
        viewInflate.getClass();
        this.h = (ImageView) viewInflate;
    }
}
