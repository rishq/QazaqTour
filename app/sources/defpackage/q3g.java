package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class q3g extends dey {
    public final /* synthetic */ v3g e;
    public final /* synthetic */ int f;
    public final /* synthetic */ fm3 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3g(String str, v3g v3gVar, int i, fm3 fm3Var, int i2, boolean z) {
        super(str, true);
        this.e = v3gVar;
        this.f = i;
        this.g = fm3Var;
        this.h = i2;
    }

    @Override // defpackage.dey
    public final long a() {
        try {
            jy9 jy9Var = this.e.l;
            fm3 fm3Var = this.g;
            int i = this.h;
            jy9Var.getClass();
            fm3Var.skip(i);
            this.e.y.h(this.f, eta.CANCEL);
            synchronized (this.e) {
                this.e.A.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
