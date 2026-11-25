package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t82 implements Expected.Action {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Value d;

    public /* synthetic */ t82(String str, Value value, byte b) {
        this.b = b;
        this.c = str;
        this.d = value;
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public final void run(Object obj) {
        byte b = this.b;
        Value value = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                MapboxLogger.logD("AtmosphereStateApplier", "settingProperty: name=" + str + ", value=" + value + " executed");
                break;
            case 1:
                String str2 = (String) obj;
                str.getClass();
                value.getClass();
                str2.getClass();
                MapboxLogger.logW("AtmosphereStateApplier", "Failed to set atmosphere with no properties, error = ".concat(str2));
                MapboxLogger.logI("AtmosphereStateApplier", "settingProperty: name=" + str + ", value=" + value + " ignored");
                break;
            case 2:
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                MapboxLogger.logD("AtmosphereStateApplier", "settingProperty: name=" + str + ", value=" + value + " executed");
                break;
            case 3:
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                MapboxLogger.logD("RainStateApplier", "settingProperty: name=" + str + ", value=" + value + " executed");
                break;
            case 4:
                String str3 = (String) obj;
                str.getClass();
                value.getClass();
                str3.getClass();
                MapboxLogger.logW("RainStateApplier", "Failed to set rain with no properties, error = ".concat(str3));
                MapboxLogger.logI("RainStateApplier", "settingProperty: name=" + str + ", value=" + value + " ignored");
                break;
            case 5:
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                MapboxLogger.logD("RainStateApplier", "settingProperty: name=" + str + ", value=" + value + " executed");
                break;
            case 6:
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                MapboxLogger.logD("SnowStateApplier", "settingProperty: name=" + str + ", value=" + value + " executed");
                break;
            case 7:
                String str4 = (String) obj;
                str.getClass();
                value.getClass();
                str4.getClass();
                MapboxLogger.logW("SnowStateApplier", "Failed to set snow with no properties, error = ".concat(str4));
                MapboxLogger.logW("SnowStateApplier", "settingProperty: name=" + str + ", value=" + value + " ignored");
                break;
            case 8:
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                MapboxLogger.logD("SnowStateApplier", "settingProperty: name=" + str + ", value=" + value + " executed");
                break;
            case 9:
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                MapboxLogger.logD("SourceState", "settingProperty: name=" + str + ", value=" + value + " executed");
                break;
            case 10:
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                MapboxLogger.logD("TerrainStateApplier", "settingProperty: name=" + str + ", value=" + value + " executed");
                break;
            default:
                String str5 = (String) obj;
                str.getClass();
                value.getClass();
                str5.getClass();
                MapboxLogger.logW("TerrainStateApplier", "Failed to set terrain property " + str + " as " + value + ": " + str5);
                break;
        }
    }
}
