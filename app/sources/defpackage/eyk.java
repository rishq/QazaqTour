package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import io.ktor.utils.io.ByteChannelKt;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eyk {
    public final Context a;
    public double b;
    public final boolean c;
    public final boolean d;

    public eyk(Context context) {
        this.a = context;
        Bitmap.Config[] configArr = i.a;
        double d = 0.2d;
        try {
            Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
            systemService.getClass();
            if (((ActivityManager) systemService).isLowRamDevice()) {
                d = 0.15d;
            }
        } catch (Exception unused) {
        }
        this.b = d;
        this.c = true;
        this.d = true;
    }

    public final y1s a() {
        uv20 sx5Var;
        wdx pxmVar;
        int i;
        int largeMemoryClass;
        if (this.d) {
            ih3 ih3Var = new ih3();
            ih3Var.c = new LinkedHashMap();
            sx5Var = ih3Var;
        } else {
            sx5Var = new sx5();
        }
        if (this.c) {
            double d = this.b;
            if (d > 0.0d) {
                Context context = this.a;
                Bitmap.Config[] configArr = i.a;
                try {
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService;
                    largeMemoryClass = (context.getApplicationInfo().flags & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                } catch (Exception unused) {
                    largeMemoryClass = 256;
                }
                i = (int) (d * ((double) largeMemoryClass) * 1024.0d * 1024.0d);
            } else {
                i = 0;
            }
            pxmVar = i > 0 ? new s39(i, sx5Var) : new pxm(sx5Var);
        } else {
            pxmVar = new pxm(sx5Var);
        }
        return new y1s(pxmVar, sx5Var);
    }
}
