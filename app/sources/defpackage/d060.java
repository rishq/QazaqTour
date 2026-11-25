package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d060 implements Serializable, c060 {
    public final transient ph40 b = new ph40();
    public final c060 c;
    public volatile transient boolean d;
    public transient Object e;

    public d060(c060 c060Var) {
        this.c = c060Var;
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public final Object mo550b() {
        if (!this.d) {
            synchronized (this.b) {
                try {
                    if (!this.d) {
                        Object objMo550b = this.c.mo550b();
                        this.e = objMo550b;
                        this.d = true;
                        return objMo550b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }

    public final String toString() {
        return d6e.B("Suppliers.memoize(", (this.d ? d6e.B("<supplier that returned ", String.valueOf(this.e), ">") : this.c).toString(), ")");
    }
}
