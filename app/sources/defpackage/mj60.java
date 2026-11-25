package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class mj60 extends of50 {
    public boolean d;

    public mj60(ln60 ln60Var) {
        super(ln60Var);
        ((ln60) this.c).F++;
    }

    public final void Y1() {
        if (this.d) {
            return;
        }
        k530.f("Not initialized");
    }

    public final void Z1() {
        if (this.d) {
            k530.f("Can't initialize twice");
        } else {
            if (a2()) {
                return;
            }
            ((ln60) this.c).H.incrementAndGet();
            this.d = true;
        }
    }

    public boolean a2() {
        return false;
    }
}
