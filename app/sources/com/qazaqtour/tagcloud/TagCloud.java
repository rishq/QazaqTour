package com.qazaqtour.tagcloud;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.tagcloud.TagCloud;
import com.google.android.flexbox.FlexboxLayout;
import defpackage.du;
import defpackage.edq;
import defpackage.fbu;
import defpackage.g9y;
import defpackage.h6y;
import defpackage.hpr;
import defpackage.i6y;
import defpackage.iz4;
import defpackage.jz4;
import defpackage.myh;
import defpackage.nvr;
import defpackage.v2y;
import defpackage.w0v;
import defpackage.y9a;
import defpackage.ykg;
import defpackage.yzg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class TagCloud extends LinearLayout {
    public static final /* synthetic */ int q = 0;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Drawable i;
    public final int j;
    public final String k;
    public g9y l;
    public final v2y m;
    public final v2y n;
    public final ArrayList o;
    public final hpr p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagCloud(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = R.layout.tag_cloud_default_flexbox;
        this.c = R.layout.tag_cloud_default_tag;
        this.d = R.layout.tag_cloud_default_tag;
        this.e = R.layout.tag_cloud_default_tag;
        this.j = -1;
        final byte b = 0;
        this.m = myh.b(new Function0(this) { // from class: g6y
            public final /* synthetic */ TagCloud c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                TagCloud tagCloud = this.c;
                switch (b2) {
                    case 0:
                        int i = TagCloud.q;
                        View viewInflate = LayoutInflater.from(tagCloud.getContext()).inflate(tagCloud.b, (ViewGroup) tagCloud, false);
                        viewInflate.getClass();
                        return (FlexboxLayout) viewInflate;
                    default:
                        return TagCloud.f(tagCloud);
                }
            }
        });
        final byte b2 = 1;
        this.n = myh.b(new Function0(this) { // from class: g6y
            public final /* synthetic */ TagCloud c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                TagCloud tagCloud = this.c;
                switch (b3) {
                    case 0:
                        int i = TagCloud.q;
                        View viewInflate = LayoutInflater.from(tagCloud.getContext()).inflate(tagCloud.b, (ViewGroup) tagCloud, false);
                        viewInflate.getClass();
                        return (FlexboxLayout) viewInflate;
                    default:
                        return TagCloud.f(tagCloud);
                }
            }
        });
        this.o = new ArrayList();
        this.p = new hpr();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, nvr.a);
            typedArrayObtainStyledAttributes.getClass();
            this.b = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.tag_cloud_default_flexbox);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(14, R.layout.tag_cloud_default_tag);
            this.c = resourceId;
            this.d = typedArrayObtainStyledAttributes.getResourceId(15, resourceId);
            this.e = typedArrayObtainStyledAttributes.getResourceId(16, this.c);
            this.i = typedArrayObtainStyledAttributes.getDrawable(17);
            this.f = typedArrayObtainStyledAttributes.getBoolean(13, false);
            this.g = typedArrayObtainStyledAttributes.getBoolean(3, this.g);
            this.h = typedArrayObtainStyledAttributes.getBoolean(12, false);
            this.j = typedArrayObtainStyledAttributes.getInteger(0, -1);
            this.k = typedArrayObtainStyledAttributes.getString(1);
            typedArrayObtainStyledAttributes.recycle();
        }
        b();
    }

    public static final void c(TagCloud tagCloud, View view) {
        view.getClass();
        view.setVisibility(8);
        tagCloud.setFlexBoxHeight(-2);
    }

    public static final void d(TagCloud tagCloud, i6y i6yVar, TextView textView) {
        ArrayList<i6y> arrayList = tagCloud.o;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((i6y) obj).c) {
                arrayList2.add(obj);
            }
        }
        if ((tagCloud.h && arrayList2.size() == 1) ? Intrinsics.f(((i6y) CollectionsKt.U(arrayList2)).a, i6yVar.a) : false) {
            return;
        }
        i6yVar.c = !i6yVar.c;
        tagCloud.a(textView, i6yVar);
        if (tagCloud.f) {
            for (i6y i6yVar2 : arrayList) {
                if (i6yVar2.c && !i6yVar2.equals(i6yVar)) {
                    i6yVar2.c = false;
                }
            }
            int childCount = tagCloud.getFlexBox().getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = tagCloud.getFlexBox().getChildAt(i);
                TextView textView2 = childAt instanceof TextView ? (TextView) childAt : null;
                if (textView2 != null) {
                    tagCloud.a(textView2, (i6y) arrayList.get(i));
                }
            }
        }
        g9y g9yVar = tagCloud.l;
        if (g9yVar != null) {
            ((yzg) ((ykg) g9yVar).c).s();
        }
        tagCloud.p.g(tagCloud.getSelectedTags());
    }

    public static final void e(TagCloud tagCloud, View view) {
        int dimensionPixelOffset = tagCloud.getContext().getResources().getDimensionPixelOffset(R.dimen.tag_cloud_child_height_spacing);
        tagCloud.setFlexBoxHeight((tagCloud.j * (view.getHeight() + dimensionPixelOffset)) - dimensionPixelOffset);
        tagCloud.setVisibility(0);
    }

    public static final TextView f(TagCloud tagCloud) {
        TextView textView = new TextView(tagCloud.getContext(), null, R.attr.denaliLinkPrimaryMedium);
        textView.setText(tagCloud.k);
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        textView.setVisibility(tagCloud.j != -1 ? 0 : 8);
        return textView;
    }

    private final FlexboxLayout getFlexBox() {
        return (FlexboxLayout) this.m.getValue();
    }

    private final Set<String> getSelectedTags() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.o) {
            if (((i6y) obj).c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((i6y) it.next()).a);
        }
        return CollectionsKt.Q0(arrayList2);
    }

    private final TextView getShowMoreText() {
        return (TextView) this.n.getValue();
    }

    private final void setFlexBoxHeight(int i) {
        ViewGroup.LayoutParams layoutParams = getFlexBox().getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
        }
        getFlexBox().setLayoutParams(layoutParams);
    }

    public final void a(TextView textView, i6y i6yVar) {
        textView.setSelected(i6yVar.c);
        textView.setText(i6yVar.b);
        if (textView.isSelected()) {
            textView.setZ(0.0f);
        } else {
            textView.setZ(-1.0f);
        }
        Drawable drawable = textView.isSelected() ? this.i : null;
        if (drawable != null) {
            Context context = textView.getContext();
            context.getClass();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.denaliColorTextPrimaryInverse});
            typedArrayObtainStyledAttributes.getClass();
            int color = typedArrayObtainStyledAttributes.getColor(0, -65281);
            typedArrayObtainStyledAttributes.recycle();
            drawable.setTint(color);
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        textView.setCompoundDrawablePadding((int) textView.getContext().getResources().getDimension(R.dimen.space_8));
        if (this.g) {
            textView.setClickable(false);
        }
    }

    public final void b() {
        setOrientation(1);
        addView(getFlexBox());
        addView(getShowMoreText());
        ViewGroup.LayoutParams layoutParams = getShowMoreText().getLayoutParams();
        layoutParams.getClass();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.space_8);
        getShowMoreText().setLayoutParams(layoutParams2);
        getShowMoreText().setOnClickListener(new edq(this, (byte) 18));
        setVisibility(this.j != -1 ? 4 : 0);
        if (isInEditMode()) {
            int i = getFlexBox().getFlexWrap() == 0 ? 3 : 15;
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new h6y(String.valueOf(i2), fbu.f(i2, "item "), i2 % 2 == 0));
            }
            setTags(arrayList);
        }
    }

    public final List<h6y> getTags() {
        ArrayList<i6y> arrayList = this.o;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (i6y i6yVar : arrayList) {
            i6yVar.getClass();
            arrayList2.add(new h6y(i6yVar.a, i6yVar.b, i6yVar.c));
        }
        return arrayList2;
    }

    public final g9y getTagsChangedListener() {
        return this.l;
    }

    public final void setTags(List<h6y> list) {
        if (list == null) {
            list = y9a.b;
        }
        ArrayList arrayList = this.o;
        arrayList.clear();
        List<h6y> list2 = list;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        for (h6y h6yVar : list2) {
            h6yVar.getClass();
            arrayList2.add(new i6y(h6yVar.a, h6yVar.b, h6yVar.c));
        }
        arrayList.addAll(arrayList2);
        getFlexBox().removeAllViews();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            byte b = 5;
            if (!it.hasNext()) {
                if (getFlexBox().getChildCount() <= 0 || this.j == -1 || getShowMoreText().getVisibility() != 0) {
                    return;
                }
                View childAt = getFlexBox().getChildAt(0);
                childAt.post(new w0v(this, childAt, b));
                return;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            i6y i6yVar = (i6y) next;
            View viewInflate = LayoutInflater.from(getContext()).inflate(i == 0 ? this.d : i == arrayList.size() + (-1) ? this.e : this.c, (ViewGroup) getFlexBox(), false);
            viewInflate.getClass();
            TextView textView = (TextView) viewInflate;
            a(textView, i6yVar);
            if (!this.g) {
                textView.setOnClickListener(new du(this, i6yVar, textView, b));
            }
            getFlexBox().addView(textView);
            i = i2;
        }
    }

    public final void setTagsChangedListener(g9y g9yVar) {
        this.l = g9yVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagCloud(Context context) {
        super(context);
        context.getClass();
        this.b = R.layout.tag_cloud_default_flexbox;
        this.c = R.layout.tag_cloud_default_tag;
        this.d = R.layout.tag_cloud_default_tag;
        this.e = R.layout.tag_cloud_default_tag;
        this.j = -1;
        final byte b = 0;
        this.m = myh.b(new Function0(this) { // from class: g6y
            public final /* synthetic */ TagCloud c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                TagCloud tagCloud = this.c;
                switch (b3) {
                    case 0:
                        int i = TagCloud.q;
                        View viewInflate = LayoutInflater.from(tagCloud.getContext()).inflate(tagCloud.b, (ViewGroup) tagCloud, false);
                        viewInflate.getClass();
                        return (FlexboxLayout) viewInflate;
                    default:
                        return TagCloud.f(tagCloud);
                }
            }
        });
        final byte b2 = 1;
        this.n = myh.b(new Function0(this) { // from class: g6y
            public final /* synthetic */ TagCloud c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                TagCloud tagCloud = this.c;
                switch (b3) {
                    case 0:
                        int i = TagCloud.q;
                        View viewInflate = LayoutInflater.from(tagCloud.getContext()).inflate(tagCloud.b, (ViewGroup) tagCloud, false);
                        viewInflate.getClass();
                        return (FlexboxLayout) viewInflate;
                    default:
                        return TagCloud.f(tagCloud);
                }
            }
        });
        this.o = new ArrayList();
        this.p = new hpr();
        b();
    }
}
