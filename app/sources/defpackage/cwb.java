package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cwb implements bib, uo6 {
    public final izb b;
    public final e6x c;
    public final g1s d;
    public final e6x e;
    public final e6x f;
    public final e6x g;
    public final e6x h;

    public cwb(cv5 cv5Var, izb izbVar) {
        izbVar.getClass();
        this.b = izbVar;
        e6x e6xVarO = al6.O(tvb.a);
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
        y9a y9aVar = y9a.b;
        this.e = al6.O(y9aVar);
        this.f = al6.O(y9aVar);
        this.g = al6.O(y9aVar);
        this.h = al6.O(null);
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        uq50.O(new ced(this.b.d, new mf9((Object) this, continuation, (byte) 10), (byte) 2), mr4Var);
        uq50.O(new ced(j740.v(ut3.f0(this.f, this.e, this.g, this.h, new bwb(5, this, cwb.class, "toTrailCarouselStickyContent", "toTrailCarouselStickyContent(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/alltrails/explore/ui/carousel/ExploreCarouselSelectionState;)Lcom/alltrails/explore/ui/state/ExploreStickyContent;", 4))), new mf9((Object) this, continuation, (byte) 11), (byte) 2), mr4Var);
    }

    @Override // defpackage.bib
    public final void k3(aib aibVar) {
        if (aibVar instanceof awb) {
            awb awbVar = (awb) aibVar;
            if (awbVar instanceof jtb) {
                this.g.l(((jtb) aibVar).a);
                return;
            }
            if (awbVar instanceof jpb) {
                List list = ((jpb) aibVar).a;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    l6i l6iVarJ = oie.J(((ty4) it.next()).a);
                    if (l6iVarJ != null) {
                        arrayList.add(l6iVarJ);
                    }
                }
                LinkedHashMap linkedHashMapZ = scj.z(arrayList, new rjb((byte) 8));
                ArrayList arrayList2 = new ArrayList(linkedHashMapZ.size());
                Iterator it2 = linkedHashMapZ.entrySet().iterator();
                while (it2.hasNext()) {
                    List list2 = (List) ((Map.Entry) it2.next()).getValue();
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new v30(((l6i) it3.next()).a.c.b));
                    }
                    arrayList2.add(arrayList3);
                }
                this.f.m(null, arrayList2);
                return;
            }
            boolean z = awbVar instanceof opb;
            e6x e6xVar = this.e;
            if (z) {
                ArrayList arrayList4 = ((opb) aibVar).a;
                ArrayList arrayList5 = new ArrayList();
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    l6i l6iVarJ2 = oie.J((yob) it4.next());
                    if (l6iVarJ2 != null) {
                        arrayList5.add(l6iVarJ2);
                    }
                }
                e6xVar.m(null, arrayList5);
                return;
            }
            if (awbVar instanceof npb) {
                e6xVar.l(y9a.b);
                return;
            }
            boolean z2 = awbVar instanceof gtb;
            e6x e6xVar2 = this.c;
            if (z2) {
                e6xVar2.m(null, new uvb(((gtb) aibVar).b));
            } else if (awbVar instanceof itb) {
                e6xVar2.m(null, tvb.a);
            } else {
                k530.a();
            }
        }
    }
}
