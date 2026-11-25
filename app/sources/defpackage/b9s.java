package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b9s {
    public final w7i a;
    public final Context b;
    public final r110 c;
    public final ip2 d;
    public final zt9 e;
    public final ez6 f;
    public final mq50 g;
    public final lng h;
    public final mum i;
    public final vwh j;
    public final tfj k;
    public final v2y l;
    public final v2y m;
    public y1x n;

    public b9s(w7i w7iVar, Context context, r110 r110Var, ip2 ip2Var, zt9 zt9Var, ez6 ez6Var, mq50 mq50Var, lng lngVar, mum mumVar, vwh vwhVar, tfj tfjVar) {
        r110Var.getClass();
        ip2Var.getClass();
        tfjVar.getClass();
        this.a = w7iVar;
        this.b = context;
        this.c = r110Var;
        this.d = ip2Var;
        this.e = zt9Var;
        this.f = ez6Var;
        this.g = mq50Var;
        this.h = lngVar;
        this.i = mumVar;
        this.j = vwhVar;
        this.k = tfjVar;
        final byte b = 0;
        this.l = myh.b(new Function0(this) { // from class: n8s
            public final /* synthetic */ b9s c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                b9s b9sVar = this.c;
                switch (b2) {
                    case 0:
                        return b9sVar.a();
                    default:
                        return new p4m(b9sVar.k, b9sVar.b);
                }
            }
        });
        final byte b2 = 1;
        this.m = myh.b(new Function0(this) { // from class: n8s
            public final /* synthetic */ b9s c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                b9s b9sVar = this.c;
                switch (b3) {
                    case 0:
                        return b9sVar.a();
                    default:
                        return new p4m(b9sVar.k, b9sVar.b);
                }
            }
        });
    }

    public final Vibrator a() {
        Vibrator defaultVibrator;
        int i = Build.VERSION.SDK_INT;
        Context context = this.b;
        if (i >= 31) {
            VibratorManager vibratorManager = (VibratorManager) context.getSystemService(VibratorManager.class);
            defaultVibrator = vibratorManager != null ? vibratorManager.getDefaultVibrator() : null;
        } else {
            defaultVibrator = (Vibrator) context.getSystemService(Vibrator.class);
        }
        tfj.i(this.k, "RecordingAlertsController", "resolveVibrator: vibrator=" + (defaultVibrator != null) + ", hasVibrator=" + (defaultVibrator != null ? Boolean.valueOf(defaultVibrator.hasVibrator()) : null), null, 12);
        if (defaultVibrator == null || !defaultVibrator.hasVibrator()) {
            return null;
        }
        return defaultVibrator;
    }

    public final void b(ris risVar) {
        tfj.i(this.k, "RecordingAlertsController", "vibrate: vibration=" + risVar, null, 12);
        Vibrator vibrator = (Vibrator) this.l.getValue();
        if (vibrator != null) {
            VibrationEffect vibrationEffect = risVar.toVibrationEffect();
            if (Build.VERSION.SDK_INT < 33) {
                vibrator.vibrate(vibrationEffect, new AudioAttributes.Builder().setUsage(10).setContentType(4).build());
                return;
            }
            VibrationAttributes vibrationAttributesBuild = new VibrationAttributes.Builder().setUsage(49).build();
            vibrationAttributesBuild.getClass();
            vibrator.vibrate(vibrationEffect, vibrationAttributesBuild);
        }
    }
}
