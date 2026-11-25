package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n4w extends w5 {
    public long a;
    public d74 b;

    @Override // defpackage.w5
    public final boolean a(v5 v5Var) {
        m4w m4wVar = (m4w) v5Var;
        if (this.a >= 0) {
            return false;
        }
        long j = m4wVar.j;
        if (j < m4wVar.k) {
            m4wVar.k = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.w5
    public final Continuation[] b(v5 v5Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((m4w) v5Var).w(j);
    }
}
