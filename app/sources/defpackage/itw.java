package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.MapboxLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class itw implements Expected.Transformer, Expected.Action {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ntw c;

    public /* synthetic */ itw(ntw ntwVar, byte b) {
        this.b = b;
        this.c = ntwVar;
    }

    @Override // com.mapbox.bindgen.Expected.Transformer
    public Object invoke(Object obj) {
        byte b = this.b;
        ntw ntwVar = this.c;
        switch (b) {
            case 0:
                ((None) obj).getClass();
                MapboxLogger.logD("SourceState", "Added source: " + ntwVar.b + " - " + ntwVar.a);
                if (ntwVar.f && !Intrinsics.f(ntwVar.h, lje.b)) {
                    ntwVar.g.mo44trySendJP2dKIU(ntwVar.h);
                }
                return Boolean.TRUE;
            default:
                String str = (String) obj;
                str.getClass();
                MapboxLogger.logW("SourceState", "Unable to cache " + ntwVar.a + " properties: " + str);
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return aaaVar;
        }
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        String str = (String) obj;
        str.getClass();
        StringBuilder sb = new StringBuilder("Failed to remove ");
        ntw ntwVar = this.c;
        sb.append(ntwVar.b);
        sb.append(" Source ");
        sb.append(ntwVar.a);
        sb.append(": ");
        sb.append(str);
        MapboxLogger.logW("SourceState", sb.toString());
    }
}
