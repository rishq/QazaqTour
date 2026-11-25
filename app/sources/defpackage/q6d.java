package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q6d {
    public int a;
    public int b;
    public boolean c;
    public final List d;
    public final Object e;
    public Object f;

    public q6d(w0r w0rVar, List list) {
        this.f = w0rVar;
        this.d = list;
        this.e = new List[list.size()];
        if (list.isEmpty()) {
            jmg.a("NestedPrefetchController shouldn't be created with no states");
        }
    }

    public void a(sso ssoVar) {
        x42 x42Var = (x42) this.d;
        vge vgeVar = (vge) this.e;
        ssoVar.getClass();
        this.c = true;
        int i = 0;
        if (ssoVar instanceof nso) {
            nso nsoVar = (nso) ssoVar;
            e1j e1jVar = nsoVar.e;
            int i2 = nsoVar.c;
            int i3 = nsoVar.d;
            List list = nsoVar.b;
            vgeVar.G(e1jVar);
            this.f = nsoVar.f;
            int i4 = p6d.a[nsoVar.a.ordinal()];
            if (i4 == 1) {
                this.a = i2;
                Iterator it = ixr.j(list.size() - 1, 0).iterator();
                while (((oug) it).d) {
                    x42Var.addFirst(list.get(((hug) it).nextInt()));
                }
                return;
            }
            if (i4 == 2) {
                this.b = i3;
                x42Var.addAll(list);
                return;
            } else {
                if (i4 != 3) {
                    k530.a();
                    return;
                }
                x42Var.clear();
                this.b = i3;
                this.a = i2;
                x42Var.addAll(list);
                return;
            }
        }
        if (!(ssoVar instanceof kso)) {
            if (ssoVar instanceof oso) {
                oso osoVar = (oso) ssoVar;
                vgeVar.G(osoVar.a);
                this.f = osoVar.b;
                return;
            } else {
                if (!(ssoVar instanceof rso)) {
                    k530.a();
                    return;
                }
                x42Var.clear();
                this.b = 0;
                this.a = 0;
                x42Var.addLast(new oo00(0, ((rso) ssoVar).a));
                return;
            }
        }
        kso ksoVar = (kso) ssoVar;
        h1j h1jVar = ksoVar.a;
        int i5 = ksoVar.d;
        vgeVar.H(h1jVar, b1j.c);
        int i6 = p6d.a[h1jVar.ordinal()];
        if (i6 == 1) {
            this.a = i5;
            int iC = ksoVar.c();
            while (i < iC) {
                x42Var.removeFirst();
                i++;
            }
            return;
        }
        if (i6 != 2) {
            k530.l("Page drop type must be prepend or append");
            return;
        }
        this.b = i5;
        int iC2 = ksoVar.c();
        while (i < iC2) {
            x42Var.removeLast();
            i++;
        }
    }

    public List b() {
        x42 x42Var = (x42) this.d;
        if (!this.c) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        e1j e1jVarI = ((vge) this.e).I();
        if (x42Var.isEmpty()) {
            arrayList.add(new oso(e1jVarI, (e1j) this.f));
            return arrayList;
        }
        List listM0 = CollectionsKt.M0(x42Var);
        int i = this.a;
        int i2 = this.b;
        e1j e1jVar = (e1j) this.f;
        listM0.getClass();
        arrayList.add(new nso(h1j.REFRESH, listM0, i, i2, e1jVarI, e1jVar));
        return arrayList;
    }

    public q6d() {
        this.d = new x42();
        this.e = new vge((byte) 19);
    }
}
