package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o640 {
    public final r640 a;
    public final p640 b = new p640("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");

    public o640(r640 r640Var) {
        this.a = r640Var;
    }

    public static void a(Context context, String str, to toVar, gc50 gc50Var) {
        cn1.y(context, "Context cannot be null.");
        cn1.y(str, "adUnitId cannot be null.");
        cn1.t("#008 Must be called on the main UI thread.");
        xa40.a(context);
        if (((Boolean) ac40.b.e()).booleanValue()) {
            if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                z740.b.execute(new hb4(context, str, toVar, false, gc50Var, (byte) 6));
                return;
            }
        }
        new k3l(context, str, toVar.a, gc50Var).Q();
    }
}
