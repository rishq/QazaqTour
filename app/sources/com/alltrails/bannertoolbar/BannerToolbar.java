package com.alltrails.bannertoolbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import defpackage.fvr;
import defpackage.p03;
import defpackage.r05;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class BannerToolbar extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final p03 b;
    public final int c;
    public final float d;
    public final int e;
    public Function0 f;
    public Function0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        p03 p03VarA = p03.a(LayoutInflater.from(getContext()), this);
        this.b = p03VarA;
        Context context2 = getContext();
        context2.getClass();
        this.c = a(R.attr.bannerItemBackground, context2);
        this.d = getContext().getResources().getDimension(R.dimen.banner_toolbar_elevation);
        Context context3 = getContext();
        context3.getClass();
        this.e = a(R.attr.colorControlNormal, context3);
        setProgress(0.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fvr.a);
            typedArrayObtainStyledAttributes.getClass();
            setTitle(typedArrayObtainStyledAttributes.getText(1));
            this.c = typedArrayObtainStyledAttributes.getColor(0, this.c);
            this.d = typedArrayObtainStyledAttributes.getDimension(2, this.d);
            this.e = typedArrayObtainStyledAttributes.getColor(5, this.e);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(3);
            if (drawable != null) {
                drawable.setTint(this.e);
                ((BannerToolbarItemCard) p03VarA.d).setImageDrawable(drawable);
            }
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(6);
            if (drawable2 != null) {
                drawable2.setTint(this.e);
                ((BannerToolbarItemCard) p03VarA.e).setImageDrawable(drawable2);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(7, 0);
            Integer numValueOf = resourceId == 0 ? null : Integer.valueOf(resourceId);
            if (numValueOf != null) {
                ((TextView) p03VarA.c).setTextAppearance(numValueOf.intValue());
            }
            ((BannerToolbarItemCard) p03VarA.f).setIconTint(this.e);
            ((BannerToolbarItemCard) p03VarA.g).setIconTint(this.e);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int a(int i, Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    public final void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        p03 p03Var = this.b;
        ((BannerToolbarItemCard) p03Var.d).setOnClickListener(onClickListener);
        ((BannerToolbarItemCard) p03Var.d).setVisibility(onClickListener != null ? 0 : 8);
    }

    public final void setOverflowDismissedListener(Function0<Unit> function0) {
        this.g = function0;
    }

    public final void setOverflowOpenedListener(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setProgress(float f) {
        setBackgroundColor(r05.d(this.c, (int) Math.min(255.0f, Math.max(0.0f, (f * 255.0f) / 300.0f))));
        float f2 = this.d;
        float fMin = Math.min(f2, Math.max(0.0f, (f * f2) / 300.0f));
        float f3 = f2 - fMin;
        setElevation(fMin);
        p03 p03Var = this.b;
        ((TextView) p03Var.c).setElevation(f3);
        ((BannerToolbarItemCard) p03Var.d).setElevation(f3);
        ((BannerToolbarItemCard) p03Var.f).setElevation(f3);
        ((BannerToolbarItemCard) p03Var.g).setElevation(f3);
        ((BannerToolbarItemCard) p03Var.e).setElevation(f3);
    }

    public final void setTitle(CharSequence charSequence) {
        p03 p03Var = this.b;
        ((TextView) p03Var.c).setText(charSequence);
        ((TextView) p03Var.c).setVisibility((charSequence == null || StringsKt.T(charSequence)) ? 8 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerToolbar(Context context) {
        super(context);
        context.getClass();
        this.b = p03.a(LayoutInflater.from(getContext()), this);
        Context context2 = getContext();
        context2.getClass();
        this.c = a(R.attr.bannerItemBackground, context2);
        this.d = getContext().getResources().getDimension(R.dimen.banner_toolbar_elevation);
        Context context3 = getContext();
        context3.getClass();
        this.e = a(R.attr.colorControlNormal, context3);
        setProgress(0.0f);
    }
}
