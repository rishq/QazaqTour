package io.embrace.android.embracesdk.internal.instrumentation.bytecode;

import android.os.Bundle;
import com.google.firebase.messaging.RemoteMessage;
import defpackage.hpk;
import defpackage.iaj;
import defpackage.obw;
import defpackage.qwg;
import defpackage.tuc;
import defpackage.usr;
import defpackage.vsr;
import defpackage.xsr;
import defpackage.zxg;
import io.ktor.http.ContentType;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/bytecode/FcmBytecodeEntrypoint;", "", "<init>", "()V", "onMessageReceived", "", ContentType.Message.TYPE, "Lcom/google/firebase/messaging/RemoteMessage;", "embrace-android-instrumentation-fcm"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FcmBytecodeEntrypoint {
    public static final FcmBytecodeEntrypoint INSTANCE = new FcmBytecodeEntrypoint();

    private FcmBytecodeEntrypoint() {
    }

    public static final void onMessageReceived(RemoteMessage message) {
        message.getClass();
        xsr xsrVar = iaj.a;
        if (xsrVar != null) {
            try {
                Bundle bundle = message.b;
                if (message.d == null && hpk.C(bundle)) {
                    message.d = new tuc(new hpk(bundle));
                }
                tuc tucVar = message.d;
                usr usrVar = vsr.Builder;
                boolean z = true;
                boolean z2 = !((obw) message.Z()).isEmpty();
                if (tucVar == null) {
                    z = false;
                }
                usrVar.getClass();
                vsr vsrVarA = usr.a(z2, z);
                String str = tucVar != null ? (String) tucVar.b : null;
                String str2 = tucVar != null ? (String) tucVar.c : null;
                String string = bundle.getString("from");
                String string2 = bundle.getString("google.message_id");
                if (string2 == null) {
                    string2 = bundle.getString("message_id");
                }
                xsrVar.g(str, str2, string, string2, tucVar != null ? (Integer) tucVar.d : null, vsrVarA);
            } catch (Exception e) {
                ((zxg) xsrVar.e).c(qwg.d, e);
            }
        }
    }
}
