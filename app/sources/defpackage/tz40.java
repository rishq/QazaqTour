package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tz40 implements pq30 {
    public final wz40 b;
    public final dq50 c;

    public tz40(wz40 wz40Var, dq50 dq50Var) {
        this.b = wz40Var;
        this.c = dq50Var;
    }

    @Override // defpackage.pq30
    public final void f0() {
        dq50 dq50Var = this.c;
        wz40 wz40Var = this.b;
        String str = dq50Var.f;
        synchronized (wz40Var.a) {
            try {
                Integer num = (Integer) wz40Var.b.get(str);
                wz40Var.b.put(str, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
