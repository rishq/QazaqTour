package defpackage;

import com.google.android.gms.internal.wearable.zzeo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class xs40 implements Cloneable {
    public final mu40 b;
    public mu40 c;

    public xs40(mu40 mu40Var) {
        this.b = mu40Var;
        if (mu40Var.k()) {
            k530.l("Default instance must be immutable.");
            throw null;
        }
        this.c = (mu40) mu40Var.c(4, null);
    }

    public final mu40 a() {
        mu40 mu40VarB = b();
        boolean z = true;
        byte bByteValue = ((Byte) mu40VarB.c(1, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                z = false;
            } else {
                boolean zD = yc50.c.a(mu40VarB.getClass()).d(mu40VarB);
                mu40VarB.c(2, true == zD ? mu40VarB : null);
                z = zD;
            }
        }
        if (z) {
            return mu40VarB;
        }
        throw new zzeo("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final mu40 b() {
        boolean zK = this.c.k();
        mu40 mu40Var = this.c;
        if (!zK) {
            return mu40Var;
        }
        mu40Var.getClass();
        yc50.c.a(mu40Var.getClass()).a(mu40Var);
        mu40Var.h();
        return this.c;
    }

    public final void c() {
        if (this.c.k()) {
            return;
        }
        mu40 mu40Var = (mu40) this.b.c(4, null);
        yc50.c.a(mu40Var.getClass()).b(mu40Var, this.c);
        this.c = mu40Var;
    }

    public final Object clone() {
        xs40 xs40Var = (xs40) this.b.c(5, null);
        xs40Var.c = b();
        return xs40Var;
    }
}
