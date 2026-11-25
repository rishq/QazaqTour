package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ubq implements Runnable {
    public final float b;
    public final float c;
    public final long d = System.currentTimeMillis();
    public final float e;
    public final float f;
    public final /* synthetic */ vbq g;

    public ubq(vbq vbqVar, float f, float f2, float f3, float f4) {
        this.g = vbqVar;
        this.b = f3;
        this.c = f4;
        this.e = f;
        this.f = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fCurrentTimeMillis = (System.currentTimeMillis() - this.d) * 1.0f;
        vbq vbqVar = this.g;
        float interpolation = vbqVar.b.getInterpolation(Math.min(1.0f, fCurrentTimeMillis / vbqVar.c));
        float f = this.e;
        vbqVar.y.O(u.a(this.f, f, interpolation, f) / vbqVar.g(), this.b, this.c);
        if (interpolation < 1.0f) {
            vbqVar.i.postOnAnimation(this);
        }
    }
}
