package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lxm {
    public final String a;
    public final mwm b;

    public lxm(String str, mwm mwmVar) {
        this.a = str;
        this.b = mwmVar;
    }

    public final boolean a() {
        return this.b == mwm.Constrained;
    }

    public final boolean b() {
        return this.b != mwm.Constrained;
    }

    public final boolean c() {
        return w52.a0(new mwm[]{mwm.Constrained, mwm.Full}).contains(this.b);
    }
}
