package defpackage;

import androidx.compose.runtime.b;
import com.alltrails.infra.deeplink.navtypes.LogbookEntryPoint;
import com.mapbox.common.TileStore;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v5j implements Function0 {
    public final /* synthetic */ byte b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = 0;
        switch (this.b) {
            case 0:
                return null;
            case 1:
                bx9 bx9Var = h6j.a;
                return ss4.k;
            case 2:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 3:
                throw new IllegalStateException("Must provide LocalShareAnimationPreference via CompositionLocalProvider.");
            case 4:
                throw new IllegalStateException("Must provide Telemetry instance!");
            case 5:
                return new fp9(0.0f);
            case 6:
                return new a52(ha2.a, (byte) 0);
            case 7:
                return new a52(kej.a, (byte) 0);
            case 8:
                gdx gdxVar = gdx.a;
                return new ydi(gdxVar, gdxVar);
            case 9:
                return new a52(gdx.a, (byte) 0);
            case 10:
                return new a52(pcj.a, (byte) 0);
            case 11:
                return new yks();
            case 12:
                return LogbookEntryPoint._init_$_anonymous_();
            case 13:
                return 100;
            case 14:
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                map.put(RtspHeaders.Values.URL, new skr(RtspHeaders.Values.URL, uny.e("mapbox://mapbox.mapbox-terrain-dem-v1")));
                Unit unit = Unit.a;
                kxr kxrVar = new kxr("TERRAIN_SOURCE_ID");
                kxrVar.d().putAll(map);
                kxrVar.f().putAll(map2);
                return kxrVar;
            case 15:
                return new a52(gqj.a, (byte) 0);
            case 16:
                return new a52(aak.a, (byte) 0);
            case 17:
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return Unit.a;
            case 24:
                return new a52(aak.a, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return b.d(khy.f, vlf.t);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new gjk(b);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Boolean.valueOf(MapView.INSTANCE.isRenderingSupported());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return TileStore.create();
            default:
                return new r7c();
        }
    }

    public /* synthetic */ v5j(byte b) {
        this.b = b;
    }
}
