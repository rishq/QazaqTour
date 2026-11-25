package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mgt extends bl20 {
    public final ta2 c;
    public final q0b d;
    public final gif e;
    public List f;
    public final e6x g;
    public final al5 h;

    public mgt(ta2 ta2Var, vo5 vo5Var, q0b q0bVar, gif gifVar) {
        ta2Var.getClass();
        this.c = ta2Var;
        this.d = q0bVar;
        this.e = gifVar;
        this.g = al6.O(y9a.b);
        this.h = new al5();
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.h.dispose();
    }

    public final ArrayList B6() {
        List list;
        Iterable iterable = (Iterable) this.g.getValue();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            ggz ggzVar = null;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            v0g v0gVar = (v0g) obj;
            if (!v0gVar.c()) {
                v0gVar = null;
            }
            if (v0gVar != null && (list = this.f) != null) {
                ggzVar = (ggz) CollectionsKt.W(i, list);
            }
            if (ggzVar != null) {
                arrayList.add(ggzVar);
            }
            i = i2;
        }
        return arrayList;
    }

    public final void C6(fet fetVar) {
        ArrayList arrayList;
        List<ggz> obstacles;
        if (fetVar == null || (obstacles = fetVar.getObstacles()) == null) {
            arrayList = null;
        } else {
            List<ggz> list = obstacles;
            arrayList = new ArrayList(jz4.q(10, list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ggz) it.next()).getUid());
            }
        }
        this.h.a(ln1.B0(this.c.b0().l(this.d).g(this.e), "ReviewConditionTagsViewModel", null, new lgt(this, arrayList, (byte) 0), 2));
    }
}
