package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qbe {
    public final LinkedHashMap a;
    public final e6x b;
    public final g1s c;
    public boolean d;

    public qbe() {
        pbe pbeVar = pbe.PAGEABLE;
        i8e i8eVar = i8e.Grid;
        this.a = sjk.f(new Pair(pbeVar, i8eVar), new Pair(pbe.TOUR, i8e.List));
        e6x e6xVarO = al6.O(new obe(i8eVar, false, true));
        this.b = e6xVarO;
        this.c = oo3.s(e6xVarO);
    }

    public final void a(i8e i8eVar) {
        i8eVar.getClass();
        boolean z = this.d;
        LinkedHashMap linkedHashMap = this.a;
        if (z) {
            linkedHashMap.put(pbe.TOUR, i8eVar);
        } else {
            linkedHashMap.put(pbe.PAGEABLE, i8eVar);
        }
        e6x e6xVar = this.b;
        e6xVar.m(null, obe.a((obe) e6xVar.getValue(), i8eVar, false, false, 14));
    }

    public final void b(boolean z) {
        e6x e6xVar = this.b;
        e6xVar.m(null, obe.a((obe) e6xVar.getValue(), null, z, false, 11));
    }

    public final void c(boolean z) {
        e6x e6xVar = this.b;
        e6xVar.m(null, obe.a((obe) e6xVar.getValue(), null, false, z, 7));
    }

    public final void d() {
        a(((obe) this.b.getValue()).a.getToggle());
    }
}
