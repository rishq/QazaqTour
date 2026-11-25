package defpackage;

import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p3d implements l7o {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FirebaseMessaging c;

    public /* synthetic */ p3d(FirebaseMessaging firebaseMessaging, byte b) {
        this.b = b;
        this.c = firebaseMessaging;
    }

    @Override // defpackage.l7o
    public final void onSuccess(Object obj) {
        byte b = this.b;
        FirebaseMessaging firebaseMessaging = this.c;
        switch (b) {
            case 0:
                firebaseMessaging.lambda$new$3((e7z) obj);
                break;
            default:
                firebaseMessaging.lambda$handleProxiedNotificationData$5((CloudMessage) obj);
                break;
        }
    }
}
