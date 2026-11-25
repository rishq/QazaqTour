package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sl5 implements ofy {
    public final tfj b;
    public final hz0 c;
    public final LinkedHashSet d = new LinkedHashSet();
    public final kx50 e = new kx50((Object) this, (byte) 12);

    public sl5(tfj tfjVar, hz0 hz0Var) {
        this.b = tfjVar;
        this.c = hz0Var;
    }

    public static void g(LinkedHashSet linkedHashSet, eaz eazVar, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (eazVar.getTargets().contains(((ofy) obj).h())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            function1.invoke((ofy) it.next());
        }
    }

    @Override // defpackage.ofy
    public final tfj a() {
        return this.b;
    }

    public final void b(ofy ofyVar) {
        LinkedHashSet linkedHashSet = this.d;
        boolean zContains = linkedHashSet.contains(ofyVar);
        tfj tfjVar = this.b;
        if (zContains) {
            tfj.h(tfjVar, "CompositePerformanceLogger", d6e.B("Tag(", ofyVar.h().getName(), ") is already included in the composite logger."), null, null, null, 28);
        } else {
            linkedHashSet.add(ofyVar);
            tfj.i(tfjVar, "CompositePerformanceLogger", d6e.B("Tag(", ofyVar.h().getName(), ") has been added to the composite logger."), null, 12);
        }
    }

    @Override // defpackage.ofy
    public final void c(eaz eazVar) {
        eazVar.getClass();
        ArrayList<ofy> arrayList = new ArrayList();
        for (Object obj : this.d) {
            if (eazVar.getTargets().contains(((ofy) obj).h())) {
                arrayList.add(obj);
            }
        }
        for (ofy ofyVar : arrayList) {
            ofyVar.getClass();
            ofyVar.c(eazVar);
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.ofy
    public final void d(lfy lfyVar) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((ofy) it.next()).d(lfyVar);
        }
    }

    @Override // defpackage.ofy
    public final laz f(eaz eazVar) {
        eazVar.getClass();
        ArrayList<ofy> arrayList = new ArrayList();
        for (Object obj : this.d) {
            if (eazVar.getTargets().contains(((ofy) obj).h())) {
                arrayList.add(obj);
            }
        }
        for (ofy ofyVar : arrayList) {
            ofyVar.getClass();
            ofyVar.f(eazVar);
            Unit unit = Unit.a;
        }
        return new laz(this, eazVar);
    }

    @Override // defpackage.ofy
    public final nfy h() {
        return w2l.f;
    }

    @Override // defpackage.ofy
    public final void i(eaz eazVar) {
        eazVar.getClass();
        ArrayList<ofy> arrayList = new ArrayList();
        for (Object obj : this.d) {
            if (eazVar.getTargets().contains(((ofy) obj).h())) {
                arrayList.add(obj);
            }
        }
        for (ofy ofyVar : arrayList) {
            ofyVar.getClass();
            ofyVar.i(eazVar);
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.ofy
    public final void j(eaz eazVar) {
        eazVar.getClass();
        g(this.d, eazVar, new ql5(eazVar, (byte) 0));
    }

    @Override // defpackage.ofy
    public final hz0 l() {
        return this.c;
    }

    @Override // defpackage.ofy
    public final void m(dvp dvpVar, eaz eazVar) {
        dvpVar.getClass();
        eazVar.getClass();
        g(this.d, eazVar, new nb4((Object) dvpVar, (Object) eazVar, (byte) 12));
    }

    @Override // defpackage.ofy
    public final vfy o() {
        return this.e;
    }
}
