package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;
import com.qazaqtour.magicimagepager.MagicImagePager;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xrj extends vb3 {
    public final ksj e;
    public final boolean f;
    public final l8i g;
    public final prj h;
    public final asj i;
    public final e30 j;
    public final we6 k;
    public final boolean l;

    /* JADX WARN: Illegal instructions before constructor call */
    public xrj(ksj ksjVar, boolean z, l8i l8iVar, prj prjVar, asj asjVar, e30 e30Var, we6 we6Var, boolean z2) {
        ksjVar.getClass();
        prjVar.getClass();
        asjVar.getClass();
        yrj yrjVar = ksjVar.a;
        long j = yrjVar.a;
        Long lValueOf = j <= 0 ? null : Long.valueOf(j);
        super(lValueOf != null ? lValueOf.longValue() : yrjVar.b);
        this.e = ksjVar;
        this.f = z;
        this.g = l8iVar;
        this.h = prjVar;
        this.i = asjVar;
        this.j = e30Var;
        this.k = we6Var;
        this.l = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        bsj bsjVar = (bsj) dj20Var;
        bsjVar.getClass();
        ImageView imageView = bsjVar.D;
        ksj ksjVar = this.e;
        bsjVar.u(ksjVar);
        MagicImagePager magicImagePager = bsjVar.x;
        byte b = 1;
        magicImagePager.setNumImages(this.l ? ksjVar.h.size() : 1);
        magicImagePager.setMagicImagePagerLoader(new voh(this, bsjVar, (byte) 15));
        magicImagePager.setOnItemClickedListener(new gzh(this, (byte) 23));
        q(bsjVar);
        MapDownloadIndicatorView mapDownloadIndicatorView = bsjVar.t;
        mapDownloadIndicatorView.d.h = 0;
        mapDownloadIndicatorView.setMapDownloadIndicatorListener(new kvf(this));
        yrj yrjVar = ksjVar.a;
        jb6 jb6Var = (jb6) this.i;
        jb6Var.getClass();
        ut3.l0(ln1.D0(ln1.R(jb6Var.b(yrjVar.b())), "MapCardGroupItem", "Error binding view", null, new gzh(bsjVar, (byte) 24), 4), this.g);
        bsjVar.y.setOnClickListener(new vrj(this, (byte) 2));
        ComposeView composeView = bsjVar.F;
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, 359533117, new wrj(this, 0 == true ? 1 : 0)));
        bsjVar.z.setOnClickListener(new vrj(this, 0 == true ? 1 : 0));
        Integer num = (Integer) yg8.i0(ksjVar.q);
        imageView.setSelected((num != null ? num.intValue() : 0) > 0);
        imageView.setOnClickListener(new vrj(this, b));
    }

    @Override // defpackage.ub3
    public final void c(dj20 dj20Var, int i, List list) {
        bsj bsjVar = (bsj) dj20Var;
        bsjVar.getClass();
        ImageView imageView = bsjVar.D;
        list.getClass();
        if (list.isEmpty()) {
            b(bsjVar, i);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof List) {
                arrayList.add(obj);
            }
        }
        for (srj srjVar : jz4.r(arrayList)) {
            if (srjVar != null) {
                if (srjVar instanceof qrj) {
                    imageView.getClass();
                    d0f.s(imageView);
                } else if (srjVar instanceof rrj) {
                    bsjVar.u(((rrj) srjVar).a);
                    imageView.setOnClickListener(new vrj(this, (byte) 1));
                }
            }
            k530.a();
            return;
        }
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        if (!(ub3Var instanceof xrj)) {
            return null;
        }
        xrj xrjVar = (xrj) ub3Var;
        if (xrjVar.c != this.c) {
            return null;
        }
        ksj ksjVar = xrjVar.e;
        ksj ksjVar2 = this.e;
        ksjVar2.getClass();
        ksjVar.getClass();
        y9a y9aVar = y9a.b;
        lvp lvpVar = ksjVar.q;
        lvp lvpVar2 = ksjVar2.q;
        boolean z = false;
        if ((lvpVar instanceof kvp) && (lvpVar2 instanceof kvp) && ((Number) ((kvp) lvpVar).a).intValue() != ((Number) ((kvp) lvpVar2).a).intValue()) {
            z = true;
        }
        return p45.w(p45.w(y9aVar, z, qrj.a), !ksjVar.equals(ksjVar2), new rrj(ksjVar));
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.map_card_layout;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        xrj xrjVar = ub3Var instanceof xrj ? (xrj) ub3Var : null;
        return Intrinsics.f(xrjVar != null ? xrjVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = bsj.H;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        bsj bsjVar = (bsj) ek20.c(null, view, R.layout.map_card_layout);
        s7j.U(bsjVar, this.g);
        return bsjVar;
    }

    public final void q(bsj bsjVar) {
        MaterialCardView materialCardView = bsjVar.A;
        boolean z = this.l;
        boolean z2 = true;
        ksj ksjVar = this.e;
        if (z && (ksjVar.h.size() > 1 || ksjVar.u != isj.Failure)) {
            z2 = false;
        }
        materialCardView.getClass();
        materialCardView.setVisibility((ksjVar.u != isj.Success || z2) ? 8 : 0);
        materialCardView.getClass();
        if (materialCardView.getVisibility() == 0) {
            ImageView imageView = bsjVar.u;
            imageView.getClass();
            jsj jsjVar = ksjVar.j;
            oy2.R(imageView, new String[]{jsjVar.a}, null, null, null, null, null, null, jsjVar.b, null, ksjVar.b, 1534);
        }
    }

    public final void r() {
        ksj ksjVar = this.e;
        boolean z = this.f;
        if (z) {
            this.k.b.I(ksjVar.a.b());
        } else {
            prj.f(this.h, ksjVar.a, z, 4);
        }
    }
}
