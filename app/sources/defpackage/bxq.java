package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import android.os.Trace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bxq extends BroadcastReceiver {
    public final Function0 a;
    public final Function1 b;

    public bxq(Function0 function0, Function1 function1) {
        this.a = function0;
        this.b = function1;
    }

    public static final void a(bxq bxqVar, Context context) {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-power-service-registration");
        }
        try {
            try {
                ect ectVar = gct.c;
                if (bxqVar.a.invoke() != null) {
                    context.registerReceiver(bxqVar, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"));
                }
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            Unit unit2 = Unit.a;
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        PowerManager powerManager;
        context.getClass();
        intent.getClass();
        try {
            ect ectVar = gct.c;
            if (Intrinsics.f(intent.getAction(), "android.os.action.POWER_SAVE_MODE_CHANGED") && (powerManager = (PowerManager) this.a.invoke()) != null) {
                this.b.invoke(Boolean.valueOf(powerManager.isPowerSaveMode()));
            }
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }
}
