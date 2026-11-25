package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qw60 extends sw60 {
    public boolean e;

    public qw60(ax60 ax60Var) {
        super(ax60Var);
        this.d.s++;
    }

    public final void Y1() {
        if (this.e) {
            return;
        }
        k530.f("Not initialized");
    }

    public boolean Z1() {
        return false;
    }

    public final void s0() {
        if (this.e) {
            k530.f("Can't initialize twice");
            return;
        }
        Z1();
        this.d.t++;
        this.e = true;
    }
}
