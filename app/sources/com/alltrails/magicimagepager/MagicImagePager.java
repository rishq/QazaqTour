package com.alltrails.magicimagepager;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import com.alltrails.alltrails.R;
import com.alltrails.magicimagepager.MagicImagePager;
import defpackage.c19;
import defpackage.d;
import defpackage.e230;
import defpackage.il8;
import defpackage.k530;
import defpackage.l8i;
import defpackage.mks;
import defpackage.mx8;
import defpackage.myh;
import defpackage.r05;
import defpackage.rr4;
import defpackage.v2y;
import defpackage.vnj;
import defpackage.zfx;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class MagicImagePager extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public int b;
    public Function2 c;
    public Function1 d;
    public final v2y e;
    public final e230 f;
    public final v2y g;
    public final v2y h;
    public final v2y i;
    public mks j;
    public final d k;

    /* JADX WARN: Illegal instructions before constructor call */
    public MagicImagePager(Context context, AttributeSet attributeSet, int i) {
        final byte b = 2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        context.getClass();
        final byte b2 = 0;
        super(context, attributeSet, 0);
        this.e = myh.b(new Function0(this) { // from class: tnj
            public final /* synthetic */ MagicImagePager c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                MagicImagePager magicImagePager = this.c;
                switch (b3) {
                    case 0:
                        int i2 = MagicImagePager.l;
                        View viewFindViewById = magicImagePager.findViewById(R.id.gradient);
                        if (viewFindViewById == null) {
                            viewFindViewById = null;
                        }
                        if (viewFindViewById != null) {
                            return viewFindViewById;
                        }
                        k530.l("unexpected view type");
                        return null;
                    case 1:
                        int i3 = MagicImagePager.l;
                        View viewFindViewById2 = magicImagePager.findViewById(R.id.imagePager);
                        RecyclerView recyclerView = viewFindViewById2 instanceof RecyclerView ? (RecyclerView) viewFindViewById2 : null;
                        if (recyclerView != null) {
                            return recyclerView;
                        }
                        k530.l("unexpected recyclerview type");
                        return null;
                    case 2:
                        int i4 = MagicImagePager.l;
                        View viewFindViewById3 = magicImagePager.findViewById(R.id.imagePagerIndicator);
                        ScrollingPagerIndicator scrollingPagerIndicator = viewFindViewById3 instanceof ScrollingPagerIndicator ? (ScrollingPagerIndicator) viewFindViewById3 : null;
                        if (scrollingPagerIndicator != null) {
                            return scrollingPagerIndicator;
                        }
                        k530.l("unexpected pager indicator type");
                        return null;
                    default:
                        int i5 = MagicImagePager.l;
                        return new vnj(magicImagePager);
                }
            }
        });
        e230 e230Var = new e230();
        this.f = e230Var;
        final byte b3 = 1;
        this.g = myh.b(new Function0(this) { // from class: tnj
            public final /* synthetic */ MagicImagePager c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                MagicImagePager magicImagePager = this.c;
                switch (b4) {
                    case 0:
                        int i2 = MagicImagePager.l;
                        View viewFindViewById = magicImagePager.findViewById(R.id.gradient);
                        if (viewFindViewById == null) {
                            viewFindViewById = null;
                        }
                        if (viewFindViewById != null) {
                            return viewFindViewById;
                        }
                        k530.l("unexpected view type");
                        return null;
                    case 1:
                        int i3 = MagicImagePager.l;
                        View viewFindViewById2 = magicImagePager.findViewById(R.id.imagePager);
                        RecyclerView recyclerView = viewFindViewById2 instanceof RecyclerView ? (RecyclerView) viewFindViewById2 : null;
                        if (recyclerView != null) {
                            return recyclerView;
                        }
                        k530.l("unexpected recyclerview type");
                        return null;
                    case 2:
                        int i4 = MagicImagePager.l;
                        View viewFindViewById3 = magicImagePager.findViewById(R.id.imagePagerIndicator);
                        ScrollingPagerIndicator scrollingPagerIndicator = viewFindViewById3 instanceof ScrollingPagerIndicator ? (ScrollingPagerIndicator) viewFindViewById3 : null;
                        if (scrollingPagerIndicator != null) {
                            return scrollingPagerIndicator;
                        }
                        k530.l("unexpected pager indicator type");
                        return null;
                    default:
                        int i5 = MagicImagePager.l;
                        return new vnj(magicImagePager);
                }
            }
        });
        this.h = myh.b(new Function0(this) { // from class: tnj
            public final /* synthetic */ MagicImagePager c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b;
                MagicImagePager magicImagePager = this.c;
                switch (b4) {
                    case 0:
                        int i2 = MagicImagePager.l;
                        View viewFindViewById = magicImagePager.findViewById(R.id.gradient);
                        if (viewFindViewById == null) {
                            viewFindViewById = null;
                        }
                        if (viewFindViewById != null) {
                            return viewFindViewById;
                        }
                        k530.l("unexpected view type");
                        return null;
                    case 1:
                        int i3 = MagicImagePager.l;
                        View viewFindViewById2 = magicImagePager.findViewById(R.id.imagePager);
                        RecyclerView recyclerView = viewFindViewById2 instanceof RecyclerView ? (RecyclerView) viewFindViewById2 : null;
                        if (recyclerView != null) {
                            return recyclerView;
                        }
                        k530.l("unexpected recyclerview type");
                        return null;
                    case 2:
                        int i4 = MagicImagePager.l;
                        View viewFindViewById3 = magicImagePager.findViewById(R.id.imagePagerIndicator);
                        ScrollingPagerIndicator scrollingPagerIndicator = viewFindViewById3 instanceof ScrollingPagerIndicator ? (ScrollingPagerIndicator) viewFindViewById3 : null;
                        if (scrollingPagerIndicator != null) {
                            return scrollingPagerIndicator;
                        }
                        k530.l("unexpected pager indicator type");
                        return null;
                    default:
                        int i5 = MagicImagePager.l;
                        return new vnj(magicImagePager);
                }
            }
        });
        final byte b4 = 3;
        this.i = myh.b(new Function0(this) { // from class: tnj
            public final /* synthetic */ MagicImagePager c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                MagicImagePager magicImagePager = this.c;
                switch (b5) {
                    case 0:
                        int i2 = MagicImagePager.l;
                        View viewFindViewById = magicImagePager.findViewById(R.id.gradient);
                        if (viewFindViewById == null) {
                            viewFindViewById = null;
                        }
                        if (viewFindViewById != null) {
                            return viewFindViewById;
                        }
                        k530.l("unexpected view type");
                        return null;
                    case 1:
                        int i3 = MagicImagePager.l;
                        View viewFindViewById2 = magicImagePager.findViewById(R.id.imagePager);
                        RecyclerView recyclerView = viewFindViewById2 instanceof RecyclerView ? (RecyclerView) viewFindViewById2 : null;
                        if (recyclerView != null) {
                            return recyclerView;
                        }
                        k530.l("unexpected recyclerview type");
                        return null;
                    case 2:
                        int i4 = MagicImagePager.l;
                        View viewFindViewById3 = magicImagePager.findViewById(R.id.imagePagerIndicator);
                        ScrollingPagerIndicator scrollingPagerIndicator = viewFindViewById3 instanceof ScrollingPagerIndicator ? (ScrollingPagerIndicator) viewFindViewById3 : null;
                        if (scrollingPagerIndicator != null) {
                            return scrollingPagerIndicator;
                        }
                        k530.l("unexpected pager indicator type");
                        return null;
                    default:
                        int i5 = MagicImagePager.l;
                        return new vnj(magicImagePager);
                }
            }
        });
        this.k = new d(this, b);
        Context context2 = getContext();
        context2.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        layoutInflaterFrom.getClass();
        layoutInflaterFrom.inflate(R.layout.image_pager_layout, (ViewGroup) this, true).getClass();
        RecyclerView imagePager = getImagePager();
        imagePager.setNestedScrollingEnabled(false);
        imagePager.setLayoutManager(new LinearLayoutManager(context, 0, false));
        imagePager.setAdapter(getImageAdapter());
        ScrollingPagerIndicator pagerIndicator = getPagerIndicator();
        RecyclerView imagePager2 = getImagePager();
        pagerIndicator.getClass();
        pagerIndicator.b(imagePager2, new il8());
        e230Var.a(getImagePager());
        View gradient = getGradient();
        GradientDrawable gradientDrawable = new GradientDrawable();
        mx8 mx8Var = zfx.a;
        int iA = c19.d.b.a(context);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable.setColors(new int[]{r05.d(iA, 102), r05.d(iA, 0)});
        gradient.setBackground(gradientDrawable);
    }

    private final vnj getImageAdapter() {
        return (vnj) this.i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getImagePager() {
        return (RecyclerView) this.g.getValue();
    }

    private final ScrollingPagerIndicator getPagerIndicator() {
        return (ScrollingPagerIndicator) this.h.getValue();
    }

    public final void b(l8i l8iVar) {
        l8iVar.getClass();
        RecyclerView imagePager = getImagePager();
        mks mksVar = this.j;
        if (mksVar == null) {
            Intrinsics.l("scrollListener");
            throw null;
        }
        imagePager.h0(mksVar);
        l8iVar.getLifecycle().c(this.k);
    }

    public final int getCurrentItem() {
        View viewD = this.f.d(getImagePager().getLayoutManager());
        if (viewD == null) {
            return -1;
        }
        Integer numValueOf = getImagePager().getLayoutManager() != null ? Integer.valueOf(e.O(viewD)) : null;
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    public final View getGradient() {
        return (View) this.e.getValue();
    }

    public final Function2<ImageView, Integer, Unit> getMagicImagePagerLoader() {
        return this.c;
    }

    public final int getNumImages() {
        return this.b;
    }

    public final Function1<Integer, Unit> getOnItemClickedListener() {
        return this.d;
    }

    public final void setCurrentItem(int i) {
        if (i >= this.b || i < 0) {
            k530.l(rr4.h(i, " is not a valid index"));
        } else {
            getImagePager().m0(i);
        }
    }

    public final void setMagicImagePagerLoader(Function2<? super ImageView, ? super Integer, Unit> function2) {
        this.c = function2;
        getImageAdapter().notifyDataSetChanged();
    }

    public final void setNumImages(int i) {
        if (this.b != 0) {
            getImagePager().m0(0);
        }
        getGradient().setVisibility(i > 1 ? 0 : 8);
        this.b = i;
        getImageAdapter().notifyDataSetChanged();
    }

    public final void setOnItemClickedListener(Function1<? super Integer, Unit> function1) {
        this.d = function1;
        getImageAdapter().notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MagicImagePager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MagicImagePager(Context context) {
        this(context, null, 6);
        context.getClass();
    }
}
