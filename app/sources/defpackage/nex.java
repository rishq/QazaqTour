package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.MapboxMap;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nex extends t5k {
    public final String b;
    public final String c;
    public final MapboxMap d;
    public final to6 e;
    public final e6x f;

    public nex(String str, String str2, MapboxMap mapboxMap, to6 to6Var) {
        str.getClass();
        str2.getClass();
        mapboxMap.getClass();
        this.b = str;
        this.c = str2;
        this.d = mapboxMap;
        this.e = to6Var;
        this.f = al6.O(null);
    }

    @Override // defpackage.t5k
    public final void d(t5k t5kVar) {
        t5kVar.getClass();
        ln1.f0(this.e, null, null, new mtv(t5kVar, (Object) this, (Continuation) null, (byte) 20), 3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StyleConfigNode(importId=");
        sb.append(this.b);
        sb.append(", configName=");
        return u.o(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
