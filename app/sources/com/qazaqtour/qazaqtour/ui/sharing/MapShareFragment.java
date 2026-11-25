package com.qazaqtour.qazaqtour.ui.sharing;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.qazaqtour.qazaqtour.R;
import defpackage.a10;
import defpackage.a8k;
import defpackage.aaj;
import defpackage.al5;
import defpackage.api;
import defpackage.b40;
import defpackage.ba20;
import defpackage.bbk;
import defpackage.bfw;
import defpackage.c8k;
import defpackage.cn1;
import defpackage.ehn;
import defpackage.fbu;
import defpackage.gif;
import defpackage.hm2;
import defpackage.ia30;
import defpackage.jc8;
import defpackage.k530;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.m00;
import defpackage.moi;
import defpackage.nn1;
import defpackage.o1;
import defpackage.o63;
import defpackage.obq;
import defpackage.oy2;
import defpackage.p5w;
import defpackage.pd00;
import defpackage.q0b;
import defpackage.qgn;
import defpackage.qhn;
import defpackage.r3j;
import defpackage.r63;
import defpackage.r76;
import defpackage.sfk;
import defpackage.t8k;
import defpackage.tvu;
import defpackage.vbh;
import defpackage.vf3;
import defpackage.vnh;
import defpackage.y;
import defpackage.yak;
import defpackage.ys0;
import defpackage.zak;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/sharing/MapShareFragment;", "Lcom/qazaqtour/qazaqtour/ui/sharing/BaseShareFragment;", "", "<init>", "()V", "iaj", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapShareFragment extends BaseShareFragment {
    public static final /* synthetic */ int E = 0;
    public long A;
    public b40 B;
    public Bitmap C;
    public ArrayList D;
    public sfk s;
    public t8k t;
    public ba20 u;
    public hm2 v;
    public ia30 w;
    public long x;
    public Long y;
    public c8k z;

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    @Override // com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment
    public final void b0(boolean z) {
        ln1.f0(nn1.H(this), null, null, new a10((Object) this, z, (Continuation) null, (byte) 7), 3);
    }

    @Override // com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment
    /* JADX INFO: renamed from: f0, reason: from getter */
    public final long getX() {
        return this.x;
    }

    @Override // com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment
    public final ys0 g0() {
        b40 b40Var = this.B;
        return Intrinsics.f(b40Var != null ? b40Var.getPresentationType() : null, "track") ? ys0.Activity : ys0.Map;
    }

    @Override // com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment
    public final bfw i0() {
        p5w p5wVar = this.g;
        if (p5wVar != null) {
            return p5wVar.X(this.x, this.l);
        }
        Intrinsics.l("sharingWorker");
        throw null;
    }

    @Override // com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment
    public final void o0() {
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new bbk(this, null), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("PHOTO_LOCAL_ID")) {
            return;
        }
        this.A = bundle.getLong("PHOTO_LOCAL_ID", 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.x = arguments != null ? arguments.getLong("MAP_REMOTE_ID") : 0L;
        Bundle arguments2 = getArguments();
        this.A = arguments2 != null ? arguments2.getLong("PHOTO_LOCAL_ID", 0L) : 0L;
    }

    @Override // com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.z = new c8k(this, this);
        h0().h.setAdapter(s0());
        u0();
        setHasOptionsMenu(true);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.space_24);
        CardView cardView = h0().g;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams == null) {
            k530.j("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return null;
        }
        r76 r76Var = (r76) layoutParams;
        r76Var.G = "1:1";
        int i = ((ViewGroup.MarginLayoutParams) r76Var).topMargin;
        int i2 = ((ViewGroup.MarginLayoutParams) r76Var).bottomMargin;
        r76Var.setMarginStart(dimensionPixelOffset);
        ((ViewGroup.MarginLayoutParams) r76Var).topMargin = i;
        r76Var.setMarginEnd(dimensionPixelOffset);
        ((ViewGroup.MarginLayoutParams) r76Var).bottomMargin = i2;
        cardView.setLayoutParams(r76Var);
        ba20 ba20Var = this.u;
        if (ba20Var == null) {
            Intrinsics.l("userWorker");
            throw null;
        }
        hm2 hm2Var = this.v;
        if (hm2Var == null) {
            Intrinsics.l("authenticationManager");
            throw null;
        }
        ehn ehnVarW = ba20Var.c0(hm2Var.k.p()).E(tvu.a).w(tvu.e);
        vnh vnhVar = new vnh(new moi(new r3j(this), (byte) 12), cn1.g, cn1.e);
        ehnVarW.b(vnhVar);
        al5 al5Var = this.p;
        al5Var.getClass();
        al5Var.a(vnhVar);
        return viewOnCreateView;
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ia30 ia30Var = this.w;
        if (ia30Var != null) {
            if (ia30Var != null) {
                ia30Var.a();
            }
            this.w = null;
        }
    }

    @Override // com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ia30 ia30Var = this.w;
        if (ia30Var == null) {
            sfk sfkVar = this.s;
            if (sfkVar == null) {
                Intrinsics.l("mapWorker");
                throw null;
            }
            ia30Var = new ia30(sfkVar, new yak(this), new moi(this, HttpConstants.CR), null);
            this.w = ia30Var;
        }
        ia30Var.c();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        Long l = this.y;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue != 0) {
                bundle.putLong("PHOTO_LOCAL_ID", jLongValue);
            }
        }
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        getChildFragmentManager().k0(getViewLifecycleOwner(), new yak(this));
    }

    public final void q0() {
        List<a8k> mapPhotos;
        List<a8k> mapPhotos2;
        a8k a8kVar;
        long j = this.A;
        if (j != 0) {
            w0(0L, j);
            this.A = 0L;
            return;
        }
        b40 b40Var = this.B;
        if (b40Var == null || (mapPhotos = b40Var.getMapPhotos()) == null || mapPhotos.isEmpty()) {
            if (this.C != null) {
                w0(0L, -1L);
            }
        } else {
            b40 b40Var2 = this.B;
            if (b40Var2 == null || (mapPhotos2 = b40Var2.getMapPhotos()) == null || (a8kVar = mapPhotos2.get(0)) == null) {
                return;
            }
            w0(0L, a8kVar.getLocalId());
        }
    }

    public final void r0() {
        ArrayList arrayList;
        this.D = new ArrayList();
        if (this.C != null) {
            a8k a8kVar = new a8k();
            a8kVar.setLocalId(-1L);
            a8kVar.setRemoteId(-1L);
            ArrayList arrayList2 = this.D;
            if (arrayList2 != null) {
                arrayList2.add(a8kVar);
            }
        }
        b40 b40Var = this.B;
        List<a8k> mapPhotos = b40Var != null ? b40Var.getMapPhotos() : null;
        if (mapPhotos != null && (arrayList = this.D) != null) {
            arrayList.addAll(mapPhotos);
        }
        c8k c8kVarS0 = s0();
        ArrayList arrayList3 = this.D;
        if (arrayList3 == null) {
            return;
        }
        c8kVarS0.q(arrayList3);
        Long l = this.y;
        if (l != null) {
            s0().p(l.longValue());
        }
    }

    public final c8k s0() {
        c8k c8kVar = this.z;
        if (c8kVar != null) {
            return c8kVar;
        }
        Intrinsics.l("photoAdapter");
        throw null;
    }

    public final void t0(long j) {
        ArrayList arrayList;
        List<a8k> mapPhotos;
        if (j == -1) {
            this.C = null;
        }
        b40 b40Var = this.B;
        if (b40Var != null) {
            if (b40Var == null || (mapPhotos = b40Var.getMapPhotos()) == null) {
                arrayList = new ArrayList();
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : mapPhotos) {
                    if (((a8k) obj).getRemoteId() != j) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList2);
            }
            b40Var.setMapPhotos(arrayList);
        }
        r0();
    }

    public final void u0() {
        al5 al5VarW = W();
        sfk sfkVar = this.s;
        if (sfkVar == null) {
            Intrinsics.l("mapWorker");
            throw null;
        }
        vf3 vf3VarF0 = sfkVar.f0(this.x);
        q0b q0bVar = tvu.a;
        qhn qhnVarE = vf3VarF0.E(q0bVar);
        gif gifVar = tvu.e;
        ehn ehnVarW = qhnVarE.w(gifVar);
        r63 r63Var = r63.Images;
        y.e("BaseShareFragment", "New share requirement: " + r63Var);
        this.m.add(r63Var);
        p0();
        al5VarW.a(cn1.k0(ehnVarW.n(new o63(this, r63Var, (byte) 0)).o(new m00(new o1(this, r63Var, (byte) 21), (byte) 5)), new zak(this, (byte) 1), null, new aaj(this, (byte) 22), 2));
        if (this.C == null) {
            al5 al5VarW2 = W();
            p5w p5wVar = this.g;
            if (p5wVar == null) {
                Intrinsics.l("sharingWorker");
                throw null;
            }
            al5VarW2.a(cn1.h0(a0(p5wVar.Z(this.x, this.l).l(q0bVar).g(gifVar), r63.StaticMap), new aaj(this, (byte) 24), new aaj(this, (byte) 23)));
        }
    }

    public final void v0(long j) {
        p0();
        al5 al5VarW = W();
        p5w p5wVar = this.g;
        if (p5wVar == null) {
            Intrinsics.l("sharingWorker");
            throw null;
        }
        al5VarW.a(cn1.h0(p5wVar.Y(this.x, j).l(tvu.a).g(tvu.e), new aaj(this, (byte) 26), new aaj(this, (byte) 25)));
    }

    public final void w0(long j, long j2) {
        List<a8k> mapPhotos;
        String localPath;
        StringBuilder sbP = fbu.p(j, "showMapPhoto ", " - ");
        sbP.append(j2);
        y.e("MapShareFragment", sbP.toString());
        this.y = Long.valueOf(j2);
        s0().p(j2);
        if (j2 == -1) {
            Bitmap bitmap = this.C;
            if (bitmap != null) {
                try {
                    h0().b.setImageBitmap(bitmap);
                    return;
                } catch (IllegalStateException e) {
                    y.b("MapShareFragment", "binding no longer available", e);
                    return;
                }
            }
            return;
        }
        b40 b40Var = this.B;
        if (b40Var == null || (mapPhotos = b40Var.getMapPhotos()) == null) {
            mapPhotos = Collections.EMPTY_LIST;
        }
        a8k a8kVar = (a8k) qgn.t(mapPhotos).q(new api(new jc8(j2, (byte) 22), (byte) 17)).e(null);
        if (a8kVar == null || a8kVar.getTrailPhoto() == null) {
            return;
        }
        String strC = obq.c(a8kVar.getTrailPhoto(), requireContext());
        pd00 trailPhoto = a8kVar.getTrailPhoto();
        if (trailPhoto == null || (localPath = trailPhoto.getLocalPath()) == null) {
            return;
        }
        if (TextUtils.isEmpty(localPath)) {
            if (strC != null) {
                oy2.R(h0().b, new String[]{strC}, null, null, null, null, null, null, null, null, null, 4094);
                return;
            }
            return;
        }
        File file = new File(localPath);
        ImageView imageView = h0().b;
        if (file.exists() && file.canRead()) {
            oy2.P(imageView, file, null, null, null, 30);
        } else if (strC != null) {
            oy2.R(imageView, new String[]{strC}, null, null, null, null, null, null, null, null, null, 4094);
        }
    }
}
