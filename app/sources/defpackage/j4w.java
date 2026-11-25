package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j4w implements ij9 {
    public final m4w b;
    public final long c;
    public final Object d;
    public final d74 e;

    public j4w(m4w m4wVar, long j, Object obj, d74 d74Var) {
        this.b = m4wVar;
        this.c = j;
        this.d = obj;
        this.e = d74Var;
    }

    @Override // defpackage.ij9
    public final void dispose() {
        m4w m4wVar = this.b;
        synchronized (m4wVar) {
            try {
                if (this.c >= m4wVar.q()) {
                    Object[] objArr = m4wVar.i;
                    objArr.getClass();
                    long j = this.c;
                    if (objArr[((int) j) & (objArr.length - 1)] == this) {
                        cn1.g0(objArr, j, cn1.i);
                        m4wVar.l();
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
