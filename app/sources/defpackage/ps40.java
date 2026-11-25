package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ps40 implements mr60 {
    public final m670 a = new m670();
    public long b = 15000000;
    public long c = 30000000;
    public long d = 2500000;
    public long e = 5000000;
    public int f;
    public boolean g;

    @Override // defpackage.mr60
    public final m670 a() {
        return this.a;
    }

    @Override // defpackage.mr60
    public final boolean b(kr60 kr60Var) {
        long j = kr60Var.d ? this.e : this.d;
        return j <= 0 || kr60Var.b >= j;
    }

    @Override // defpackage.mr60
    public final void c(ix60 ix60Var) {
        this.f = 0;
        this.g = false;
    }

    @Override // defpackage.mr60
    public final boolean d(kr60 kr60Var) {
        char c;
        int i;
        long j = kr60Var.b;
        boolean z = true;
        if (j > this.c) {
            c = 0;
        } else {
            c = j < this.b ? (char) 2 : (char) 1;
        }
        m670 m670Var = this.a;
        synchronized (m670Var) {
            i = m670Var.b * AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i2 = this.f;
        if (c != 2 && (c != 1 || !this.g || i >= i2)) {
            z = false;
        }
        this.g = z;
        return z;
    }

    @Override // defpackage.mr60
    public final /* synthetic */ boolean e() {
        uwm.T("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    @Override // defpackage.mr60
    public final void f(kr60 kr60Var, b670[] b670VarArr) {
        int i;
        this.f = 0;
        for (b670 b670Var : b670VarArr) {
            if (b670Var != null) {
                int i2 = this.f;
                int i3 = b670Var.f().c;
                if (i3 == 0) {
                    i = 144310272;
                } else if (i3 == 1) {
                    i = 13107200;
                } else if (i3 != 2) {
                    i = 131072;
                    if (i3 != 3 && i3 != 5 && i3 != 6) {
                        qfu.e();
                        return;
                    }
                } else {
                    i = 131072000;
                }
                this.f = i2 + i;
            }
        }
        this.a.a(this.f);
    }

    @Override // defpackage.mr60
    public final long g() {
        return 0L;
    }

    @Override // defpackage.mr60
    public final void h(ix60 ix60Var) {
        this.f = 0;
        this.g = false;
        m670 m670Var = this.a;
        synchronized (m670Var) {
            m670Var.a(0);
        }
    }

    @Override // defpackage.mr60
    public final void i(ix60 ix60Var) {
        this.f = 0;
        this.g = false;
        m670 m670Var = this.a;
        synchronized (m670Var) {
            m670Var.a(0);
        }
    }
}
