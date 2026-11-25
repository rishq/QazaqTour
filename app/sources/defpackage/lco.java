package defpackage;

import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import io.embrace.android.embracesdk.internal.config.instrumented.InstrumentedConfigImpl;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lco {
    public final boolean a;
    public final v2y b;
    public final v2y c;
    public final v2y d;
    public final v2y e;

    public lco(xp30 xp30Var, final gco gcoVar, l44 l44Var, boolean z) {
        OtelLimitsConfig otelLimits = InstrumentedConfigImpl.INSTANCE.getOtelLimits();
        xp30Var.getClass();
        gcoVar.getClass();
        l44Var.getClass();
        otelLimits.getClass();
        this.a = z;
        if (!z) {
            System.setProperty("io.opentelemetry.context.contextStorageProvider", "default");
        }
        final byte b = 0;
        this.b = myh.b(new Function0(this) { // from class: hco
            public final /* synthetic */ lco c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                gco gcoVar2 = gcoVar;
                lco lcoVar = this.c;
                switch (b2) {
                    case 0:
                        return lco.b(lcoVar, gcoVar2);
                    default:
                        return lco.a(lcoVar, gcoVar2);
                }
            }
        });
        final byte b2 = 1;
        this.c = myh.b(new Function0(this) { // from class: hco
            public final /* synthetic */ lco c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                gco gcoVar2 = gcoVar;
                lco lcoVar = this.c;
                switch (b3) {
                    case 0:
                        return lco.b(lcoVar, gcoVar2);
                    default:
                        return lco.a(lcoVar, gcoVar2);
                }
            }
        });
        this.d = myh.b(new f32(this, xp30Var, gcoVar, otelLimits, (byte) 17));
        this.e = myh.b(new ico(this, l44Var, xp30Var, (byte) 0));
    }

    public static final vgj a(lco lcoVar, gco gcoVar) {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-otel-logger-init");
        }
        try {
            return ((y8o) lcoVar.d.getValue()).b().w0(gcoVar.a, gcoVar.b);
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    public static final paz b(lco lcoVar, gco gcoVar) {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-otel-tracer-init");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            return f6j.O(((y8o) lcoVar.d.getValue()).c(), gcoVar.a, gcoVar.b, null, 12);
        } finally {
            h18.p(jElapsedRealtime, a4a.b, "otel-tracer-init");
            if (z) {
                Trace.endSection();
            }
        }
    }
}
