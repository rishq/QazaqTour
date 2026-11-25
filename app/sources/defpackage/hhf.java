package defpackage;

import android.os.Bundle;
import androidx.core.app.NotificationManagerCompat;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hhf {
    public final dti a;
    public final hz0 b;
    public final NotificationManagerCompat c;
    public final to6 d;

    public hhf(dti dtiVar, hz0 hz0Var, NotificationManagerCompat notificationManagerCompat, to6 to6Var) {
        dtiVar.getClass();
        hz0Var.getClass();
        notificationManagerCompat.getClass();
        to6Var.getClass();
        this.a = dtiVar;
        this.b = hz0Var;
        this.c = notificationManagerCompat;
        this.d = to6Var;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d A[PHI: r0
  0x000d: PHI (r0v2 hti) = (r0v0 hti), (r0v1 hti) binds: [B:3:0x000b, B:6:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(Bundle bundle, String str) {
        hti htiVar;
        hti htiVar2 = hti.CHEER;
        Continuation continuation = null;
        if (str.equals(htiVar2.getKey())) {
            htiVar = htiVar2;
        } else {
            htiVar2 = hti.CHECK;
            if (str.equals(htiVar2.getKey())) {
                htiVar = htiVar2;
            } else {
                htiVar = null;
            }
        }
        if (htiVar != null) {
            ln1.f0(this.d, null, null, new snc(this, bundle, htiVar, continuation, (byte) 9), 3);
        }
    }
}
