package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sml {
    public final w5u a;
    public final e6x b;
    public final e6x c;
    public boolean d;
    public final g1s e;
    public final g1s f;
    public final vwl g;
    public final /* synthetic */ dol h;

    public sml(dol dolVar, vwl vwlVar) {
        vwlVar.getClass();
        this.h = dolVar;
        this.a = new w5u((byte) 4);
        e6x e6xVarO = al6.O(y9a.b);
        this.b = e6xVarO;
        e6x e6xVarO2 = al6.O(jaa.b);
        this.c = e6xVarO2;
        this.e = oo3.s(e6xVarO);
        this.f = oo3.s(e6xVarO2);
        this.g = vwlVar;
    }

    public final void a(nml nmlVar) {
        nmlVar.getClass();
        synchronized (this.a) {
            e6x e6xVar = this.b;
            e6xVar.m(null, CollectionsKt.t0((Collection) e6xVar.getValue(), nmlVar));
            Unit unit = Unit.a;
        }
    }

    public final void b(nml nmlVar) {
        nmlVar.getClass();
        this.h.b.v(this, nmlVar, new sb1(this, nmlVar, (byte) 9));
    }

    public final void c(nml nmlVar) {
        int iNextIndex;
        synchronized (this.a) {
            try {
                ArrayList arrayListO0 = CollectionsKt.O0((Collection) this.e.b.getValue());
                ListIterator listIterator = arrayListO0.listIterator(arrayListO0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (((nml) listIterator.previous()).g.equals(nmlVar.g)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                arrayListO0.set(iNextIndex, nmlVar);
                this.b.m(null, arrayListO0);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(nml nmlVar, boolean z) {
        nmlVar.getClass();
        this.h.b.B(this, nmlVar, z, new xfi(this, nmlVar, z));
    }

    public final void e(nml nmlVar, boolean z) {
        Object objPrevious;
        nmlVar.getClass();
        c6x c6xVar = this.e.b;
        e6x e6xVar = this.c;
        Iterable iterable = (Iterable) e6xVar.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((nml) it.next()) == nmlVar) {
                    Iterable iterable2 = (Iterable) c6xVar.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((nml) it2.next()) == nmlVar) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        e6xVar.m(null, nuv.g(nmlVar, (Set) e6xVar.getValue()));
        List list = (List) c6xVar.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            nml nmlVar2 = (nml) objPrevious;
            if (!Intrinsics.f(nmlVar2, nmlVar) && ((List) c6xVar.getValue()).lastIndexOf(nmlVar2) < ((List) c6xVar.getValue()).lastIndexOf(nmlVar)) {
                break;
            }
        }
        nml nmlVar3 = (nml) objPrevious;
        if (nmlVar3 != null) {
            e6xVar.m(null, nuv.g(nmlVar3, (Set) e6xVar.getValue()));
        }
        d(nmlVar, z);
    }

    public final void f(nml nmlVar) {
        nmlVar.getClass();
        e6x e6xVar = this.c;
        e6xVar.m(null, nuv.g(nmlVar, (Set) e6xVar.getValue()));
        this.h.b.K(nmlVar);
    }

    public final void g(nml nmlVar) {
        nmlVar.getClass();
        this.h.b.L(this, nmlVar);
    }

    public final void h(nml nmlVar) {
        c6x c6xVar = this.e.b;
        nmlVar.getClass();
        e6x e6xVar = this.c;
        Iterable iterable = (Iterable) e6xVar.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((nml) it.next()) == nmlVar) {
                    Iterable iterable2 = (Iterable) c6xVar.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((nml) it2.next()) == nmlVar) {
                                return;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        nml nmlVar2 = (nml) CollectionsKt.f0((List) c6xVar.getValue());
        if (nmlVar2 != null) {
            e6xVar.m(null, nuv.g(nmlVar2, (Set) e6xVar.getValue()));
        }
        e6xVar.m(null, nuv.g(nmlVar, (Set) e6xVar.getValue()));
        g(nmlVar);
    }
}
