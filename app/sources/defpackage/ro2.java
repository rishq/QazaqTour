package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ro2 implements fgn {
    public static final ro2 a = new ro2();
    public static final evc b = evc.a("pc");
    public static final evc c = evc.a("symbol");
    public static final evc d = evc.a(Action.FILE_ATTRIBUTE);
    public static final evc e = evc.a(MapboxMap.QFE_OFFSET);
    public static final evc f = evc.a("importance");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        pq6 pq6Var = (pq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.g(b, ((fs2) pq6Var).a);
        fs2 fs2Var = (fs2) pq6Var;
        ggnVar.a(c, fs2Var.b);
        ggnVar.a(d, fs2Var.c);
        ggnVar.g(e, fs2Var.d);
        ggnVar.e(f, fs2Var.e);
    }
}
