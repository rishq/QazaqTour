package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class puv extends h3 {
    public final boolean h(Object obj) {
        if (obj == null) {
            obj = h3.h;
        }
        if (!h3.g.r(this, null, obj)) {
            return false;
        }
        h3.b(this);
        return true;
    }

    public final boolean i(Throwable th) {
        if (!h3.g.r(this, null, new s2(th))) {
            return false;
        }
        h3.b(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final boolean j(lpi lpiVar) {
        s2 s2Var;
        lpiVar.getClass();
        Object obj = this.b;
        if (obj != null) {
            if (obj instanceof p2) {
                lpiVar.cancel(((p2) obj).a);
            }
        } else if (lpiVar.isDone()) {
            if (h3.g.r(this, null, h3.e(lpiVar))) {
                h3.b(this);
                return true;
            }
        } else {
            y2 y2Var = new y2(this, lpiVar);
            if (h3.g.r(this, null, y2Var)) {
                try {
                    lpiVar.k(y2Var, mg9.INSTANCE);
                    return true;
                } catch (Throwable th) {
                    try {
                        s2Var = new s2(th);
                    } catch (Throwable unused) {
                        s2Var = s2.b;
                    }
                    h3.g.r(this, y2Var, s2Var);
                    return true;
                }
            }
            obj = this.b;
            if (obj instanceof p2) {
                lpiVar.cancel(((p2) obj).a);
            }
        }
        return false;
    }
}
