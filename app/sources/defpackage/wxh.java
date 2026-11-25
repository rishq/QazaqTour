package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wxh extends eyh {
    public final vns n;
    public final qxh o;
    public final acj p;
    public final ccj q;

    public wxh(opv opvVar, vns vnsVar, qxh qxhVar) {
        super(opvVar, null);
        this.n = vnsVar;
        this.o = qxhVar;
        fcj fcjVar = (fcj) ((b00) opvVar.b).a;
        this.p = new acj(fcjVar, new a6h(opvVar, this, (byte) 15));
        this.q = fcjVar.c(new z5(this, opvVar, (byte) 19));
    }

    @Override // defpackage.luk, defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return v(cklVar, null);
    }

    @Override // defpackage.byh, defpackage.luk, defpackage.kuk
    public final Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return y9a.b;
    }

    @Override // defpackage.byh, defpackage.luk, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        nv5 nv5Var = g69.c;
        if (!g69Var.a(nv5.o() | nv5.u())) {
            return y9a.b;
        }
        Iterable iterable = (Iterable) this.d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            eh8 eh8Var = (eh8) obj;
            if (eh8Var instanceof x9l) {
                ckl name = ((x9l) eh8Var).getName();
                name.getClass();
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.byh
    public final Set h(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        nv5 nv5Var = g69.c;
        if (!g69Var.a(nv5.u())) {
            return jaa.b;
        }
        Set set = (Set) this.p.invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(ckl.e((String) it.next()));
            }
            return hashSet;
        }
        this.n.getClass();
        y9a y9aVar = y9a.b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        y9aVar.getClass();
        x9a.b.getClass();
        return linkedHashSet;
    }

    @Override // defpackage.byh
    public final eh8 q() {
        return this.o;
    }

    public final x9l v(ckl cklVar, kns knsVar) {
        ckl cklVar2 = vww.a;
        cklVar.getClass();
        String strB = cklVar.b();
        strB.getClass();
        if (strB.length() <= 0 || cklVar.c) {
            return null;
        }
        Set set = (Set) this.p.invoke();
        if (knsVar == null && set != null && !set.contains(cklVar.b())) {
            return null;
        }
        return (x9l) this.q.invoke(new sxh(cklVar, knsVar));
    }

    public final b3l w() {
        ((r79) ((b00) this.b.b).d).c().c.getClass();
        return b3l.g;
    }
}
