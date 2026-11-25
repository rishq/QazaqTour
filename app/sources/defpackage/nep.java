package defpackage;

import android.app.Notification;
import android.content.Context;
import androidx.core.graphics.drawable.IconCompat;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nep {
    public final WeakReference a;
    public final b9n b;
    public final ofy c;

    public nep(WeakReference weakReference, b9n b9nVar, ofy ofyVar) {
        this.a = weakReference;
        this.b = b9nVar;
        this.c = ofyVar;
    }

    public final void a(qep qepVar) {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        boolean z = qepVar instanceof pep;
        b9n b9nVar = this.b;
        if (!z) {
            b9nVar.d(((int) qepVar.f().a) + 1);
            return;
        }
        pep pepVar = (pep) qepVar;
        php phpVar = pepVar.a;
        int i = pepVar.b;
        int i2 = ((int) phpVar.a) + 1;
        tfj.b(this.c.a(), "ParkImagePreCachePersistentNotification", fbu.f(i, "Updating notification with progress "), null, 12);
        String strA = b9nVar.a();
        String strC = b9nVar.c();
        String str = phpVar.b;
        IconCompat iconCompatA = IconCompat.a(R.drawable.ic_denali_download_map_subtle, context);
        str.getClass();
        d8n d8nVar = new d8n(context, strA);
        d8nVar.e = d8n.e("DEBUG - Park image precache");
        d8nVar.f = d8n.e(str);
        d8nVar.r = strC;
        d8nVar.v = "progress";
        d8nVar.I = nh60.v(iconCompatA, d8nVar.a);
        d8nVar.l(8, true);
        d8nVar.l(2, true);
        d8nVar.l(16, false);
        d8nVar.H = true;
        d8nVar.E = (byte) 1;
        d8nVar.p = 100;
        d8nVar.q = i;
        Notification notificationC = d8nVar.c();
        notificationC.getClass();
        b9nVar.b(i2, notificationC);
    }
}
