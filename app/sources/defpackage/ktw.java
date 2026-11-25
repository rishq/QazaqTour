package defpackage;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ktw implements add {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ String c;
    public final /* synthetic */ MapboxMap d;
    public final /* synthetic */ ntw e;

    public ktw(String str, ntw ntwVar, MapboxMap mapboxMap) {
        this.c = str;
        this.e = ntwVar;
        this.d = mapboxMap;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Map map;
        byte b = this.b;
        ntw ntwVar = this.e;
        MapboxMap mapboxMap = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                MapboxLogger.logD("SourceState", "collectBuilderProperty: name=" + str + ", value=" + ((Value) obj) + " ...");
                if (ntwVar.j) {
                    Object objFold = mapboxMap.getStyleSourceProperties(ntwVar.a).fold(new itw(ntwVar, (byte) 2), new p7t((byte) 20));
                    objFold.getClass();
                    map = (Map) objFold;
                } else {
                    map = aaa.b;
                    map.getClass();
                }
                ntwVar.g(mapboxMap);
                ntwVar.b(mapboxMap, map);
                break;
            default:
                Value value = (Value) obj;
                MapboxLogger.logD("SourceState", "settingProperty: name=" + str + ", value=" + value + " ...");
                mapboxMap.setStyleSourceProperty(ntwVar.a, str, value).onError(new v90(str, value, ntwVar)).onValue(new t82(str, value, (byte) 9));
                break;
        }
        return Unit.a;
    }

    public ktw(String str, MapboxMap mapboxMap, ntw ntwVar) {
        this.c = str;
        this.d = mapboxMap;
        this.e = ntwVar;
    }
}
