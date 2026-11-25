package defpackage;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class df50 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public df50(qk40 qk40Var, String str, String str2) {
        this.b = (byte) 2;
        this.c = str;
        this.d = str2;
        this.e = qk40Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                cg50 cg50Var = (cg50) obj2;
                Activity activity = (Activity) obj;
                eu30 eu30Var = (eu30) obj3;
                HashMap map = new HashMap();
                map.put("dialog_action", "confirm");
                cg50Var.g4(cg50Var.g, "rtsdc", map);
                o570 o570Var = g470.A.e;
                Intent intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                activity.startActivity(intent);
                cg50Var.h4();
                if (eu30Var != null) {
                    eu30Var.n();
                }
                break;
            case 1:
                cg50 cg50Var2 = (cg50) obj2;
                HashMap map2 = new HashMap();
                map2.put("dialog_action", "confirm");
                cg50Var2.g4(cg50Var2.g, "dialog_click", map2);
                cg50Var2.i4((Activity) obj, (eu30) obj3);
                break;
            default:
                qk40 qk40Var = (qk40) obj3;
                DownloadManager downloadManager = (DownloadManager) qk40Var.g.getSystemService("download");
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse((String) obj2));
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, (String) obj);
                    m170 m170Var = g470.A.c;
                    request.allowScanningByMediaScanner();
                    request.setNotificationVisibility(1);
                    downloadManager.enqueue(request);
                } catch (IllegalStateException unused) {
                    qk40Var.O("Could not store picture.");
                }
                break;
        }
    }

    public /* synthetic */ df50(cg50 cg50Var, Activity activity, eu30 eu30Var, byte b) {
        this.b = b;
        this.c = cg50Var;
        this.d = activity;
        this.e = eu30Var;
    }
}
