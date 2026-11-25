package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class po9 implements sy0, xa0, w2d {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public po9(String str, String str2, String str3, String str4, String str5) {
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("download_date", new sz0(this.a));
        linkedHashMap.put("map_id", new sz0(this.b));
        linkedHashMap.put("map_style", new sz0(this.c));
        linkedHashMap.put("requested_map_style", new sz0(this.d));
        linkedHashMap.put("tile_count", new sz0(""));
        linkedHashMap.put("tile_layer_id", new sz0(this.e));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Downloaded_Map_Failed_To_Load", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("download date", new sz0(this.a));
        linkedHashMapW.put("map id", new sz0(this.b));
        linkedHashMapW.put("map style", new sz0(this.c));
        linkedHashMapW.put("requested map style", new sz0(this.d));
        linkedHashMapW.put("tile count", new sz0(""));
        linkedHashMapW.put("tile layer id", new sz0(this.e));
        gb0Var.b("downloaded map failed to load", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DownloadedMapFailedToLoad : ", sjk.e(new Pair("download_date", this.a), new Pair("map_id", this.b), new Pair("map_style", this.c), new Pair("requested_map_style", this.d), new Pair("tile_count", ""), new Pair("tile_layer_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof po9)) {
            return false;
        }
        po9 po9Var = (po9) obj;
        return this.a.equals(po9Var.a) && this.b.equals(po9Var.b) && this.c.equals(po9Var.c) && Intrinsics.f(this.d, po9Var.d) && this.e.equals(po9Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 961, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("DownloadedMapFailedToLoadEvent(download_date=", this.a, ", map_id=", this.b, ", map_style=");
        rr4.B(sbW, this.c, ", requested_map_style=", this.d, ", tile_count=, tile_layer_id=");
        return u.p(sbW, this.e, ")");
    }
}
