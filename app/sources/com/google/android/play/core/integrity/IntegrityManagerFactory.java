package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.eh30;
import defpackage.qvy;
import defpackage.sm30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class IntegrityManagerFactory {
    public static IntegrityManager create(Context context) {
        qvy qvyVar;
        synchronized (sm30.class) {
            qvyVar = sm30.a;
            if (qvyVar == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                qvyVar = new qvy(context);
                sm30.a = qvyVar;
            }
        }
        return (IntegrityManager) ((eh30) qvyVar.c).a();
    }
}
