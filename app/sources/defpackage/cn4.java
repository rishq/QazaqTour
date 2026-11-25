package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cn4 implements lh8 {
    public final f5h a;
    public final Function1 b;
    public final c1 c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public cn4(f5h f5hVar, Function1 function1) {
        f5hVar.getClass();
        this.a = f5hVar;
        this.b = function1;
        c1 c1Var = new c1(this, (byte) 6);
        this.c = c1Var;
        p1d p1dVar = new p1d(CollectionsKt.J(((kns) f5hVar).e()), true, c1Var);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        o1d o1dVar = new o1d(p1dVar);
        while (o1dVar.hasNext()) {
            Object next = o1dVar.next();
            ckl cklVarD = ((uns) next).d();
            Object arrayList = linkedHashMap.get(cklVarD);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cklVarD, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.d = linkedHashMap;
        p1d p1dVar2 = new p1d(CollectionsKt.J(((kns) this.a).c()), true, this.b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        o1d o1dVar2 = new o1d(p1dVar2);
        while (o1dVar2.hasNext()) {
            Object next2 = o1dVar2.next();
            linkedHashMap2.put(((rns) next2).d(), next2);
        }
        this.e = linkedHashMap2;
        ArrayList arrayListH = ((kns) this.a).h();
        Function1 function2 = this.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListH) {
            if (((Boolean) function2.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iA = rjk.a(jz4.q(10, arrayList2));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((xns) obj2).d(), obj2);
        }
        this.f = linkedHashMap3;
    }

    @Override // defpackage.lh8
    public final Set a() {
        p1d p1dVar = new p1d(CollectionsKt.J(((kns) this.a).e()), true, this.c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        o1d o1dVar = new o1d(p1dVar);
        while (o1dVar.hasNext()) {
            linkedHashSet.add(((uns) o1dVar.next()).d());
        }
        return linkedHashSet;
    }

    @Override // defpackage.lh8
    public final Set b() {
        return this.f.keySet();
    }

    @Override // defpackage.lh8
    public final Set c() {
        p1d p1dVar = new p1d(CollectionsKt.J(((kns) this.a).c()), true, this.b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        o1d o1dVar = new o1d(p1dVar);
        while (o1dVar.hasNext()) {
            linkedHashSet.add(((rns) o1dVar.next()).d());
        }
        return linkedHashSet;
    }

    @Override // defpackage.lh8
    public final Collection d(ckl cklVar) {
        List list = (List) this.d.get(cklVar);
        return list != null ? list : y9a.b;
    }

    @Override // defpackage.lh8
    public final xns e(ckl cklVar) {
        cklVar.getClass();
        return (xns) this.f.get(cklVar);
    }

    @Override // defpackage.lh8
    public final rns f(ckl cklVar) {
        return (rns) this.e.get(cklVar);
    }
}
