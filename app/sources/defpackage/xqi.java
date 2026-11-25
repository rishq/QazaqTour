package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xqi {
    public static final Object k = new Object();
    public final Object a;
    public final hgu b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final v31 j;

    public xqi() {
        this.a = new Object();
        this.b = new hgu();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new v31(this, (byte) 7);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (mz1.G0().f.G0()) {
            return;
        }
        k530.f(d6e.B("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(wqi wqiVar) {
        if (wqiVar.c) {
            if (!wqiVar.d()) {
                wqiVar.a(false);
                return;
            }
            int i = wqiVar.d;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            wqiVar.d = i2;
            wqiVar.b.a(this.e);
        }
    }

    public final void c(wqi wqiVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (wqiVar != null) {
                b(wqiVar);
                wqiVar = null;
            } else {
                hgu hguVar = this.b;
                fgu fguVar = new fgu(hguVar);
                hguVar.d.put(fguVar, Boolean.FALSE);
                while (fguVar.hasNext()) {
                    b((wqi) ((Map.Entry) fguVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object d() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void e(l8i l8iVar, nzn nznVar) {
        Object obj;
        a("observe");
        if (l8iVar.getLifecycle().b() == k7i.DESTROYED) {
            return;
        }
        vqi vqiVar = new vqi(this, l8iVar, nznVar);
        hgu hguVar = this.b;
        egu eguVarD = hguVar.d(nznVar);
        if (eguVarD != null) {
            obj = eguVarD.c;
        } else {
            egu eguVar = new egu(nznVar, vqiVar);
            hguVar.e++;
            egu eguVar2 = hguVar.c;
            if (eguVar2 == null) {
                hguVar.b = eguVar;
                hguVar.c = eguVar;
            } else {
                eguVar2.d = eguVar;
                eguVar.e = eguVar2;
                hguVar.c = eguVar;
            }
            obj = null;
        }
        wqi wqiVar = (wqi) obj;
        if (wqiVar != null && !wqiVar.c(l8iVar)) {
            k530.l("Cannot add the same observer with different lifecycles");
        } else {
            if (wqiVar != null) {
                return;
            }
            l8iVar.getLifecycle().a(vqiVar);
        }
    }

    public final void f(nzn nznVar) {
        Object obj;
        a("observeForever");
        uqi uqiVar = new uqi(this, nznVar);
        hgu hguVar = this.b;
        egu eguVarD = hguVar.d(nznVar);
        if (eguVarD != null) {
            obj = eguVarD.c;
        } else {
            egu eguVar = new egu(nznVar, uqiVar);
            hguVar.e++;
            egu eguVar2 = hguVar.c;
            if (eguVar2 == null) {
                hguVar.b = eguVar;
                hguVar.c = eguVar;
            } else {
                eguVar2.d = eguVar;
                eguVar.e = eguVar2;
                hguVar.c = eguVar;
            }
            obj = null;
        }
        wqi wqiVar = (wqi) obj;
        if (wqiVar instanceof vqi) {
            k530.l("Cannot add the same observer with different lifecycles");
        } else {
            if (wqiVar != null) {
                return;
            }
            uqiVar.a(true);
        }
    }

    public void i(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            mz1.G0().I0(this.j);
        }
    }

    public void j(nzn nznVar) {
        a("removeObserver");
        wqi wqiVar = (wqi) this.b.f(nznVar);
        if (wqiVar == null) {
            return;
        }
        wqiVar.b();
        wqiVar.a(false);
    }

    public void k(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void g() {
    }

    public void h() {
    }

    public xqi(Object obj) {
        this.a = new Object();
        this.b = new hgu();
        this.c = 0;
        this.f = k;
        this.j = new v31(this, (byte) 7);
        this.e = obj;
        this.g = 0;
    }
}
