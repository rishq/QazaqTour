package defpackage;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jyg {
    public static void a(Context context, String str, to toVar, oyg oygVar) {
        cn1.y(context, "Context cannot be null.");
        cn1.y(str, "AdUnitId cannot be null.");
        cn1.y(toVar, "AdRequest cannot be null.");
        cn1.t("#008 Must be called on the main UI thread.");
        xa40.a(context);
        if (((Boolean) ac40.g.e()).booleanValue()) {
            if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                z740.b.execute(new hb4(context, str, toVar, false, oygVar, (byte) 3));
                return;
            }
        }
        new bh40(context, str).c(toVar.a, oygVar);
    }

    public abstract void b(Activity activity);
}
