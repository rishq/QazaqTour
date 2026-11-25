package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a2x implements epk, js60 {
    public boolean b;
    public long c;
    public long d;
    public Object e;

    public void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = SystemClock.elapsedRealtime();
        }
    }

    @Override // defpackage.js60
    public long b() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        ra40 ra40Var = (ra40) this.e;
        return (ra40Var.a == 1.0f ? vi50.t(jElapsedRealtime) : jElapsedRealtime * ((long) ra40Var.c)) + j;
    }

    @Override // defpackage.epk
    public khq d() {
        return (khq) this.e;
    }

    public void e() {
        if (this.b) {
            return;
        }
        this.d = SystemClock.elapsedRealtime();
        this.b = true;
    }

    @Override // defpackage.epk
    public void f(khq khqVar) {
        if (this.b) {
            a(h());
        }
        this.e = khqVar;
    }

    public void g(long j) {
        this.c = j;
        if (this.b) {
            this.d = SystemClock.elapsedRealtime();
        }
    }

    @Override // defpackage.epk
    public long h() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        khq khqVar = (khq) this.e;
        return (khqVar.a == 1.0f ? va20.Q(jElapsedRealtime) : jElapsedRealtime * ((long) khqVar.c)) + j;
    }

    @Override // defpackage.js60
    public ra40 i() {
        return (ra40) this.e;
    }

    @Override // defpackage.js60
    public /* synthetic */ boolean j() {
        return false;
    }

    @Override // defpackage.js60
    public void k(ra40 ra40Var) {
        if (this.b) {
            g(b());
        }
        this.e = ra40Var;
    }
}
