package com.qazaqtour.qazaqtour.ui.map;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;
import com.qazaqtour.model.MapIdentifier;
import defpackage.c9i;
import defpackage.eyj;
import defpackage.fyj;
import defpackage.go;
import defpackage.hvr;
import defpackage.hyj;
import defpackage.i1k;
import defpackage.iyj;
import defpackage.jyj;
import defpackage.kyj;
import defpackage.l8i;
import defpackage.lyj;
import defpackage.myh;
import defpackage.myj;
import defpackage.nyj;
import defpackage.oyj;
import defpackage.pyj;
import defpackage.r3j;
import defpackage.rjd;
import defpackage.rk20;
import defpackage.s0k;
import defpackage.sk20;
import defpackage.v2y;
import defpackage.vke;
import defpackage.vs6;
import defpackage.vzd;
import defpackage.xlj;
import defpackage.ylj;
import defpackage.zkj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class MapDownloadIndicatorView extends FrameLayout {
    public static final /* synthetic */ int n = 0;
    public final l8i b;
    public final v2y c;
    public final lyj d;
    public pyj e;
    public final v2y f;
    public final v2y g;
    public final v2y h;
    public final v2y i;
    public kyj j;
    public MapIdentifier k;
    public List l;
    public Map m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapDownloadIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context.getClass();
        final byte b = 0;
        Context context2 = getContext();
        context2.getClass();
        l8i l8iVarQ = vzd.q(context2);
        this.b = l8iVarQ;
        this.c = myh.b(new Function0(this) { // from class: byj
            public final /* synthetic */ MapDownloadIndicatorView c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                switch (b2) {
                    case 0:
                        int i = MapDownloadIndicatorView.n;
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mapDownloadIndicatorView.getContext());
                        int i2 = rk20.x;
                        return (rk20) z68.c(layoutInflaterFrom, R.layout.view_indicator_download_map, mapDownloadIndicatorView, true);
                    case 1:
                        return MapDownloadIndicatorView.a(mapDownloadIndicatorView);
                    case 2:
                        return MapDownloadIndicatorView.c(mapDownloadIndicatorView);
                    case 3:
                        return MapDownloadIndicatorView.b(mapDownloadIndicatorView);
                    default:
                        return MapDownloadIndicatorView.f(mapDownloadIndicatorView);
                }
            }
        });
        lyj lyjVar = new lyj(this);
        this.d = lyjVar;
        final byte b2 = 1;
        this.f = myh.b(new Function0(this) { // from class: byj
            public final /* synthetic */ MapDownloadIndicatorView c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                switch (b3) {
                    case 0:
                        int i = MapDownloadIndicatorView.n;
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mapDownloadIndicatorView.getContext());
                        int i2 = rk20.x;
                        return (rk20) z68.c(layoutInflaterFrom, R.layout.view_indicator_download_map, mapDownloadIndicatorView, true);
                    case 1:
                        return MapDownloadIndicatorView.a(mapDownloadIndicatorView);
                    case 2:
                        return MapDownloadIndicatorView.c(mapDownloadIndicatorView);
                    case 3:
                        return MapDownloadIndicatorView.b(mapDownloadIndicatorView);
                    default:
                        return MapDownloadIndicatorView.f(mapDownloadIndicatorView);
                }
            }
        });
        final byte b3 = 2;
        this.g = myh.b(new Function0(this) { // from class: byj
            public final /* synthetic */ MapDownloadIndicatorView c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                switch (b4) {
                    case 0:
                        int i = MapDownloadIndicatorView.n;
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mapDownloadIndicatorView.getContext());
                        int i2 = rk20.x;
                        return (rk20) z68.c(layoutInflaterFrom, R.layout.view_indicator_download_map, mapDownloadIndicatorView, true);
                    case 1:
                        return MapDownloadIndicatorView.a(mapDownloadIndicatorView);
                    case 2:
                        return MapDownloadIndicatorView.c(mapDownloadIndicatorView);
                    case 3:
                        return MapDownloadIndicatorView.b(mapDownloadIndicatorView);
                    default:
                        return MapDownloadIndicatorView.f(mapDownloadIndicatorView);
                }
            }
        });
        final byte b4 = 3;
        this.h = myh.b(new Function0(this) { // from class: byj
            public final /* synthetic */ MapDownloadIndicatorView c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                switch (b5) {
                    case 0:
                        int i = MapDownloadIndicatorView.n;
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mapDownloadIndicatorView.getContext());
                        int i2 = rk20.x;
                        return (rk20) z68.c(layoutInflaterFrom, R.layout.view_indicator_download_map, mapDownloadIndicatorView, true);
                    case 1:
                        return MapDownloadIndicatorView.a(mapDownloadIndicatorView);
                    case 2:
                        return MapDownloadIndicatorView.c(mapDownloadIndicatorView);
                    case 3:
                        return MapDownloadIndicatorView.b(mapDownloadIndicatorView);
                    default:
                        return MapDownloadIndicatorView.f(mapDownloadIndicatorView);
                }
            }
        });
        final byte b5 = 4;
        this.i = myh.b(new Function0(this) { // from class: byj
            public final /* synthetic */ MapDownloadIndicatorView c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                switch (b6) {
                    case 0:
                        int i = MapDownloadIndicatorView.n;
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mapDownloadIndicatorView.getContext());
                        int i2 = rk20.x;
                        return (rk20) z68.c(layoutInflaterFrom, R.layout.view_indicator_download_map, mapDownloadIndicatorView, true);
                    case 1:
                        return MapDownloadIndicatorView.a(mapDownloadIndicatorView);
                    case 2:
                        return MapDownloadIndicatorView.c(mapDownloadIndicatorView);
                    case 3:
                        return MapDownloadIndicatorView.b(mapDownloadIndicatorView);
                    default:
                        return MapDownloadIndicatorView.f(mapDownloadIndicatorView);
                }
            }
        });
        this.j = hyj.d;
        if (isInEditMode()) {
            return;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hvr.a);
            typedArrayObtainStyledAttributes.getClass();
            typedArrayObtainStyledAttributes.recycle();
        }
        byte b6 = 17;
        setForegroundGravity(17);
        getBinding().s(l8iVarQ);
        sk20 sk20Var = (sk20) getBinding();
        sk20Var.w = lyjVar;
        synchronized (sk20Var) {
            sk20Var.z |= 16;
        }
        sk20Var.m(3);
        sk20Var.p();
        getImageError().setVisibility(4);
        getAnimSpinnerLoading().setVisibility(4);
        getAnimDownloadSuccess().setVisibility(4);
        setOnClickListener(new go(this, (byte) 26));
        getAnimDownloadArrowDown().i.c.addListener(new rjd(new Function1(this) { // from class: cyj
            public final /* synthetic */ MapDownloadIndicatorView c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b7 = b2;
                MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                switch (b7) {
                    case 0:
                        return MapDownloadIndicatorView.i(mapDownloadIndicatorView, (kyj) obj);
                    case 1:
                        return MapDownloadIndicatorView.g(mapDownloadIndicatorView);
                    case 2:
                        int i = MapDownloadIndicatorView.n;
                        mapDownloadIndicatorView.j();
                        return Unit.a;
                    default:
                        int i2 = MapDownloadIndicatorView.n;
                        mapDownloadIndicatorView.post(new vke(mapDownloadIndicatorView, (byte) 10));
                        return Unit.a;
                }
            }
        }, b4));
        getAnimSpinnerLoading().setRepeatCount(-1);
        LottieAnimationView animDownloadSuccess = getAnimDownloadSuccess();
        animDownloadSuccess.setMaxProgress(0.12820514f);
        animDownloadSuccess.i.c.addListener(new rjd(new Function1(this) { // from class: cyj
            public final /* synthetic */ MapDownloadIndicatorView c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b7 = b3;
                MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                switch (b7) {
                    case 0:
                        return MapDownloadIndicatorView.i(mapDownloadIndicatorView, (kyj) obj);
                    case 1:
                        return MapDownloadIndicatorView.g(mapDownloadIndicatorView);
                    case 2:
                        int i = MapDownloadIndicatorView.n;
                        mapDownloadIndicatorView.j();
                        return Unit.a;
                    default:
                        int i2 = MapDownloadIndicatorView.n;
                        mapDownloadIndicatorView.post(new vke(mapDownloadIndicatorView, (byte) 10));
                        return Unit.a;
                }
            }
        }, b4));
        if (l8iVarQ != null) {
            lyjVar.d.e(l8iVarQ, new vs6(new r3j((byte) 18), (byte) 3));
            lyjVar.e.e(l8iVarQ, new vs6(new Function1(this) { // from class: cyj
                public final /* synthetic */ MapDownloadIndicatorView c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b7 = b4;
                    MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                    switch (b7) {
                        case 0:
                            return MapDownloadIndicatorView.i(mapDownloadIndicatorView, (kyj) obj);
                        case 1:
                            return MapDownloadIndicatorView.g(mapDownloadIndicatorView);
                        case 2:
                            int i = MapDownloadIndicatorView.n;
                            mapDownloadIndicatorView.j();
                            return Unit.a;
                        default:
                            int i2 = MapDownloadIndicatorView.n;
                            mapDownloadIndicatorView.post(new vke(mapDownloadIndicatorView, (byte) 10));
                            return Unit.a;
                    }
                }
            }, (byte) 3));
            lyjVar.f.e(l8iVarQ, new vs6(new r3j((byte) 16), (byte) 3));
            lyjVar.g.e(l8iVarQ, new vs6(new r3j(b6), (byte) 3));
            lyjVar.c.e(l8iVarQ, new vs6(new Function1(this) { // from class: cyj
                public final /* synthetic */ MapDownloadIndicatorView c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b7 = b;
                    MapDownloadIndicatorView mapDownloadIndicatorView = this.c;
                    switch (b7) {
                        case 0:
                            return MapDownloadIndicatorView.i(mapDownloadIndicatorView, (kyj) obj);
                        case 1:
                            return MapDownloadIndicatorView.g(mapDownloadIndicatorView);
                        case 2:
                            int i = MapDownloadIndicatorView.n;
                            mapDownloadIndicatorView.j();
                            return Unit.a;
                        default:
                            int i2 = MapDownloadIndicatorView.n;
                            mapDownloadIndicatorView.post(new vke(mapDownloadIndicatorView, (byte) 10));
                            return Unit.a;
                    }
                }
            }, (byte) 3));
        }
    }

    public static final LottieAnimationView a(MapDownloadIndicatorView mapDownloadIndicatorView) {
        return mapDownloadIndicatorView.getBinding().s;
    }

    public static final LottieAnimationView b(MapDownloadIndicatorView mapDownloadIndicatorView) {
        return mapDownloadIndicatorView.getBinding().t;
    }

    public static final LottieAnimationView c(MapDownloadIndicatorView mapDownloadIndicatorView) {
        return mapDownloadIndicatorView.getBinding().u;
    }

    public static final ImageView f(MapDownloadIndicatorView mapDownloadIndicatorView) {
        return mapDownloadIndicatorView.getBinding().v;
    }

    public static final Unit g(MapDownloadIndicatorView mapDownloadIndicatorView) {
        lyj lyjVar = mapDownloadIndicatorView.d;
        oyj oyjVar = (oyj) lyjVar.a.d();
        if ((oyjVar instanceof nyj) || Intrinsics.f(oyjVar, myj.a)) {
            lyjVar.b.k(oyjVar.a(true));
        }
        mapDownloadIndicatorView.getAnimDownloadArrowDown().setProgress(0.0f);
        return Unit.a;
    }

    private final LottieAnimationView getAnimDownloadArrowDown() {
        return (LottieAnimationView) this.f.getValue();
    }

    private final LottieAnimationView getAnimDownloadSuccess() {
        return (LottieAnimationView) this.h.getValue();
    }

    private final LottieAnimationView getAnimSpinnerLoading() {
        return (LottieAnimationView) this.g.getValue();
    }

    private final rk20 getBinding() {
        return (rk20) this.c.getValue();
    }

    private final float getDownloadProgressPercentage() {
        List list = this.l;
        Map map = this.m;
        if (map == null) {
            return 0.0f;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            s0k s0kVar = null;
            Object obj = null;
            if (list != null) {
                for (Object obj2 : list) {
                    if (c.n(((s0k) obj2).c, ((i1k) entry.getValue()).b, true)) {
                        obj = obj2;
                        break;
                    }
                }
                s0kVar = (s0k) obj;
            }
            if (s0kVar != null && s0kVar.d != 2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((i1k) ((Map.Entry) it.next()).getValue()).a());
        }
        return (float) CollectionsKt.L(arrayList);
    }

    private final ImageView getImageError() {
        return (ImageView) this.i.getValue();
    }

    public static final void h(MapDownloadIndicatorView mapDownloadIndicatorView) {
        LottieAnimationView animSpinnerLoading = mapDownloadIndicatorView.getAnimSpinnerLoading();
        animSpinnerLoading.m = false;
        animSpinnerLoading.o.add(zkj.PLAY_OPTION);
        ylj yljVar = animSpinnerLoading.i;
        yljVar.h.clear();
        yljVar.c.cancel();
        if (yljVar.isVisible()) {
            return;
        }
        yljVar.g = xlj.NONE;
    }

    public static final Unit i(MapDownloadIndicatorView mapDownloadIndicatorView, kyj kyjVar) {
        kyjVar.getClass();
        mapDownloadIndicatorView.getAnimDownloadSuccess().setMaxProgress(kyjVar.a());
        if ((kyjVar instanceof iyj) || kyjVar.equals(fyj.d)) {
            if (mapDownloadIndicatorView.j instanceof iyj) {
                mapDownloadIndicatorView.j();
            } else {
                mapDownloadIndicatorView.getAnimDownloadSuccess().setProgress(kyjVar.a());
            }
        } else if (((Boolean) kyjVar.a.getValue()).booleanValue()) {
            mapDownloadIndicatorView.post(new c9i(mapDownloadIndicatorView, kyjVar, (byte) 4));
        }
        mapDownloadIndicatorView.j = kyjVar;
        return Unit.a;
    }

    public final void d(MapIdentifier mapIdentifier, List list, Map map) {
        int size;
        int size2;
        mapIdentifier.getClass();
        this.k = mapIdentifier;
        this.l = list;
        this.m = map;
        int size3 = 0;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((s0k) obj).d == 0) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        List list2 = this.l;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                int i = ((s0k) obj2).d;
                if (i == 2 || i == 1) {
                    arrayList2.add(obj2);
                }
            }
            size2 = arrayList2.size();
        } else {
            size2 = 0;
        }
        List list3 = this.l;
        if (list3 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list3) {
                if (((s0k) obj3).d == 3) {
                    arrayList3.add(obj3);
                }
            }
            size3 = arrayList3.size();
        }
        lyj lyjVar = this.d;
        if (size > 0) {
            nyj nyjVar = new nyj(getDownloadProgressPercentage());
            lyjVar.getClass();
            lyjVar.a.k(nyjVar);
        } else if (size3 > 0) {
            myj myjVar = myj.b;
            lyjVar.getClass();
            lyjVar.a.k(myjVar);
        } else if (size2 > 0) {
            myj myjVar2 = myj.a;
            lyjVar.getClass();
            lyjVar.a.k(myjVar2);
        } else {
            myj myjVar3 = myj.c;
            lyjVar.getClass();
            lyjVar.a.k(myjVar3);
        }
    }

    public final LottieAnimationView e(kyj kyjVar) {
        if (Intrinsics.f(kyjVar, hyj.d) || Intrinsics.f(kyjVar, eyj.d)) {
            return getAnimDownloadArrowDown();
        }
        if (Intrinsics.f(kyjVar, jyj.d)) {
            return getAnimSpinnerLoading();
        }
        if ((kyjVar instanceof iyj) || Intrinsics.f(kyjVar, fyj.d)) {
            return getAnimDownloadSuccess();
        }
        return null;
    }

    public final l8i getLifecycleOwner() {
        return this.b;
    }

    public final pyj getMapDownloadIndicatorListener() {
        return this.e;
    }

    public final void j() {
        kyj kyjVar = (kyj) this.d.c.d();
        float fA = kyjVar != null ? kyjVar.a() : 0.12820514f;
        LottieAnimationView animDownloadSuccess = getAnimDownloadSuccess();
        boolean z = animDownloadSuccess.getMaxFrame() - ((float) animDownloadSuccess.getFrame()) > 1.0f || fA == 1.0f;
        boolean z2 = animDownloadSuccess.getProgress() == 1.0f;
        if (z && !z2) {
            animDownloadSuccess.post(new vke(animDownloadSuccess, (byte) 11));
        }
        if (z2) {
            animDownloadSuccess.performHapticFeedback(1);
        }
    }

    public final void setMapDownloadIndicatorListener(pyj pyjVar) {
        this.e = pyjVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapDownloadIndicatorView(Context context) {
        this(context, null);
        context.getClass();
    }
}
