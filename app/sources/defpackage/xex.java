package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleImageMissing;
import com.mapbox.maps.coroutine.MapboxMapExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xex implements add {
    public final /* synthetic */ LinkedHashMap b;
    public final /* synthetic */ LinkedHashMap c;
    public final /* synthetic */ MapView d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ long f;
    public final /* synthetic */ ofy g;

    public xex(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, MapView mapView, Map map, long j, ofy ofyVar) {
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = mapView;
        this.e = map;
        this.f = j;
        this.g = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // defpackage.add
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object emit(StyleImageMissing styleImageMissing, Continuation continuation) throws Throwable {
        wex wexVar;
        uex uexVar;
        int i;
        pfj pfjVar = pfj.a;
        if (continuation instanceof wex) {
            wexVar = (wex) continuation;
            int i2 = wexVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                wexVar.l = i2 - Level.ALL_INT;
            } else {
                wexVar = new wex(this, continuation);
            }
        } else {
            wexVar = new wex(this, continuation);
        }
        Object obj = wexVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = wexVar.l;
        if (i3 == 0) {
            hzg.W(obj);
            uex uexVar2 = (uex) this.b.get(styleImageMissing.getImageId());
            if (uexVar2 == null) {
                return Unit.a;
            }
            String str = uexVar2.a;
            LinkedHashMap linkedHashMap = this.c;
            Integer num = (Integer) linkedHashMap.get(str);
            int iIntValue = (num != null ? num.intValue() : 0) + 1;
            linkedHashMap.put(str, new Integer(iIntValue));
            if (iIntValue > 4) {
                return Unit.a;
            }
            MapboxMap mapboxMapDeprecated = this.d.getMapboxMapDeprecated();
            wexVar.h = uexVar2;
            wexVar.i = iIntValue;
            wexVar.l = 1;
            Object objAwaitStyle = MapboxMapExtKt.awaitStyle(mapboxMapDeprecated, wexVar);
            if (objAwaitStyle == vo6Var) {
                return vo6Var;
            }
            uexVar = uexVar2;
            obj = objAwaitStyle;
            i = iIntValue;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = wexVar.i;
            uexVar = wexVar.h;
            hzg.W(obj);
        }
        Style style = (Style) obj;
        boolean z = i > 3;
        LinkedHashMap linkedHashMapH = sjk.h(this.e, sjk.e(new Pair("attempt", new Integer(i)), new Pair("msSinceRegister", new Long(wu9.f(l60.a(this.f)))), new Pair("gaveUp", Boolean.valueOf(z))));
        ofy ofyVar = this.g;
        if (z) {
            ofyVar.getClass();
            Set setB = luv.b(pfjVar);
            tfj tfjVarA = ofyVar.a();
            String strB = d6e.B("Style image ", uexVar.a, " still missing after 3 re-adds, giving up");
            Map mapH = sjk.h(yex.c(uexVar), linkedHashMapH);
            if ((4 & 8) != 0) {
                mapH = aaa.b;
                mapH.getClass();
            }
            tfjVarA.e("TrailPinStyleImages", strB, null, mapH, setB);
        } else {
            ofyVar.getClass();
            ofyVar.a().f("TrailPinStyleImages", jwo.j(i, "Style image ", uexVar.a, " missing, re-adding (attempt ", ")"), null, sjk.h(yex.c(uexVar), linkedHashMapH), luv.b(pfjVar));
            yex.a(style, uexVar).onError(new v90(ofyVar, uexVar, linkedHashMapH, (byte) 23));
        }
        return Unit.a;
    }
}
