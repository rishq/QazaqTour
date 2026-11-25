package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum sg1 {
    PolygonAnnotation(1),
    PolylineAnnotation(2),
    PointAnnotation(3),
    CircleAnnotation(4);

    public int b;

    sg1(int i) {
        this.b = i;
    }

    public final int getValue() {
        return this.b;
    }

    public final void setValue(int i) {
        this.b = i;
    }
}
