package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fcl {
    public final float a;
    public final float b;
    public float c;
    public float d;
    public float e;
    public float f;

    public fcl(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final void a(float f, float f2) {
        this.c = f;
        this.d = f2;
        this.e = this.a - f;
        this.f = this.b - f2;
    }

    public final float b() {
        return this.e;
    }

    public final float c() {
        return this.f;
    }
}
