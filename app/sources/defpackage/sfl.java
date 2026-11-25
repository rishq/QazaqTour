package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sfl {
    public final long a;
    public final tfv b;
    public final tfv c;
    public eny e;
    public final sfl d = this;
    public int f = -1;

    public sfl(long j, tfv tfvVar, tfv tfvVar2) {
        this.a = j;
        this.b = tfvVar;
        this.c = tfvVar2;
    }

    public final float a(int i) {
        tel telVar;
        int iD;
        eny enyVar = (eny) this.c.invoke();
        if (enyVar == null || (iD = (telVar = enyVar.b).d(i)) >= telVar.f) {
            return -1.0f;
        }
        float f = telVar.f(iD);
        return ((telVar.b(iD) - f) / 2.0f) + f;
    }

    public final long b(lfv lfvVar, boolean z) {
        eny enyVar;
        kfv kfvVar = lfvVar.b;
        kfv kfvVar2 = lfvVar.a;
        long j = this.a;
        if (z && kfvVar2.c != j) {
            return 9205357640488583168L;
        }
        if ((!z && kfvVar.c != j) || e() == null || (enyVar = (eny) this.c.invoke()) == null) {
            return 9205357640488583168L;
        }
        return s9j.C(enyVar, ixr.d(z ? kfvVar2.b : kfvVar.b, 0, d(enyVar)), z, lfvVar.c);
    }

    public final int c() {
        eny enyVar = (eny) this.c.invoke();
        if (enyVar == null) {
            return 0;
        }
        return d(enyVar);
    }

    public final int d(eny enyVar) {
        int i;
        int iE;
        synchronized (this.d) {
            try {
                if (this.e != enyVar) {
                    if (enyVar.d()) {
                        tel telVar = enyVar.b;
                        if (telVar.c) {
                            iE = enyVar.b.f - 1;
                        } else {
                            iE = telVar.e((int) (enyVar.c & 4294967295L));
                            int i2 = enyVar.b.f - 1;
                            if (iE > i2) {
                                iE = i2;
                            }
                            while (iE >= 0 && enyVar.b.f(iE) >= ((int) (enyVar.c & 4294967295L))) {
                                iE--;
                            }
                            if (iE < 0) {
                                iE = 0;
                            }
                        }
                    } else {
                        iE = enyVar.b.f - 1;
                    }
                    this.f = enyVar.b.c(iE, true);
                    this.e = enyVar;
                }
                i = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final guh e() {
        guh guhVar = (guh) this.b.invoke();
        if (guhVar == null || !guhVar.h()) {
            return null;
        }
        return guhVar;
    }

    public final float f(int i) {
        tel telVar;
        int iD;
        eny enyVar = (eny) this.c.invoke();
        if (enyVar != null && (iD = (telVar = enyVar.b).d(i)) < telVar.f) {
            return enyVar.f(iD);
        }
        return -1.0f;
    }

    public final float g(int i) {
        tel telVar;
        int iD;
        eny enyVar = (eny) this.c.invoke();
        if (enyVar != null && (iD = (telVar = enyVar.b).d(i)) < telVar.f) {
            return enyVar.g(iD);
        }
        return -1.0f;
    }

    public final long h(int i) {
        eny enyVar = (eny) this.c.invoke();
        if (enyVar == null) {
            return tny.b;
        }
        tel telVar = enyVar.b;
        int iD = d(enyVar);
        if (iD < 1) {
            return tny.b;
        }
        int iD2 = telVar.d(ixr.d(i, 0, iD - 1));
        return uny.a(enyVar.h(iD2), telVar.c(iD2, true));
    }

    public final vf1 i() {
        eny enyVar = (eny) this.c.invoke();
        return enyVar == null ? new vf1("") : enyVar.a.a;
    }
}
