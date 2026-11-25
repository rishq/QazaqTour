package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x33 {
    public static c43 a(y50 y50Var) {
        switch (w33.b[y50Var.ordinal()]) {
            case 1:
                return new a43("os-gb.json");
            case 2:
                return new b43("qazaqtour-base");
            case 3:
                return new b43("satellite");
            case 4:
                return new b43("road");
            case 5:
                return new b43("world-parks");
            case 6:
                return new a43("worldTopo.json");
            case 7:
                return new a43("topo_render.json");
            case 8:
                return new a43("osm.json");
            case 9:
                return new a43("ocm.json");
            case 10:
                return new a43("ign-plan.json");
            case 11:
                return new a43("ign-scan25.json");
            default:
                k530.a();
                return null;
        }
    }
}
