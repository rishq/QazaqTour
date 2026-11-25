package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kr30 {
    public boolean a;
    public float b;

    public final synchronized float a() {
        synchronized (this) {
            float f = this.b;
            if (f >= 0.0f) {
                return f;
            }
            return 1.0f;
        }
    }
}
