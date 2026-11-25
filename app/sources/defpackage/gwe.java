package defpackage;

import android.app.Activity;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gwe {
    public final iwp a;
    public final hwp b;
    public final ofy c;

    static {
        dgh[] dghVarArr = hwp.d;
        dgh[] dghVarArr2 = iwp.d;
    }

    public gwe(iwp iwpVar, hwp hwpVar, ofy ofyVar) {
        ofyVar.getClass();
        this.a = iwpVar;
        this.b = hwpVar;
        this.c = ofyVar;
    }

    public final w9w a(Activity activity) {
        w9w w9wVar;
        activity.getClass();
        jwp jwpVar = Build.VERSION.SDK_INT >= 33 ? this.a : this.b;
        String permissionString = jwpVar.b().getPermissionString();
        if (szr.n(activity, permissionString) == 0) {
            w9wVar = w9w.GRANTED;
        } else if (jwpVar.a()) {
            w9wVar = szr.S(activity, permissionString) ? w9w.SHOW_RATIONALE : w9w.PERMANENTLY_DENIED;
        } else {
            w9wVar = w9w.NOT_YET_PROMPTED;
        }
        tfj.i(this.c.a(), "GetShowPhotosPermissionUseCase", "Permission status " + w9wVar, null, 12);
        return w9wVar;
    }
}
