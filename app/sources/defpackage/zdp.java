package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zdp extends bl20 implements s9e {
    public final spu c;
    public final qbe d;
    public final jae e;
    public final lce f;
    public final odp g;
    public final l18 h;
    public final e6x i;
    public final String j;
    public final g1s k;

    public zdp(spu spuVar, qbe qbeVar, jae jaeVar, lce lceVar, lw2 lw2Var, odp odpVar, l18 l18Var) {
        ycd d1oVar;
        qbeVar.getClass();
        jaeVar.getClass();
        lceVar.getClass();
        lw2Var.getClass();
        odpVar.getClass();
        l18Var.getClass();
        this.c = spuVar;
        this.d = qbeVar;
        this.e = jaeVar;
        this.f = lceVar;
        this.g = odpVar;
        this.h = l18Var;
        zt9 zt9Var = spuVar.b;
        Integer num = (Integer) zt9Var.h("CurrentTabIndexKey");
        e6x e6xVarO = al6.O(Integer.valueOf(num != null ? num.intValue() : 0));
        this.i = e6xVarO;
        Continuation continuation = null;
        if (B6().isEmpty()) {
            rwj rwjVar = new rwj(oo3.s(lw2Var.a), (byte) 14);
            vu9 vu9Var = wu9.c;
            d1oVar = new d1o(new xdd(new w8b(new gv6(new udd(bb20.H0(5000L, cv9.MILLISECONDS), rwjVar, null), (byte) 1), (byte) 1), new dwk(3, null, (byte) 2), (byte) 1), this, (byte) 12);
        } else {
            tfg tfgVarE6 = E6(B6());
            int iIndexOf = B6().indexOf(C6());
            d1oVar = new gv6(new Pair(tfgVarE6, Integer.valueOf(iIndexOf >= 0 ? iIndexOf : 0)), (byte) 2);
        }
        this.j = (String) zt9Var.h("startingPhotoUrlArg");
        this.k = oo3.U(ut3.g0(d1oVar, e6xVarO, qbeVar.c, new ydp(4, null)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), null);
        uq50.O(new ced(e6xVarO, new go3(this, continuation, (byte) 10), (byte) 2), a930.G(this));
    }

    public final List B6() {
        spu spuVar = this.c;
        spuVar.getClass();
        List list = (List) spuVar.b.h("AvailableGalleriesKey");
        if (list == null) {
            return y9a.b;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(ece.valueOf((String) it.next()));
        }
        return arrayList;
    }

    public final ece C6() {
        Object next;
        spu spuVar = this.c;
        spuVar.getClass();
        String str = (String) spuVar.b.h("initialTabArg");
        if (str != null) {
            Iterator<E> it = ece.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((ece) next).name(), str));
            ece eceVar = (ece) next;
            if (eceVar != null) {
                return eceVar;
            }
        }
        k530.f("Initial tab is required");
        return null;
    }

    public final long D6() {
        spu spuVar = this.c;
        spuVar.getClass();
        Long l = (Long) spuVar.b.h("parkIdArg");
        if (l != null) {
            return l.longValue();
        }
        k530.f("Park id is required");
        return 0L;
    }

    public final tfg E6(List list) {
        ibe ibeVar;
        vei veiVarB = a.b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i = tdp.a[((ece) it.next()).ordinal()];
            if (i == 1) {
                ibeVar = new ibe(new bpy(R.string.gallery_segment_control_latest), "latest_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Latest", new c8e(D6()), sae.c, null, false, 96);
            } else if (i == 2) {
                ibeVar = new ibe(new bpy(R.string.gallery_segment_control_seasons), "seasons_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Seasons", new c8e(D6()), tae.c, null, false, 96);
            } else if (i == 3) {
                ibeVar = new ibe(new bpy(R.string.gallery_segment_control_trails), "trails_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Trails", new c8e(D6()), yae.c, null, false, 96);
            } else if (i == 4) {
                bpy bpyVar = new bpy(R.string.gallery_segment_control_top);
                c8e c8eVar = new c8e(D6());
                spu spuVar = this.c;
                spuVar.getClass();
                ibeVar = new ibe(bpyVar, "top_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Top", c8eVar, xae.c, (String) spuVar.b.h("topStartingPhotoCursorArg"), false, 64);
            } else {
                if (i != 5) {
                    k530.a();
                    return null;
                }
                ibeVar = new ibe(new bpy(R.string.gallery_segment_control_sights), "sights_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Sights", new c8e(D6()), uae.c, null, false, 96);
            }
            veiVarB.add(ibeVar);
        }
        return isg.c0(a.a(veiVarB));
    }

    @Override // defpackage.s9e
    public final ycd I2(zae zaeVar) {
        return nw4.r(this.e.a(new c8e(D6()), zaeVar), a930.G(this));
    }

    @Override // defpackage.s9e
    public final void T0(boolean z) {
        this.d.c(z);
    }

    @Override // defpackage.s9e
    public final void X(int i) {
        Integer numValueOf = Integer.valueOf(i);
        e6x e6xVar = this.i;
        e6xVar.getClass();
        e6xVar.m(null, numValueOf);
    }

    @Override // defpackage.s9e
    public final void Y(s7e s7eVar) {
        this.g.a(s7eVar, new c8e(D6()));
    }

    @Override // defpackage.s9e
    public final void Y5(kce kceVar) {
        this.f.a(kceVar, a930.G(this));
    }

    @Override // defpackage.s9e
    public final c6x b() {
        return this.k;
    }

    @Override // defpackage.s9e
    public final String g5() {
        return this.j;
    }

    @Override // defpackage.s9e
    public final void m5(boolean z) {
        this.d.b(false);
    }

    @Override // defpackage.s9e
    public final l18 r1() {
        return this.h;
    }

    @Override // defpackage.s9e
    public final void z1() {
        this.d.d();
    }

    @Override // defpackage.s9e
    public final void P0(boolean z) {
    }

    @Override // defpackage.s9e
    public final void g4(mbe mbeVar) {
    }
}
