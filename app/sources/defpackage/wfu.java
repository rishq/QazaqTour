package defpackage;

import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wfu implements lcg {
    public final lcg e;
    public final Surface f;
    public oay g;
    public final Object b = new Object();
    public int c = 0;
    public boolean d = false;
    public final gcg h = new gcg(this);

    public wfu(lcg lcgVar) {
        this.e = lcgVar;
        this.f = lcgVar.getSurface();
    }

    public final void a() {
        synchronized (this.b) {
            try {
                this.d = true;
                this.e.h();
                if (this.c == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lcg
    public final void close() {
        synchronized (this.b) {
            try {
                Surface surface = this.f;
                if (surface != null) {
                    surface.release();
                }
                this.e.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lcg
    public final int d() {
        int iD;
        synchronized (this.b) {
            iD = this.e.d();
        }
        return iD;
    }

    @Override // defpackage.lcg
    public final icg e() {
        jdw jdwVar;
        synchronized (this.b) {
            icg icgVarE = this.e.e();
            if (icgVarE != null) {
                this.c++;
                jdwVar = new jdw(icgVarE);
                jdwVar.a(this.h);
            } else {
                jdwVar = null;
            }
        }
        return jdwVar;
    }

    @Override // defpackage.lcg
    public final int g() {
        int iG;
        synchronized (this.b) {
            iG = this.e.g();
        }
        return iG;
    }

    @Override // defpackage.lcg
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.b) {
            surface = this.e.getSurface();
        }
        return surface;
    }

    @Override // defpackage.lcg
    public final int getWidth() {
        int width;
        synchronized (this.b) {
            width = this.e.getWidth();
        }
        return width;
    }

    @Override // defpackage.lcg
    public final void h() {
        synchronized (this.b) {
            this.e.h();
        }
    }

    @Override // defpackage.lcg
    public final int j() {
        int iJ;
        synchronized (this.b) {
            iJ = this.e.j();
        }
        return iJ;
    }

    @Override // defpackage.lcg
    public final void o(kcg kcgVar, Executor executor) {
        synchronized (this.b) {
            this.e.o(new qoi(this, kcgVar, (byte) 22), executor);
        }
    }

    @Override // defpackage.lcg
    public final icg q() {
        jdw jdwVar;
        synchronized (this.b) {
            icg icgVarQ = this.e.q();
            if (icgVarQ != null) {
                this.c++;
                jdwVar = new jdw(icgVarQ);
                jdwVar.a(this.h);
            } else {
                jdwVar = null;
            }
        }
        return jdwVar;
    }
}
