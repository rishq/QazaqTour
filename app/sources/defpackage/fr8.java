package defpackage;

import android.content.Context;
import android.os.Handler;
import android.view.Surface;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.fragment.app.q;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.GeoJSONSourceData;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorType;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import io.ktor.http.ContentType;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fr8 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fr8(gr8 gr8Var, cx9 cx9Var, tw3 tw3Var) {
        this.b = (byte) 0;
        Map map = Collections.EMPTY_MAP;
        this.f = gr8Var;
        this.c = cx9Var;
        this.d = map;
        this.e = tw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Throwable th;
        Expected<String, None> styleGeoJSONSourceData;
        String error;
        byte b = this.b;
        String message = null;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.f;
        switch (b) {
            case 0:
                gr8 gr8Var = (gr8) obj4;
                cx9 cx9Var = (cx9) obj3;
                Map map = Collections.EMPTY_MAP;
                tw3 tw3Var = (tw3) obj2;
                try {
                    gr8Var.b.j(cx9Var);
                    tw3Var.a(null);
                    return;
                } catch (RuntimeException e) {
                    tw3Var.b(e);
                    return;
                }
            case 1:
                su9 su9Var = (su9) obj4;
                cx9 cx9Var2 = (cx9) obj3;
                Map map2 = Collections.EMPTY_MAP;
                tw3 tw3Var2 = (tw3) obj2;
                try {
                    su9Var.b.j(cx9Var2);
                    tw3Var2.a(null);
                    return;
                } catch (RuntimeException e2) {
                    tw3Var2.b(e2);
                    return;
                }
            case 2:
                MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) obj4;
                wje wjeVar = (wje) obj3;
                String str = (String) obj;
                GeoJSONSourceData geoJSONSourceData = (GeoJSONSourceData) obj2;
                mapboxStyleManager.getClass();
                str.getClass();
                geoJSONSourceData.getClass();
                try {
                    styleGeoJSONSourceData = mapboxStyleManager.setStyleGeoJSONSourceData(wjeVar.a, str, geoJSONSourceData);
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                    styleGeoJSONSourceData = null;
                }
                if ((styleGeoJSONSourceData == null || !styleGeoJSONSourceData.isError()) && th == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dataId", str);
                StringBuilder sb = new StringBuilder("setStyleGeoJSONSourceData error: ");
                if (styleGeoJSONSourceData != null && (error = styleGeoJSONSourceData.getError()) != null) {
                    message = error;
                } else if (th != null) {
                    message = th.getMessage();
                }
                sb.append(message);
                jSONObject.put(ContentType.Message.TYPE, sb.toString());
                String string = jSONObject.toString();
                string.getClass();
                Date date = new Date();
                MapboxLogger.logW("GeoJsonSource", "set GeoJSON data error: ".concat(string));
                ((Handler) wjeVar.i.getValue()).post(new fr8(mapboxStyleManager, string, wjeVar, date, (byte) 3));
                return;
            case 3:
                MapboxStyleManager mapboxStyleManager2 = (MapboxStyleManager) obj4;
                String str2 = (String) obj3;
                mapboxStyleManager2.getClass();
                str2.getClass();
                mapboxStyleManager2.getMapLoadingErrorDelegate().sendMapLoadingError(new MapLoadingError(MapLoadingErrorType.SOURCE, str2, ((wje) obj).a, null, (Date) obj2));
                return;
            case 4:
                oy2.R((ImageView) obj4, new String[]{(String) obj3}, null, (ProgressBar) obj, null, null, (Function0) obj2, null, null, null, null, 4022);
                return;
            case 5:
                String[] strArr = (String[]) obj3;
                String[] strArr2 = (String[]) w52.O(strArr, new IntRange(1, strArr.length - 1, 1));
                oy2.R((ImageView) obj4, (String[]) Arrays.copyOf(strArr2, strArr2.length), null, null, null, null, (Function0) obj, null, (File) obj2, null, null, 3518);
                return;
            case 6:
                ((yug) obj4).b((isa) obj3, (ebx) obj, (ebx) obj2);
                return;
            case 7:
                tpy tpyVar = (tpy) obj4;
                Surface surface = (Surface) obj3;
                ww3 ww3Var = (ww3) obj;
                cux cuxVar = (cux) obj2;
                chj.D("TextureViewImpl", "Safe to release surface.");
                v90 v90Var = tpyVar.l;
                if (v90Var != null) {
                    v90Var.h();
                    tpyVar.l = null;
                }
                surface.release();
                if (tpyVar.g == ww3Var) {
                    tpyVar.g = null;
                }
                if (tpyVar.h == cuxVar) {
                    tpyVar.h = null;
                    return;
                }
                return;
            case 8:
                lxc lxcVar = (lxc) obj4;
                String str3 = (String) obj3;
                Map map3 = (Map) obj;
                List list = (List) obj2;
                d2l d2lVar = (d2l) lxcVar.b;
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) lxcVar.g;
                if (((String) atomicMarkableReference.getReference()) != null) {
                    d2lVar.i(str3, (String) atomicMarkableReference.getReference());
                }
                if (!map3.isEmpty()) {
                    d2lVar.g(str3, map3, false);
                }
                if (list.isEmpty()) {
                    return;
                }
                d2lVar.h(str3, list);
                return;
            case 9:
                JSONObject jSONObject2 = (JSONObject) obj4;
                String str4 = (String) obj3;
                tl20 tl20Var = (tl20) obj;
                String str5 = (String) obj2;
                if (qp6.a.contains(tl20.class)) {
                    return;
                }
                try {
                    str4.getClass();
                    try {
                        String strL = bb20.L(y8c.a());
                        if (strL == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String lowerCase = strL.toLowerCase();
                        lowerCase.getClass();
                        float[] fArrG = egc.G(lowerCase, jSONObject2);
                        String strI = egc.I(str4, tl20Var.e, lowerCase);
                        if (fArrG == null) {
                            return;
                        }
                        b7l b7lVar = b7l.a;
                        String[] strArrG = b7l.g(y6l.MTML_APP_EVENT_PREDICTION, new float[][]{fArrG}, new String[]{strI});
                        if (strArrG == null) {
                            return;
                        }
                        String str6 = strArrG[0];
                        wyq.a(str5, str6);
                        if (Intrinsics.f(str6, "other")) {
                            return;
                        }
                        HashSet hashSet = tl20.f;
                        mcj.b0(str6, str4, fArrG);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (Throwable th3) {
                    qp6.a(tl20.class, th3);
                    return;
                }
            case 10:
                qek qekVar = (qek) obj4;
                ((pny) obj3).getClass();
                qekVar.getClass();
                rek rekVar = qekVar.a;
                ((nqw) rekVar.c).setValue((pny) obj);
                ((nqw) rekVar.d).setValue((jo20) obj2);
                return;
            default:
                Context context = (Context) obj4;
                String str7 = (String) obj3;
                context.getClass();
                str7.getClass();
                zk30.b.getClass();
                zk30.j(context, str7, (Map) obj, (q) obj2);
                return;
        }
    }

    public /* synthetic */ fr8(su9 su9Var, cx9 cx9Var, tw3 tw3Var) {
        this.b = (byte) 1;
        Map map = Collections.EMPTY_MAP;
        this.f = su9Var;
        this.c = cx9Var;
        this.d = map;
        this.e = tw3Var;
    }

    public /* synthetic */ fr8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.f = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
