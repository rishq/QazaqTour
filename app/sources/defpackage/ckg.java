package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import com.mapbox.maps.IndoorFloor;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ckg extends FrameLayout {
    public final int b;
    public final LinearLayout c;
    public final bkg d;
    public final ImageView e;
    public final ImageView f;
    public List g;
    public yjg h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckg(Context context) {
        super(context, null, 0);
        final byte b = 0;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.mapbox_indoor_item_height);
        this.b = dimensionPixelSize;
        float dimension = getResources().getDimension(R.dimen.mapbox_indoor_corner_radius);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        this.c = linearLayout;
        bkg bkgVar = new bkg(this, context);
        bkgVar.setVerticalScrollBarEnabled(false);
        bkgVar.setOverScrollMode(2);
        bkgVar.setFillViewport(true);
        bkgVar.addView(linearLayout);
        this.d = bkgVar;
        this.g = y9a.b;
        setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize, -2));
        setElevation(TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
        setClipToOutline(true);
        setClickable(true);
        setFocusable(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ColorStateList.valueOf(context.getColor(R.color.mapbox_indoor_bg)));
        gradientDrawable.setCornerRadius(dimension);
        setBackground(gradientDrawable);
        addView(bkgVar, new FrameLayout.LayoutParams(dimensionPixelSize, -2));
        ImageView imageViewA = a(true);
        this.e = imageViewA;
        ImageView imageViewA2 = a(false);
        this.f = imageViewA2;
        addView(imageViewA);
        addView(imageViewA2);
        bkgVar.getViewTreeObserver().addOnScrollChangedListener(new zjg(this, b));
        imageViewA.setOnClickListener(new View.OnClickListener(this) { // from class: akg
            public final /* synthetic */ ckg c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ckg ckgVar = this.c;
                switch (b3) {
                    case 0:
                        bkg bkgVar2 = ckgVar.d;
                        bkgVar2.a(((-1) * ckgVar.b) + bkgVar2.getScrollY());
                        break;
                    default:
                        bkg bkgVar3 = ckgVar.d;
                        bkgVar3.a(ckgVar.b + bkgVar3.getScrollY());
                        break;
                }
            }
        });
        imageViewA2.setOnClickListener(new View.OnClickListener(this) { // from class: akg
            public final /* synthetic */ ckg c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ckg ckgVar = this.c;
                switch (b3) {
                    case 0:
                        bkg bkgVar2 = ckgVar.d;
                        bkgVar2.a(((-1) * ckgVar.b) + bkgVar2.getScrollY());
                        break;
                    default:
                        bkg bkgVar3 = ckgVar.d;
                        bkgVar3.a(ckgVar.b + bkgVar3.getScrollY());
                        break;
                }
            }
        });
    }

    public final ImageView a(boolean z) {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setBackgroundColor(imageView.getContext().getColor(R.color.mapbox_indoor_bg));
        imageView.setImageResource(z ? R.drawable.mapbox_indoor_selector_arrow_up : R.drawable.mapbox_indoor_selector_arrow_down);
        imageView.setContentDescription(imageView.getContext().getString(z ? R.string.mapbox_indoorselector_scroll_up : R.string.mapbox_indoorselector_scroll_down));
        imageView.setColorFilter(imageView.getContext().getColor(R.color.mapbox_indoor_text), PorterDuff.Mode.SRC_IN);
        int i = this.b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = z ? 48 : 80;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public final void b() {
        int size = this.g.size();
        ImageView imageView = this.f;
        ImageView imageView2 = this.e;
        if (size <= 4) {
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
            return;
        }
        int scrollY = this.d.getScrollY();
        int size2 = this.g.size();
        int i = this.b;
        int i2 = (size2 * i) - (i * 4);
        imageView2.setVisibility(scrollY > 5 ? 0 : 8);
        imageView.setVisibility(scrollY < i2 - 5 ? 0 : 8);
    }

    public final void c(String str, List list) {
        int i;
        list.getClass();
        boolean zF = Intrinsics.f(this.g, list);
        this.g = list;
        if (!zF) {
            LinearLayout linearLayout = this.c;
            linearLayout.removeAllViews();
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                i = this.b;
                if (!zHasNext) {
                    break;
                }
                IndoorFloor indoorFloor = (IndoorFloor) it.next();
                TextView textView = new TextView(getContext());
                textView.setLayoutParams(new LinearLayout.LayoutParams(i, i));
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                textView.setText(sdx.J(3, indoorFloor.getName()));
                textView.setTextSize(2, 16.0f);
                textView.setOnClickListener(new eu(this, indoorFloor, (byte) 8));
                linearLayout.addView(textView);
            }
            int size = this.g.size();
            byte b = 4;
            if (size > 4) {
                size = 4;
            }
            int i2 = size * i;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.height = i2;
                layoutParams2.width = i;
                setLayoutParams(layoutParams2);
            }
            post(new vke(this, b));
        }
        d(str);
        setIndoorSelectorVisible(!this.g.isEmpty());
    }

    public final void d(String str) {
        int color = getContext().getColor(R.color.mapbox_indoor_selected_bg);
        int color2 = getContext().getColor(R.color.mapbox_indoor_selected_text);
        int color3 = getContext().getColor(R.color.mapbox_indoor_text);
        LinearLayout linearLayout = this.c;
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            childAt.getClass();
            TextView textView = (TextView) childAt;
            IndoorFloor indoorFloor = (IndoorFloor) CollectionsKt.W(i, this.g);
            if (indoorFloor != null) {
                boolean zF = Intrinsics.f(indoorFloor.getId(), str);
                textView.setBackgroundColor(zF ? color : 0);
                textView.setTextColor(zF ? color2 : color3);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        motionEvent.getClass();
        if (motionEvent.getAction() == 0) {
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setIndoorGravity(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = i;
            setLayoutParams(layoutParams2);
        }
    }

    public void setIndoorSelectorVisible(boolean z) {
        setVisibility(z && !this.g.isEmpty() ? 0 : 8);
    }
}
