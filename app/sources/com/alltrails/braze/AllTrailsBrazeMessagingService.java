package com.alltrails.braze;

import android.os.Bundle;
import com.braze.push.BrazeFirebaseMessagingService;
import com.braze.support.JsonUtils;
import com.google.firebase.messaging.RemoteMessage;
import defpackage.hhf;
import defpackage.j52;
import defpackage.ofy;
import defpackage.tfj;
import defpackage.ut3;
import defpackage.wvh;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AllTrailsBrazeMessagingService extends BrazeFirebaseMessagingService {
    public wvh b;
    public ofy c;

    @Override // android.app.Service
    public final void onCreate() {
        ut3.x0(this);
        super.onCreate();
    }

    @Override // com.braze.push.BrazeFirebaseMessagingService, com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage remoteMessage) {
        remoteMessage.getClass();
        if (BrazeFirebaseMessagingService.INSTANCE.isBrazePushNotification(remoteMessage)) {
            try {
                Bundle jsonObjectIntoBundle = JsonUtils.parseJsonObjectIntoBundle((String) ((j52) remoteMessage.Z()).get("extra"));
                String string = jsonObjectIntoBundle.getString("messageId");
                if (string != null) {
                    wvh wvhVar = this.b;
                    if (wvhVar == null) {
                        Intrinsics.l("handleBrazeLiveShareMessage");
                        throw null;
                    }
                    ((hhf) wvhVar.get()).a(jsonObjectIntoBundle, string);
                }
            } catch (Exception e) {
                ofy ofyVar = this.c;
                if (ofyVar == null) {
                    Intrinsics.l("telemetry");
                    throw null;
                }
                tfj.k(ofyVar.a(), "AllTrailsBrazeMessagingService", "Failed to process live share alert, pass through to Braze", e, null, null, 24);
            }
        } else {
            ofy ofyVar2 = this.c;
            if (ofyVar2 == null) {
                Intrinsics.l("telemetry");
                throw null;
            }
            tfj.b(ofyVar2.a(), "AllTrailsBrazeMessagingService", "Ignoring non-Braze message", null, 12);
        }
        super.onMessageReceived(remoteMessage);
    }

    @Override // com.braze.push.BrazeFirebaseMessagingService, com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String str) {
        str.getClass();
        super.onNewToken(str);
    }
}
