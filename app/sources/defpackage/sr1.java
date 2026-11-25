package defpackage;

import android.app.Service;
import android.content.Context;
import com.appsflyer.AppsFlyerLib;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sr1 implements a350, c060 {
    public final Context b;

    public sr1(Service service) {
        Context applicationContext = service.getApplicationContext();
        cn1.x(applicationContext);
        this.b = applicationContext;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((l150) obj).C(this.b);
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        new as30();
        return new fz50(this.b);
    }

    public String c() {
        return AppsFlyerLib.getInstance().getAppsFlyerUID(this.b.getApplicationContext());
    }

    public String d(long j) {
        ri1.a.getClass();
        String strA = ri1.a(this.b);
        zdg zdgVar = zdg.c;
        String strA2 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
        return new oeg(strA, d6e.j(j, "photos/", "/image"), zdgVar, tdg.b, strA2, false, null, false, false, null, null, null, null, null, null, 65504).p;
    }

    public /* synthetic */ sr1(Context context) {
        this.b = context;
    }
}
