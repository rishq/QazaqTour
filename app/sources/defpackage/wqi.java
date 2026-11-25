package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class wqi {
    public final nzn b;
    public boolean c;
    public int d = -1;
    public final /* synthetic */ xqi e;

    public wqi(xqi xqiVar, nzn nznVar) {
        this.e = xqiVar;
        this.b = nznVar;
    }

    public final void a(boolean z) {
        if (z == this.c) {
            return;
        }
        this.c = z;
        int i = z ? 1 : -1;
        xqi xqiVar = this.e;
        int i2 = xqiVar.c;
        xqiVar.c = i + i2;
        if (!xqiVar.d) {
            xqiVar.d = true;
            while (true) {
                try {
                    int i3 = xqiVar.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        xqiVar.g();
                    } else if (z3) {
                        xqiVar.h();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    xqiVar.d = false;
                    throw th;
                }
            }
            xqiVar.d = false;
        }
        if (this.c) {
            xqiVar.c(this);
        }
    }

    public boolean c(l8i l8iVar) {
        return false;
    }

    public boolean d() {
        return true;
    }

    public void b() {
    }
}
