package defpackage;

import com.mapbox.geojson.CoordinateContainer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v3x {
    public final unm a;
    public final rgk b;
    public final float c;
    public final ucj d;
    public final q0b e;
    public final gif f;

    public v3x(unm unmVar, rgk rgkVar, float f, ug5 ug5Var, ucj ucjVar, q0b q0bVar, gif gifVar) {
        rgkVar.getClass();
        ucjVar.getClass();
        this.a = unmVar;
        this.b = rgkVar;
        this.c = f;
        this.d = ucjVar;
        this.e = q0bVar;
        this.f = gifVar;
    }

    public final void a(s0k s0kVar, String str, CoordinateContainer coordinateContainer, njk njkVar) {
        y.e("QueueDownload", "queueDownload\ndownload: " + s0kVar + "\nstyleUrl: " + str + "\ntype: " + njkVar);
        ucj.a(this.d, new ogk(s0kVar, njkVar));
        this.b.a(s0kVar, njkVar, coordinateContainer, str, this.c);
    }
}
