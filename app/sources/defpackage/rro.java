package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rro {
    public static final String a = tgj.f("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z) {
        String str = a;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z2 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z2 = true;
            }
            if (z == z2) {
                tgj.d().a(str, "Skipping component enablement for ".concat(cls.getName()));
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            tgj tgjVarD = tgj.d();
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(ServerSentEventKt.SPACE);
            sb.append(z ? "enabled" : "disabled");
            tgjVarD.a(str, sb.toString());
        } catch (Exception e) {
            tgj tgjVarD2 = tgj.d();
            StringBuilder sb2 = new StringBuilder(cls.getName());
            sb2.append("could not be ");
            sb2.append(z ? "enabled" : "disabled");
            String string = sb2.toString();
            if (tgjVarD2.a <= 3) {
                Log.d(str, string, e);
            }
        }
    }
}
