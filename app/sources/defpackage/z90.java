package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.Style;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z90 {
    public static final z90 a = new z90();

    public static void a(Style style, String str) {
        if (str == null) {
            Value valueValueOf = Value.valueOf("none");
            valueValueOf.getClass();
            style.setStyleLayerProperty("POI-points-search", "visibility", valueValueOf);
            return;
        }
        HashMap mapD = sjk.d(new Pair("slot", Value.valueOf("")), new Pair("visibility", Value.valueOf("visible")));
        Value value = Value.fromJson(str).getValue();
        if (value != null) {
            mapD.put("filter", value);
        }
        Value valueValueOf2 = Value.valueOf((HashMap<String, Value>) mapD);
        valueValueOf2.getClass();
        style.setStyleLayerProperties("POI-points-search", valueValueOf2);
        style.moveStyleLayer("POI-points-search", new LayerPosition(null, style.styleLayerExists("mapbox-location-indicator-layer") ? "mapbox-location-indicator-layer" : null, null));
    }

    public static w8h b(String str, w8h w8hVar) {
        ArrayList arrayList = new ArrayList();
        hah hahVarB = l9h.b("in");
        hahVarB.getClass();
        arrayList.add(hahVarB);
        ArrayList arrayList2 = new ArrayList();
        hah hahVarB2 = l9h.b("get");
        hahVarB2.getClass();
        arrayList2.add(hahVarB2);
        hah hahVarB3 = l9h.b(str);
        hahVarB3.getClass();
        arrayList2.add(hahVarB3);
        arrayList.add(new w8h(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        hah hahVarB4 = l9h.b("literal");
        hahVarB4.getClass();
        arrayList3.add(hahVarB4);
        arrayList3.add(w8hVar);
        arrayList.add(new w8h(arrayList3));
        return new w8h(arrayList);
    }

    public final void c(Set set, Function1 function1, rk5 rk5Var, int i) {
        set.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1191749314);
        int i2 = (wceVar.h(set) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                if (set.isEmpty()) {
                    objO0 = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        oz4.w(arrayList, ((u90) it.next()).getOsmCategories());
                    }
                    List listA0 = CollectionsKt.A0(CollectionsKt.M0(CollectionsKt.P0(arrayList)));
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, listA0));
                    Iterator it2 = listA0.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(l9h.b((String) it2.next()));
                    }
                    w8h w8hVar = new w8h(arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    hah hahVarB = l9h.b("any");
                    hahVarB.getClass();
                    arrayList3.add(hahVarB);
                    arrayList3.add(b(Action.CLASS_ATTRIBUTE, w8hVar));
                    arrayList3.add(b(LinkHeader.Parameters.Type, w8hVar));
                    objO0 = new w8h(arrayList3).toString();
                }
                wceVar.R0(objO0);
            }
            String str = (String) objO0;
            uhl uhlVarN0 = al6.N0(function1, wceVar);
            boolean zH = wceVar.h(uhlVarN0) | wceVar.h(str);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new vc(str, uhlVarN0, (byte) 9);
                wceVar.R0(objO1);
            }
            wv7.h(str, (Function2) objO1, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) this, (Object) set, (Object) function1, i, (byte) 8);
        }
    }
}
