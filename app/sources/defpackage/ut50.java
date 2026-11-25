package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.client.zzfq;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ut50 {
    public final Context a;
    public final VersionInfoParcel b;
    public final ScheduledExecutorService c;
    public final ClientApi d = new ClientApi();
    public ui40 e;
    public final vl8 f;

    public ut50(Context context, VersionInfoParcel versionInfoParcel, ScheduledExecutorService scheduledExecutorService, vl8 vl8Var) {
        this.a = context;
        this.b = versionInfoParcel;
        this.c = scheduledExecutorService;
        this.f = vl8Var;
    }

    public static lt50 b() {
        qa40 qa40Var = xa40.w;
        qb40 qb40Var = qb40.d;
        return new lt50(((Long) qb40Var.c.a(qa40Var)).longValue(), ((Long) qb40Var.c.a(xa40.x)).longValue());
    }

    public final kt50 a(zzfq zzfqVar, es40 es40Var) {
        jo adFormat = jo.getAdFormat(zzfqVar.c);
        if (adFormat == null) {
            return null;
        }
        int iOrdinal = adFormat.ordinal();
        Context context = this.a;
        ClientApi clientApi = this.d;
        VersionInfoParcel versionInfoParcel = this.b;
        if (iOrdinal == 1) {
            return new kt50(clientApi, context, versionInfoParcel.d, this.e, zzfqVar, es40Var, this.c, b(), this.f, (byte) 1);
        }
        if (iOrdinal == 2) {
            return new kt50(clientApi, context, versionInfoParcel.d, this.e, zzfqVar, es40Var, this.c, b(), this.f, (byte) 2);
        }
        if (iOrdinal != 5) {
            return null;
        }
        return new kt50(clientApi, context, versionInfoParcel.d, this.e, zzfqVar, es40Var, this.c, b(), this.f, (byte) 0);
    }
}
