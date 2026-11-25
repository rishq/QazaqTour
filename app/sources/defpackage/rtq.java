package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class rtq {

    @iuj
    protected long area;

    @iuj
    protected long perimeter;

    public rtq(rtq rtqVar) {
        this.perimeter = rtqVar.perimeter;
        this.area = rtqVar.area;
    }

    public long getArea() {
        return this.area;
    }

    public long getPerimeter() {
        return this.perimeter;
    }

    public rtq(long j, long j2) {
        this.perimeter = j;
        this.area = j2;
    }
}
