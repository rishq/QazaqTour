package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.service.feed.models.a;
import com.alltrails.alltrails.ui.BaseFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jpd extends vb3 {
    public final cpc e;
    public final mnc f;
    public final a g;
    public final int h;
    public final ijb i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jpd(long j, cpc cpcVar, mnc mncVar, a aVar, int i, ijb ijbVar) {
        super(j);
        mncVar.getClass();
        this.e = cpcVar;
        this.f = mncVar;
        this.g = aVar;
        this.h = i;
        this.i = ijbVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        vjc vjcVar = (vjc) dj20Var;
        vjcVar.getClass();
        c adapter = vjcVar.s.getAdapter();
        w7f w7fVar = adapter instanceof w7f ? (w7f) adapter : null;
        if (w7fVar == null) {
            return;
        }
        wjc wjcVar = (wjc) vjcVar;
        wjcVar.v = this.e.c;
        synchronized (wjcVar) {
            wjcVar.y |= 1;
        }
        wjcVar.m(49);
        wjcVar.p();
        vjcVar.u.setOnClickListener(new go(this, (byte) 20));
        ArrayList arrayList = this.e.d;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            rjc rjcVar = (rjc) obj;
            long j = rjcVar.a;
            mnc mncVar = this.f;
            arrayList2.add(new npd(j, rjcVar, mncVar, mncVar.a(), this.g, this.h, i2));
            i2 = i3;
        }
        w7fVar.k(CollectionsKt.t0(arrayList2, new jie(new gpc(this.c, R.drawable.circular_primary_color), new ojd(this, (byte) 1), this.f.a())), true);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_follow_suggestion_carousel;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return false;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = vjc.w;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        vjc vjcVar = (vjc) ek20.c(null, view, R.layout.feed_follow_suggestion_carousel);
        mnc mncVar = this.f;
        s7j.U(vjcVar, mncVar.a());
        RecyclerView recyclerView = vjcVar.s;
        recyclerView.setAdapter(new w7f());
        BaseFragment baseFragment = mncVar.b;
        l8i viewLifecycleOwner = baseFragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        l8i viewLifecycleOwner2 = baseFragment.getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        zxm zxmVar = new zxm(w7iVarB, viewLifecycleOwner2);
        nks nksVar = nks.SUGGESTIONS;
        nksVar.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) zxmVar.d;
        Object bksVar = linkedHashMap.get(nksVar);
        if (bksVar == null) {
            bksVar = new bks();
            linkedHashMap.put(nksVar, bksVar);
        }
        recyclerView.setRecycledViewPool((bks) bksVar);
        return vjcVar;
    }
}
