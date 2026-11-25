package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class und {
    public final ozq a;
    public final wv b;
    public final to6 c;
    public volatile boolean d;
    public final oh4 e;

    public und(ozq ozqVar, wv wvVar, to6 to6Var) {
        ozqVar.getClass();
        to6Var.getClass();
        this.a = ozqVar;
        this.b = wvVar;
        this.c = to6Var;
        Continuation continuation = null;
        ln1.f0(to6Var, null, null, new lfc((Object) this, continuation, (byte) 14), 3);
        this.e = ued.c(wvVar.a.a(ggc.CustomRouteMultiSegmentStart), new v8(continuation, (Object) new s7c(this, (byte) 5), (byte) 25));
    }

    public final Integer a(long j) {
        Object objB;
        ozq ozqVar = this.a;
        rnd rndVar = rnd.FocusedSegment;
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            pnd pndVar = qnd.Companion;
            objB = t8hVar.b(cn3.V(pndVar.serializer()), (String) ozqVar.a(rndVar, t8hVar.c(cn3.V(pndVar.serializer()), null), kzqVar));
        } catch (Exception unused) {
            objB = null;
        }
        qnd qndVar = (qnd) objB;
        if (qndVar == null) {
            return null;
        }
        if (!this.d) {
            qndVar = null;
        }
        if (qndVar == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(qndVar.b);
        if (j == qndVar.a) {
            return numValueOf;
        }
        return null;
    }

    public final void b(int i, long j) {
        ozq ozqVar = this.a;
        rnd rndVar = rnd.FocusedSegment;
        qnd qndVar = new qnd(j, i);
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            ozqVar.f(rndVar, t8hVar.c(qnd.Companion.serializer(), qndVar), kzqVar);
        } catch (Exception unused) {
        }
    }
}
