package defpackage;

import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.movement.GoogleActivityRecognition;
import com.mapbox.maps.MapboxLogger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j23 implements Expected.Action, pox, b5o {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ j23(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    public void a(long j, long j2) {
        if (Double.valueOf(j2 / j).equals(Double.valueOf(1.0d))) {
            d6e.C("Completed caching ", this.c, "EducationVideoCache");
        }
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        byte b = this.b;
        String str = this.c;
        e7z e7zVar = (e7z) obj;
        switch (b) {
            case 1:
                return FirebaseMessaging.lambda$subscribeToTopic$10(str, e7zVar);
            default:
                return FirebaseMessaging.lambda$unsubscribeFromTopic$11(str, e7zVar);
        }
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        GoogleActivityRecognition.Companion.withLogs$lambda$7(this.c, exc);
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        String str = (String) obj;
        String str2 = this.c;
        str2.getClass();
        str.getClass();
        MapboxLogger.logW("BaseAnnotationNode", "Failed to set slot property for layer " + str2 + ": " + str);
    }
}
