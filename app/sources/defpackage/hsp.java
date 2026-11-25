package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hsp implements gsp {
    public final tvp a;
    public final cr4 b;
    public final zrv c;
    public final ltp d;
    public final AtomicBoolean e;

    public hsp(tvp tvpVar, cr4 cr4Var, zrv zrvVar, ltp ltpVar) {
        zrvVar.getClass();
        this.a = tvpVar;
        this.b = cr4Var;
        this.c = zrvVar;
        this.d = ltpVar;
        this.e = new AtomicBoolean(true);
    }

    public final isa a(xsv xsvVar, lbr lbrVar, wef wefVar) {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-on-session-cache");
        }
        try {
            String str = xsvVar.a;
            xsv xsvVar2 = this.c.b.e;
            boolean zEquals = str.equals(xsvVar2 != null ? xsvVar2.a : "");
            isa isaVar = null;
            if (!zEquals) {
                return null;
            }
            isa isaVar2 = (isa) wefVar.invoke(lbrVar, Long.valueOf(this.b.d()), xsvVar);
            if (isaVar2 != null) {
                ltp ltpVar = this.d;
                ltpVar.b.c(isaVar2, ltp.a(ltpVar, vsx.SESSION, otp.SESSION, null, 8), null);
                isaVar = isaVar2;
            }
            return isaVar;
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }
}
