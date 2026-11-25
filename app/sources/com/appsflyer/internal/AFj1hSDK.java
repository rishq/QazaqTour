package com.appsflyer.internal;

import defpackage.dn3;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class AFj1hSDK implements AFj1iSDK {
    @Override // com.appsflyer.internal.AFj1iSDK
    public final String getMediationNetwork() {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            Field declaredField = dn3.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            obj.getClass();
            fctVar = (String) obj;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = "";
        }
        return (String) fctVar;
    }
}
