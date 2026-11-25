package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vxa implements Runnable, Comparable, ij9 {
    private volatile Object _heap;
    public long b;
    public int c = -1;

    public vxa(long j) {
        this.b = j;
    }

    public final int b(long j, wxa wxaVar, xxa xxaVar) {
        synchronized (this) {
            if (this._heap == vbh.b) {
                return 2;
            }
            synchronized (wxaVar) {
                try {
                    vxa[] vxaVarArr = wxaVar.a;
                    vxa vxaVar = vxaVarArr != null ? vxaVarArr[0] : null;
                    int i = xxa.i;
                    if (rp.a.getIntVolatile(xxaVar, xxa.g) == 1) {
                        return 1;
                    }
                    if (vxaVar == null) {
                        wxaVar.c = j;
                    } else {
                        long j2 = vxaVar.b;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        long j3 = wxaVar.c;
                        if (j - j3 > 0) {
                            wxaVar.c = j;
                        } else {
                            j = j3;
                        }
                    }
                    if (this.b - j < 0) {
                        this.b = j;
                    }
                    wxaVar.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(wxa wxaVar) {
        if (this._heap != vbh.b) {
            this._heap = wxaVar;
        } else {
            k530.l("Failed requirement.");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.b - ((vxa) obj).b;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // defpackage.ij9
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                pq8 pq8Var = vbh.b;
                if (obj == pq8Var) {
                    return;
                }
                wxa wxaVar = obj instanceof wxa ? (wxa) obj : null;
                if (wxaVar != null) {
                    synchronized (wxaVar) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof qry ? (qry) obj2 : null) != null) {
                            wxaVar.c(this.c);
                        }
                    }
                }
                this._heap = pq8Var;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return u.n(new StringBuilder("Delayed[nanos="), this.b, ']');
    }
}
