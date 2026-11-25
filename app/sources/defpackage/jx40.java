package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.PowerManager;
import android.text.TextUtils;
import io.ktor.http.ContentType;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jx40 implements ai40 {
    public final Context b;
    public final q540 c;
    public final PowerManager d;

    public jx40(Context context, q540 q540Var) {
        this.b = context;
        this.c = q540Var;
        this.d = (PowerManager) context.getSystemService("power");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00d3  */
    @Override // defpackage.ai40
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final JSONObject c(lx40 lx40Var) throws JSONException {
        boolean z;
        float f;
        JSONObject jSONObject;
        JSONArray jSONArray;
        Context context = this.b;
        q540 q540Var = this.c;
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        r540 r540Var = lx40Var.e;
        if (r540Var == null) {
            jSONObject = new JSONObject();
            jSONArray = jSONArray2;
        } else {
            Rect rect = r540Var.i;
            Rect rect2 = r540Var.g;
            Rect rect3 = r540Var.e;
            Rect rect4 = r540Var.d;
            Rect rect5 = r540Var.c;
            if (q540Var.b == null) {
                throw new JSONException("Active view Info cannot be null.");
            }
            boolean z2 = r540Var.a;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObjectPut = jSONObject3.put("afmaVersion", q540Var.d).put("activeViewJSON", q540Var.b).put("timestamp", lx40Var.c).put("adFormat", q540Var.a).put("hashCode", q540Var.c).put("isMraid", false).put("isStopped", false).put("isPaused", lx40Var.b).put("isNative", q540Var.e).put("isScreenOn", this.d.isInteractive());
            g470 g470Var = g470.A;
            kr30 kr30Var = g470Var.h;
            synchronized (kr30Var) {
                z = kr30Var.a;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("appMuted", z).put("appVolume", g470Var.h.a());
            AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService(ContentType.Audio.TYPE);
            if (audioManager == null) {
                f = 0.0f;
            } else {
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                int streamVolume = audioManager.getStreamVolume(3);
                if (streamMaxVolume != 0) {
                    f = streamVolume / streamMaxVolume;
                } else {
                    f = 0.0f;
                }
            }
            jSONObjectPut2.put("deviceVolume", f);
            jSONObject3.put("windowVisibility", r540Var.b).put("isAttachedToWindow", z2).put("viewBox", new JSONObject().put("top", rect5.top).put("bottom", rect5.bottom).put("left", rect5.left).put("right", rect5.right)).put("adBox", new JSONObject().put("top", rect4.top).put("bottom", rect4.bottom).put("left", rect4.left).put("right", rect4.right)).put("globalVisibleBox", new JSONObject().put("top", rect3.top).put("bottom", rect3.bottom).put("left", rect3.left).put("right", rect3.right)).put("globalVisibleBoxVisible", r540Var.f).put("localVisibleBox", new JSONObject().put("top", rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put("right", rect2.right)).put("localVisibleBoxVisible", r540Var.h).put("hitBox", new JSONObject().put("top", rect.top).put("bottom", rect.bottom).put("left", rect.left).put("right", rect.right)).put("screenDensity", context.getResources().getDisplayMetrics().density);
            jSONObject3.put("isVisible", lx40Var.a);
            if (((Boolean) qb40.d.c.a(xa40.p1)).booleanValue()) {
                JSONArray jSONArray3 = new JSONArray();
                List<Rect> list = r540Var.k;
                if (list != null) {
                    for (Rect rect6 : list) {
                        jSONArray3.put(new JSONObject().put("top", rect6.top).put("bottom", rect6.bottom).put("left", rect6.left).put("right", rect6.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray3);
            }
            if (!TextUtils.isEmpty(lx40Var.d)) {
                jSONObject3.put("doneReasonCode", "u");
            }
            jSONObject = jSONObject3;
            jSONArray = jSONArray2;
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
