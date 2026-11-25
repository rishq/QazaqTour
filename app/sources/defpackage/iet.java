package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iet extends bl20 {
    public final ta2 c;
    public final q0b d;
    public final gif e;
    public List f;
    public final e6x g;
    public final al5 h;

    public iet(ta2 ta2Var, a0t a0tVar, q0b q0bVar, gif gifVar) {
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

    public final ggz B6() {
        Object obj;
        Object next;
        Iterator it = ((Iterable) this.g.getValue()).iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((v0g) next).c());
        v0g v0gVar = (v0g) next;
        String strB = v0gVar != null ? v0gVar.b() : null;
        List list = this.f;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.f(((ggz) obj2).getUid(), strB)) {
                obj = obj2;
                break;
            }
        }
        return (ggz) obj;
    }

    public final void C6(fet fetVar) {
        ggz activity;
        this.h.a(ln1.B0(this.c.W().l(this.d).g(this.e), "ActivityTagsViewModel", null, new yyq(this, (fetVar == null || (activity = fetVar.getActivity()) == null) ? null : activity.getUid(), (byte) 29), 2));
    }
}
