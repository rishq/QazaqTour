package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tvp {
    public final vy2 a;
    public final xxg b;
    public final long c;
    public ScheduledFuture d;
    public volatile boolean e;

    public tvp(vy2 vy2Var, xxg xxgVar, long j) {
        this.a = vy2Var;
        this.b = xxgVar;
        this.c = j;
    }

    public static final void a(tvp tvpVar, f32 f32Var) {
        if (tvpVar.e) {
            return;
        }
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-snapshot-session");
        }
        try {
            try {
                f32Var.invoke();
            } catch (Exception e) {
                ((zxg) tvpVar.b).c(hxg.d, e);
            }
            Unit unit = Unit.a;
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }
}
