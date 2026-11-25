package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.feed.models.a;
import com.alltrails.alltrails.ui.BaseFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u6q extends vb3 {
    public static final /* synthetic */ int n = 0;
    public final int e;
    public final ipc f;
    public final mnc g;
    public final a h;
    public final l8i i;
    public final int j;
    public final io6 k;
    public mks l;
    public e230 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6q(int i, ipc ipcVar, mnc mncVar, a aVar, l8i l8iVar, int i2, io6 io6Var) {
        super(ipcVar.a);
        mncVar.getClass();
        io6Var.getClass();
        this.e = i;
        this.f = ipcVar;
        this.g = mncVar;
        this.h = aVar;
        this.i = l8iVar;
        this.j = i2;
        this.k = io6Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        pmc pmcVar = (pmc) dj20Var;
        pmcVar.getClass();
        RecyclerView recyclerView = pmcVar.s;
        c adapter = recyclerView.getAdapter();
        w7f w7fVar = adapter instanceof w7f ? (w7f) adapter : null;
        if (w7fVar == null) {
            return;
        }
        ipc ipcVar = this.f;
        ea4 ea4Var = ipcVar.e;
        kpc kpcVar = ipcVar.d;
        ArrayList arrayList = ipcVar.c;
        if (ea4Var != null) {
            z0v.v(recyclerView, ea4Var);
        }
        mnc mncVar = this.g;
        BaseFragment baseFragment = mncVar.b;
        l8i viewLifecycleOwner = baseFragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        l8i viewLifecycleOwner2 = baseFragment.getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        zxm zxmVar = new zxm(w7iVarB, viewLifecycleOwner2);
        nks nksVar = nks.PHOTO_GALLERY;
        nksVar.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) zxmVar.d;
        Object bksVar = linkedHashMap.get(nksVar);
        if (bksVar == null) {
            bksVar = new bks();
            linkedHashMap.put(nksVar, bksVar);
        }
        recyclerView.setRecycledViewPool((bks) bksVar);
        List listF0 = CollectionsKt.F0(kpcVar.a, arrayList);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, listF0));
        int i2 = 0;
        for (Object obj : listF0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            arrayList2.add(new o7q(this.e, arrayList.size(), mf0.Photo, (hpc) obj, this.g, new wyp(1, this, u6q.class, "handleItemSelected", "handleItemSelected(I)V", 0, (byte) 3)));
            i2 = i3;
        }
        boolean z = arrayList.size() > arrayList2.size();
        jie jieVar = new jie(new gpc(this.c, R.drawable.circular_graytintlightdark_background), new wyp(1, this, u6q.class, "handleItemSelected", "handleItemSelected(I)V", 0, (byte) 4), mncVar.a());
        if (z) {
            arrayList2 = CollectionsKt.t0(arrayList2, jieVar);
        }
        w7fVar.l(arrayList2);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_photo_gallery;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        u6q u6qVar = ub3Var instanceof u6q ? (u6q) ub3Var : null;
        return Intrinsics.f(u6qVar != null ? u6qVar.f : null, this.f);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = pmc.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        pmc pmcVar = (pmc) ek20.c(null, view, R.layout.feed_photo_gallery);
        s7j.U(pmcVar, this.g.a());
        RecyclerView recyclerView = pmcVar.s;
        recyclerView.setAdapter(new w7f());
        recyclerView.setItemViewCacheSize(3);
        return pmcVar;
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        dj20 dj20Var = o8fVar.b;
        ArrayList arrayList = this.f.c;
        mnc mncVar = this.g;
        af0 af0Var = mncVar.p;
        wic wicVar = mncVar.i;
        l8i l8iVar = this.i;
        n0g n0gVar = new n0g(arrayList, this.h, af0Var, wicVar, this.j, vbh.B(l8iVar.getLifecycle()), this.k);
        e230 e230Var = new e230();
        this.m = e230Var;
        this.l = new mks(e230Var, n0gVar, false);
        pmc pmcVar = (pmc) dj20Var;
        e230Var.a(pmcVar.s);
        RecyclerView recyclerView = pmcVar.s;
        recyclerView.getClass();
        mks mksVar = this.l;
        if (mksVar != null) {
            c5q.K(l8iVar, mksVar, recyclerView);
        } else {
            Intrinsics.l("photoCarouselScrollListener");
            throw null;
        }
    }

    @Override // defpackage.ub3
    public final void o(o8f o8fVar) {
        RecyclerView recyclerView = ((pmc) o8fVar.b).s;
        mks mksVar = this.l;
        if (mksVar == null) {
            Intrinsics.l("photoCarouselScrollListener");
            throw null;
        }
        recyclerView.h0(mksVar);
        e230 e230Var = this.m;
        if (e230Var != null) {
            e230Var.a(null);
        } else {
            Intrinsics.l("snapHelper");
            throw null;
        }
    }
}
