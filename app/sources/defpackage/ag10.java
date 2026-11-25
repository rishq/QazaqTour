package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import com.alltrails.alltrails.db.a;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ag10 {
    public final Context a;
    public final ConnectivityManager b;
    public final Resources c;
    public final hm2 d;
    public final g0r e;
    public final lf20 f;
    public final bgn g;
    public final v78 h;
    public final a i;
    public final xmx j;
    public final vyx k;
    public final to6 l;
    public final dsn m;
    public zf10 n = zf10.None;
    public boolean o;
    public int p;

    public ag10(Context context, ConnectivityManager connectivityManager, Resources resources, hm2 hm2Var, g0r g0rVar, lf20 lf20Var, bgn bgnVar, v78 v78Var, a aVar, xmx xmxVar, vyx vyxVar, to6 to6Var, io6 io6Var, dsn dsnVar) {
        this.a = context;
        this.b = connectivityManager;
        this.c = resources;
        this.d = hm2Var;
        this.e = g0rVar;
        this.f = lf20Var;
        this.g = bgnVar;
        this.h = v78Var;
        this.i = aVar;
        this.j = xmxVar;
        this.k = vyxVar;
        this.l = to6Var;
        this.m = dsnVar;
        Continuation continuation = null;
        uq50.O(p45.G(new ced(a930.p(new lki(context, continuation, (byte) 12)), new yf10(this, continuation, (byte) 0), (byte) 2), io6Var), to6Var);
    }

    public final boolean a(hvp hvpVar, HashMap map) {
        ws10 ws10Var = this.d.k;
        r01.d(s39.z("User_Database_Reset_Started"), !map.isEmpty() ? new HashMap(map) : null);
        String strZ = s39.z("User_Database_Reset_Attempt_Started");
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        byte b = 1;
        String strValueOf = String.valueOf(this.p > 0);
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("is_retry"), strValueOf);
        r01.d(s39.z(strZ), !map2.isEmpty() ? new HashMap(map2) : null);
        boolean zT = ws10Var.t();
        byte b2 = HttpConstants.CR;
        v78 v78Var = this.h;
        if (zT) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            p2y p2yVar = p2y.UserDatabaseReset;
            vyx vyxVar = this.k;
            vyxVar.s(p2yVar);
            if (!((uyx) vyxVar.z.h(new o6s(new ul3(jCurrentTimeMillis, (byte) 2), b2)).c()).c) {
                String strValueOf2 = String.valueOf(hvpVar.a.a());
                String strZ2 = s39.z("User_Database_Reset_Attempt_Finished");
                HashMap map3 = !map.isEmpty() ? new HashMap(map) : null;
                if (map3 == null) {
                    map3 = new HashMap();
                }
                map3.put(s39.z("duration"), strValueOf2);
                String strZ3 = s39.z(strZ2);
                HashMap map4 = !map3.isEmpty() ? new HashMap(map3) : null;
                if (map4 == null) {
                    map4 = new HashMap();
                }
                map4.put(s39.z("result"), "sync failed");
                uq50.e0(new s39(strZ3, map4));
                hvpVar.e("Sync failed");
                return false;
            }
            ArrayList arrayListO = v78Var.o(ws10Var.n(), b40.PRESENTATION_TYPE_MAP, false);
            ArrayList arrayListO2 = v78Var.o(ws10Var.n(), "track", false);
            LinkedHashSet<b40> linkedHashSetP0 = CollectionsKt.P0(arrayListO);
            oz4.w(linkedHashSetP0, arrayListO2);
            int iA = rjk.a(jz4.q(10, linkedHashSetP0));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (b40 b40Var : linkedHashSetP0) {
                linkedHashMap.put(Long.valueOf(b40Var.getLocalId()), Long.valueOf(b40Var.getRemoteId()));
            }
            new de5(new yfn(this.g, linkedHashMap, b), (byte) 1).d();
            hvpVar.e("sync completed");
        }
        v78Var.b();
        ln1.f0(this.l, null, null, new j5z(this, null, b2), 3);
        String strZ4 = s39.z("User_Database_Reset_Attempt_Finished");
        HashMap map5 = !map.isEmpty() ? new HashMap(map) : null;
        if (map5 == null) {
            map5 = new HashMap();
        }
        map5.put(s39.z("duration"), "0");
        String strZ5 = s39.z(strZ4);
        HashMap map6 = !map5.isEmpty() ? new HashMap(map5) : null;
        if (map6 == null) {
            map6 = new HashMap();
        }
        map6.put(s39.z("result"), "success");
        uq50.e0(new s39(strZ5, map6));
        r01.d(s39.z("User_Database_Reset_Finished"), !map.isEmpty() ? new HashMap(map) : null);
        hvpVar.e("clearUserDatabase");
        return true;
    }

    public final void b(hvp hvpVar, HashMap map) {
        r01.d(s39.z("Tile_Cache_Reset_Started"), !map.isEmpty() ? new HashMap(map) : null);
        String strZ = s39.z("Tile_Cache_Reset_Attempt_Started");
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        byte b = 0;
        String strValueOf = String.valueOf(this.p > 0);
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("is_retry"), strValueOf);
        r01.d(s39.z(strZ), !map2.isEmpty() ? new HashMap(map2) : null);
        bgn bgnVar = this.g;
        zd5 zd5Var = new zd5(new de5(new fm2(bgnVar, (byte) 9), (byte) 2), new nin(bgnVar.a(true)), b);
        q0b q0bVar = tvu.a;
        zd5Var.k(q0bVar).g(q0bVar).d();
        String strValueOf2 = String.valueOf(hvpVar.a.a());
        String strZ2 = s39.z("Tile_Cache_Reset_Attempt_Finished");
        HashMap map3 = !map.isEmpty() ? new HashMap(map) : null;
        if (map3 == null) {
            map3 = new HashMap();
        }
        map3.put(s39.z("duration"), strValueOf2);
        r01.d(s39.z(strZ2), !map3.isEmpty() ? new HashMap(map3) : null);
        String strZ3 = s39.z("Tile_Cache_Reset_Finished");
        HashMap map4 = !map.isEmpty() ? new HashMap(map) : null;
        if (map4 == null) {
            map4 = new HashMap();
        }
        map4.put(s39.z("duration"), strValueOf2);
        r01.d(s39.z(strZ3), map4.isEmpty() ? null : new HashMap(map4));
        hvpVar.e("redownloadLocalizedTiles");
    }

    public final void c(hvp hvpVar) {
        ws10 ws10Var = this.d.k;
        long jCurrentTimeMillis = System.currentTimeMillis();
        p2y p2yVar = p2y.MapTileCacheReset;
        vyx vyxVar = this.k;
        vyxVar.s(p2yVar);
        uyx uyxVar = (uyx) vyxVar.z.h(new ozz(new f9s(jCurrentTimeMillis, (byte) 29), (byte) 21)).c();
        hvpVar.e("Server to device sync completed");
        if (uyxVar.c) {
            long jN = ws10Var.n();
            v78 v78Var = this.h;
            byte b = 0;
            ArrayList arrayListO = v78Var.o(jN, b40.PRESENTATION_TYPE_MAP, false);
            ArrayList arrayListO2 = v78Var.o(ws10Var.n(), "track", false);
            LinkedHashSet<b40> linkedHashSetP0 = CollectionsKt.P0(arrayListO);
            oz4.w(linkedHashSetP0, arrayListO2);
            int iA = rjk.a(jz4.q(10, linkedHashSetP0));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (b40 b40Var : linkedHashSetP0) {
                linkedHashMap.put(Long.valueOf(b40Var.getRemoteId()), Long.valueOf(b40Var.getLocalId()));
            }
            hvpVar.e(linkedHashMap.size() + " Maps retrieved");
            new de5(new yfn(this.g, linkedHashMap, b), (byte) 1).d();
            hvpVar.e("OTC map id assignment completed");
        }
    }
}
