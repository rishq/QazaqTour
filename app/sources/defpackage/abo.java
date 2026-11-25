package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class abo implements Cfor {
    public static final bwm c = new bwm(4);
    public static final zg5 d = new zg5(9);
    public ct8 a;
    public volatile Cfor b;

    public abo(bwm bwmVar, Cfor cfor) {
        this.a = bwmVar;
        this.b = cfor;
    }

    public final void a(ct8 ct8Var) {
        Cfor cfor;
        Cfor cfor2;
        Cfor cfor3 = this.b;
        zg5 zg5Var = d;
        if (cfor3 != zg5Var) {
            ct8Var.e(cfor3);
            return;
        }
        synchronized (this) {
            cfor = this.b;
            if (cfor != zg5Var) {
                cfor2 = cfor;
            } else {
                this.a = new tg5(this.a, ct8Var, (byte) 5);
                cfor2 = null;
            }
        }
        if (cfor2 != null) {
            ct8Var.e(cfor);
        }
    }

    @Override // defpackage.Cfor
    public final Object get() {
        return this.b.get();
    }
}
