package defpackage;

import ch.qos.logback.classic.net.SyslogAppender;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.coroutine.MapboxMapExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ack extends t5k {
    public final String b;
    public final MapboxMap c;
    public final yir d;
    public q82 e;
    public xwr f;
    public arw g;
    public khy h;
    public final mj6 i;
    public final e1s j;

    public ack(String str, MapboxMap mapboxMap, yir yirVar, q82 q82Var, xwr xwrVar, arw arwVar, khy khyVar) {
        str.getClass();
        mapboxMap.getClass();
        yirVar.getClass();
        q82Var.getClass();
        xwrVar.getClass();
        arwVar.getClass();
        khyVar.getClass();
        this.b = str;
        this.c = mapboxMap;
        this.d = yirVar;
        this.e = q82Var;
        this.f = xwrVar;
        this.g = arwVar;
        this.h = khyVar;
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(boj.a.e.plus(ln1.f()).plus(new oo6("MapStyleNodeScope")));
        this.i = mj6VarJ;
        ycd styleDataLoadedEvents = MapboxMapExtKt.getStyleDataLoadedEvents(mapboxMap);
        Continuation continuation = null;
        byte b = 1;
        byte b2 = 2;
        ced cedVar = new ced(new p2d(styleDataLoadedEvents, (byte) 29), new wbk(this, continuation, b), b2);
        c56 c56Var = i5w.a;
        oo3.T(cedVar, mj6VarJ, c56Var);
        byte b3 = 0;
        this.j = oo3.T(new ced(new ubk(styleDataLoadedEvents, b3), new wbk(this, continuation, b3), b2), mj6VarJ, c56Var);
        oo3.T(new ced(new ubk(styleDataLoadedEvents, b), new wbk(this, continuation, b2), b2), mj6VarJ, c56Var);
    }

    @Override // defpackage.t5k
    public final void d(t5k t5kVar) {
        t5kVar.getClass();
        MapboxLogger.logD("MapStyleNode", "onAttached: parent=" + t5kVar);
        h(this.b);
        yir yirVar = this.d;
        yirVar.getClass();
        yir yirVar2 = yir.b;
        mj6 mj6Var = this.i;
        Continuation continuation = null;
        if (yirVar != yirVar2) {
            ln1.f0(mj6Var, null, null, new v3k((Object) this, (Object) yirVar, continuation, (byte) 17), 3);
        }
        q82 q82Var = this.e;
        q82Var.getClass();
        ArrayList arrayList = this.e.a.b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m7h) it.next()).a(null);
        }
        arrayList.clear();
        this.e = q82Var;
        ln1.f0(mj6Var, null, null, new v3k((Object) this, (Object) q82Var, continuation, (byte) 16), 3);
        xwr xwrVar = this.f;
        xwrVar.getClass();
        ArrayList arrayList2 = this.f.a.c;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((m7h) it2.next()).a(null);
        }
        arrayList2.clear();
        this.f = xwrVar;
        ln1.f0(mj6Var, null, null, new v3k((Object) this, (Object) xwrVar, continuation, (byte) 18), 3);
        arw arwVar = this.g;
        arwVar.getClass();
        ArrayList arrayList3 = this.g.a.c;
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            ((m7h) it3.next()).a(null);
        }
        arrayList3.clear();
        this.g = arwVar;
        ln1.f0(mj6Var, null, null, new v3k((Object) this, (Object) arwVar, continuation, (byte) 19), 3);
        khy khyVar = this.h;
        khyVar.getClass();
        khy khyVar2 = this.h;
        this.h = khyVar;
        ArrayList arrayList4 = khyVar2.a.d;
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            ((m7h) it4.next()).a(null);
        }
        arrayList4.clear();
        ln1.f0(mj6Var, null, null, new n0j(this, khyVar2, khyVar, continuation, (byte) 12), 3);
    }

    @Override // defpackage.t5k
    public final void e() {
        ArrayList arrayList = this.e.a.b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m7h) it.next()).a(null);
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f.a.c;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((m7h) it2.next()).a(null);
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.g.a.c;
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            ((m7h) it3.next()).a(null);
        }
        arrayList3.clear();
        ArrayList arrayList4 = this.h.a.d;
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            ((m7h) it4.next()).a(null);
        }
        arrayList4.clear();
        Iterator it5 = this.a.iterator();
        while (it5.hasNext()) {
            ((t5k) it5.next()).e();
        }
    }

    @Override // defpackage.t5k
    public final void g(t5k t5kVar) {
        t5kVar.getClass();
        MapboxLogger.logD("MapStyleNode", "onRemoved: parent=" + t5kVar);
        al6.Z(this.i, null);
        ArrayList arrayList = t5kVar.a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof ack) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() == 1) {
            h("{}");
        } else {
            MapboxLogger.logW("MapStyleNode", "Multiple style node detected in the tree:");
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                MapboxLogger.logW("MapStyleNode", SyslogAppender.DEFAULT_STACKTRACE_PATTERN + ((ack) it.next()).b);
            }
        }
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((t5k) it2.next()).g(this);
        }
    }

    public final void h(String str) {
        MapboxLogger.logD("MapStyleNode", "loadStyle " + str + " started");
        this.c.loadStyle(str, new zbk(str));
    }

    public final String toString() {
        return u.o(new StringBuilder("MapStyleNode(style="), this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
