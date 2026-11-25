package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vk2 {
    public final h2r a;
    public final to6 b;
    public final ofy c;
    public final AtomicReference d;
    public final g1s e;
    public final m4w f;
    public final e1s g;
    public final Map h;

    public vk2(h2r h2rVar, to6 to6Var, j6b j6bVar, ofy ofyVar) {
        h2rVar.getClass();
        to6Var.getClass();
        j6bVar.getClass();
        ofyVar.getClass();
        this.a = h2rVar;
        this.b = to6Var;
        this.c = ofyVar;
        this.d = new AtomicReference(new LinkedHashSet());
        this.e = oo3.U(new k0(j6bVar.g(hn2.h), (byte) 8), to6Var, i5w.a, Boolean.TRUE);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.f = m4wVarC;
        this.g = oo3.r(m4wVarC);
        this.h = sjk.e(new Pair("wmts/weather/", mee.b), new Pair("geo-service/v2/routing/metadata", tee.b));
    }

    public final pee a(String str) {
        Object next;
        str.getClass();
        Iterator it = this.h.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.L(str, (String) ((Map.Entry) next).getKey(), false));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (pee) entry.getValue();
        }
        return null;
    }

    public final String b(pee peeVar) {
        if (!((Set) this.d.get()).contains(peeVar) || ((Boolean) this.e.b.getValue()).booleanValue()) {
            return null;
        }
        return this.a.b(peeVar.a());
    }

    public final void c(pee peeVar, boolean z) {
        peeVar.getClass();
        tfj.i(this.c.a(), "AuthTokenPreviewsManagerImpl", d6e.p("togglePreviewInProgress: ", z), null, 12);
        AtomicReference atomicReference = this.d;
        Set set = (Set) atomicReference.get();
        if (z) {
            set.add(peeVar);
        } else {
            set.remove(peeVar);
        }
        atomicReference.set(set);
    }
}
