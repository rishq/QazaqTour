package defpackage;

import android.content.Context;
import android.util.Base64OutputStream;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import defpackage.b40;
import defpackage.u;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ve implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ve(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        Point pointCenter;
        switch (this.b) {
            case 0:
                return u8o.O(((v78) ((we) ((zk60) this.c).c)).m());
            case 1:
                hn8 hn8Var = (hn8) this.c;
                synchronized (hn8Var) {
                    try {
                        z6 z6Var = (z6) hn8Var.a.get();
                        ArrayList arrayListD = z6Var.d();
                        z6Var.b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < arrayListD.size(); i++) {
                            ft2 ft2Var = (ft2) arrayListD.get(i);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", ft2Var.a);
                            jSONObject.put("dates", new JSONArray((Collection) ft2Var.b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } catch (Throwable th) {
                                try {
                                    gZIPOutputStream.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                base64OutputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return string;
            case 2:
                return zxc.c((File) this.c);
            case 3:
                tuc tucVar = (tuc) this.c;
                File file = (File) tucVar.d;
                if (file == null) {
                    file = new File(((Context) tucVar.b).getFilesDir(), d6e.m(File.separator, "baseLayerStyles"));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    tucVar.d = file;
                }
                return file;
            case 4:
                return ((cgn) ((z340) this.c).c).a();
            case 5:
                WorkDatabase workDatabase = ((w9g) this.c).a;
                Long lD = workDatabase.A().D("next_alarm_manager_id");
                int iLongValue = lD != null ? (int) lD.longValue() : 0;
                workDatabase.A().F(new ezq(Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0), "next_alarm_manager_id"));
                return Integer.valueOf(iLongValue);
            case 6:
                return new s6h((JsReplyProxyBoundaryInterface) this.c);
            case 7:
                return Boolean.valueOf(((mqh) this.c).b());
            case 8:
                return jlj.e(t3o.b((ByteArrayInputStream) this.c), null);
            case 9:
                ji6 ji6Var = (ji6) this.c;
                return Optional.ofNullable(ji6Var instanceof li6 ? Long.valueOf(((li6) ji6Var).a.a.b) : null);
            case 10:
                return ((k8r) this.c).b.e0();
            case 11:
                tnt tntVar = (tnt) this.c;
                return ((ofy) tntVar.b).f((eaz) tntVar.c);
            case 12:
                dr5 dr5Var = (dr5) ((phm) this.c).d;
                pq8 pq8Var = (pq8) dr5Var.e;
                nvv nvvVar = (nvv) dr5Var.b;
                String str = pq8Var.b;
                ko40.g();
                try {
                    HashMap mapB = pq8.b(nvvVar);
                    o4g o4gVar = new o4g(str, mapB);
                    o4gVar.f("User-Agent", "Crashlytics Android SDK/19.2.1");
                    o4gVar.f("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    pq8.a(o4gVar, nvvVar);
                    String strConcat = "Requesting settings from ".concat(str);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", strConcat, null);
                    }
                    String str2 = "Settings query params were: " + mapB;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str2, null);
                    }
                    return pq8Var.c(o4gVar.e());
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e);
                    return null;
                }
            case 13:
                fdk fdkVar = (fdk) this.c;
                ej3 ej3Var = fdkVar.c;
                if (ej3Var != null && (pointCenter = new CoordinateBounds(Point.fromLngLat(ej3Var.getTopLeftLongitude(), ej3Var.getBottomRightLatitude()), Point.fromLngLat(ej3Var.getBottomRightLongitude(), ej3Var.getTopLeftLatitude())).center()) != null) {
                    return pointCenter;
                }
                final b40 b40Var = fdkVar.a;
                throw new IllegalArgumentException(b40Var) { // from class: com.qazaqtour.infra.map.data.offline.MapToBeDownloaded$MapBoundsRequiredException
                    public final b40 b;

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        b40Var.getClass();
                        StringBuilder sbT = u.t(b40Var.getLocalId(), "map ", b40Var.getName(), " (");
                        sbT.append(") must have non null bounds");
                        super(sbT.toString());
                        this.b = b40Var;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof MapToBeDownloaded$MapBoundsRequiredException) && Intrinsics.f(this.b, ((MapToBeDownloaded$MapBoundsRequiredException) obj).b);
                    }

                    public final int hashCode() {
                        return this.b.hashCode();
                    }

                    @Override // java.lang.Throwable
                    public final String toString() {
                        return "MapBoundsRequiredException(map=" + this.b + ")";
                    }
                };
            default:
                pcz pczVar = (pcz) this.c;
                pczVar.r();
                ggz ggzVar = pczVar.O;
                ggzVar.getClass();
                return ggzVar;
        }
    }
}
