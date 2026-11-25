package defpackage;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.zzbud;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bg40 {
    public final String a;
    public String b;
    public final zzbud d;
    public Bundle e;
    public final long g;
    public final long h;
    public String c = null;
    public final Bundle f = new Bundle();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public bg40(JsonReader jsonReader, zzbud zzbudVar) throws IOException {
        Bundle bundle;
        this.g = -1L;
        this.h = -1L;
        this.d = zzbudVar;
        HashMap map = new HashMap();
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName = strNextName == null ? "" : strNextName;
            switch (strNextName.hashCode()) {
                case -1573145462:
                    if (strNextName.equals("start_time")) {
                        this.g = jsonReader.nextLong();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case -995427962:
                    if (strNextName.equals("params")) {
                        strNextString = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case -271442291:
                    if (strNextName.equals("signal_dictionary")) {
                        map = new HashMap();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            map.put(jsonReader.nextName(), jsonReader.nextString());
                        }
                        jsonReader.endObject();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case 1725551537:
                    if (strNextName.equals("end_time")) {
                        this.h = jsonReader.nextLong();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        this.a = strNextString;
        jsonReader.endObject();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.f.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!((Boolean) qb40.d.c.a(xa40.b2)).booleanValue() || zzbudVar == null || (bundle = zzbudVar.n) == null) {
            return;
        }
        bundle.putLong(fa50.GET_SIGNALS_SDKCORE_START.zza(), this.g);
        bundle.putLong(fa50.GET_SIGNALS_SDKCORE_END.zza(), this.h);
    }
}
