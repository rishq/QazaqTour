package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class d8v implements t7f, y7f {
    public final dvm b;
    public vb3 c;
    public final ArrayList d;
    public boolean e;
    public final j3h f;

    public d8v() {
        ArrayList arrayList = new ArrayList();
        this.b = new dvm((byte) 0);
        this.d = new ArrayList();
        this.e = true;
        this.f = new j3h((Object) this, (byte) 14);
        this.c = null;
        l(arrayList);
    }

    @Override // defpackage.t7f
    public final int a() {
        int iA = 0;
        for (int i = 0; i < n(); i++) {
            iA += m(i).a();
        }
        return iA;
    }

    @Override // defpackage.y7f
    public final void b(t7f t7fVar, int i, int i2, Object obj) {
        this.b.e(this, q(t7fVar) + i, i2, obj);
    }

    @Override // defpackage.y7f
    public final void c(t7f t7fVar, int i, Object obj) {
        this.b.c(this, q(t7fVar) + i, obj);
    }

    @Override // defpackage.y7f
    public final void d() {
        this.b.b();
    }

    @Override // defpackage.y7f
    public final void e(t7f t7fVar, int i) {
        int iQ = q(t7fVar) + i;
        ArrayList arrayList = this.b.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((y7f) arrayList.get(size)).e(this, iQ);
        }
    }

    @Override // defpackage.y7f
    public final void f(d8v d8vVar, int i, int i2) {
        this.b.g(this, q(d8vVar) + i, i2);
        t();
    }

    @Override // defpackage.t7f
    public final void g(y7f y7fVar) {
        dvm dvmVar = this.b;
        synchronized (dvmVar.a) {
            try {
                if (dvmVar.a.contains(y7fVar)) {
                    throw new IllegalStateException("Observer " + y7fVar + " is already registered.");
                }
                dvmVar.a.add(y7fVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.t7f
    public ub3 getItem(int i) {
        int i2 = 0;
        int i3 = 0;
        while (i2 < n()) {
            t7f t7fVarM = m(i2);
            int iA = t7fVarM.a() + i3;
            if (iA > i) {
                return t7fVarM.getItem(i - i3);
            }
            i2++;
            i3 = iA;
        }
        StringBuilder sbO = fbu.o(i, "Wanted item at ", " but there are only ");
        sbO.append(a());
        sbO.append(" items");
        throw new IndexOutOfBoundsException(sbO.toString());
    }

    @Override // defpackage.y7f
    public final void h(t7f t7fVar, int i, int i2) {
        int iQ = q(t7fVar);
        this.b.d(this, i + iQ, iQ + i2);
    }

    @Override // defpackage.t7f
    public final void i(y7f y7fVar) {
        dvm dvmVar = this.b;
        synchronized (dvmVar.a) {
            dvmVar.a.remove(dvmVar.a.indexOf(y7fVar));
        }
    }

    @Override // defpackage.y7f
    public final void j(d8v d8vVar, int i, int i2) {
        this.b.f(this, q(d8vVar) + i, i2);
        t();
    }

    public final void k(t7f t7fVar) {
        t7fVar.g(this);
        int iR = r();
        this.d.add(t7fVar);
        s(iR, t7fVar.a());
        t();
    }

    public final void l(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((t7f) it.next()).g(this);
        }
        int iR = r();
        this.d.addAll(arrayList);
        s(iR, yg8.G(arrayList));
        t();
    }

    public final t7f m(int i) {
        if (o() > 0 && i == 0) {
            return this.c;
        }
        int iO = i - o();
        ArrayList arrayList = this.d;
        if (iO != arrayList.size()) {
            return (t7f) arrayList.get(iO);
        }
        StringBuilder sbO = fbu.o(iO, "Wanted group at position ", " but there are only ");
        sbO.append(n());
        sbO.append(" groups");
        throw new IndexOutOfBoundsException(sbO.toString());
    }

    public final int n() {
        return this.d.size() + o();
    }

    public final int o() {
        return (this.c == null || !this.e) ? 0 : 1;
    }

    public final int p() {
        if (o() == 0) {
            return 0;
        }
        this.c.getClass();
        return 1;
    }

    public final int q(t7f t7fVar) {
        int i;
        if (o() <= 0 || t7fVar != this.c) {
            int iO = o();
            ArrayList arrayList = this.d;
            int iIndexOf = arrayList.indexOf(t7fVar);
            if (iIndexOf >= 0) {
                i = iO + iIndexOf;
            } else {
                arrayList.size();
                i = -1;
            }
        } else {
            i = 0;
        }
        int iA = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iA += m(i2).a();
        }
        return iA;
    }

    public final int r() {
        return p() + yg8.G(this.d);
    }

    public final void s(int i, int i2) {
        this.b.f(this, i, i2);
    }

    public final void t() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() || yg8.G(arrayList) == 0) {
            if (this.e) {
                return;
            }
            this.e = true;
            s(0, p());
            s(r(), 0);
            return;
        }
        if (this.e) {
            return;
        }
        this.e = true;
        s(0, p());
        s(r(), 0);
    }

    public final void u(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((t7f) it.next()).i(this);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            t7f t7fVar = (t7f) it2.next();
            int iQ = q(t7fVar);
            this.d.remove(t7fVar);
            this.b.g(this, iQ, t7fVar.a());
        }
        t();
    }

    public final void v() {
        vb3 vb3Var = this.c;
        if (vb3Var == null) {
            return;
        }
        vb3Var.b = null;
        int iP = p();
        this.c = null;
        int iP2 = p();
        if (iP > 0) {
            this.b.g(this, 0, iP);
        }
        if (iP2 > 0) {
            s(0, iP2);
        }
    }

    public final void w(vb3 vb3Var) {
        vb3 vb3Var2 = this.c;
        if (vb3Var2 != null) {
            vb3Var2.b = null;
        }
        int iP = p();
        this.c = vb3Var;
        vb3Var.b = this;
        int iP2 = p();
        if (iP > 0) {
            this.b.g(this, 0, iP);
        }
        if (iP2 > 0) {
            s(0, iP2);
        }
    }

    public final void x(Collection collection, boolean z) {
        ArrayList arrayList = this.d;
        ke9 ke9VarV = oo3.v(new ge9(new ArrayList(arrayList), collection), z);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((t7f) it.next()).i(this);
        }
        arrayList.clear();
        arrayList.addAll(collection);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            ((t7f) it2.next()).g(this);
        }
        ke9VarV.b(this.f);
        t();
    }
}
