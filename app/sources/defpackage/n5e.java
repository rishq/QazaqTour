package defpackage;

import android.location.Location;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n5e implements OnCompleteListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q5e c;

    public /* synthetic */ n5e(q5e q5eVar, byte b) {
        this.b = b;
        this.c = q5eVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.b;
        q5e q5eVar = this.c;
        switch (b) {
            case 0:
                task.getClass();
                if (!task.isSuccessful()) {
                    tfj.h(q5eVar.o.a(), "FusedLocationVendor", "Failed flushing pending locations - ".concat(v5g.M(task)), null, null, null, 28);
                }
                break;
            case 1:
                ofy ofyVar = q5eVar.o;
                task.getClass();
                if (task.isSuccessful()) {
                    Location location = (Location) task.getResult();
                    if (location != null) {
                        if (location.getTime() < System.currentTimeMillis() - CoreConstants.MILLIS_IN_ONE_HOUR) {
                            location.setAccuracy(1000.0f);
                        }
                        tfj.b(ofyVar.a(), "FusedLocationVendor", "Providing starter location: " + (System.currentTimeMillis() - location.getTime()) + " old, " + location.getAccuracy() + " accuracy", null, 12);
                        q5eVar.a(location);
                        q5eVar.f = true;
                    } else {
                        tfj.k(ofyVar.a(), "FusedLocationVendor", v5g.M(task), task.getException(), null, null, 24);
                    }
                }
                break;
            default:
                ofy ofyVar2 = q5eVar.o;
                task.getClass();
                if (task.isSuccessful()) {
                    tfj.b(ofyVar2.a(), "FusedLocationVendor", "onConnected", null, 12);
                } else {
                    String strM = v5g.M(task);
                    tfj.k(ofyVar2.a(), "FusedLocationVendor", "Unable to connect to API Client: ".concat(strM), null, null, null, 28);
                    for (g9j g9jVar : q5eVar.b) {
                        try {
                            g9jVar.a(strM);
                        } catch (Exception e) {
                            tfj.k(ofyVar2.a(), "FusedLocationVendor", "Error sending onLocationVendorFailed to " + g9jVar, e, null, null, 24);
                        }
                    }
                }
                break;
        }
    }
}
