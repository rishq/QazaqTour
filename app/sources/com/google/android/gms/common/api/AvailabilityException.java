package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import defpackage.cn1;
import defpackage.e52;
import defpackage.hig;
import defpackage.j52;
import defpackage.ti1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class AvailabilityException extends Exception {
    public final j52 b;

    public AvailabilityException(j52 j52Var) {
        this.b = j52Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        ArrayList arrayList = new ArrayList();
        j52 j52Var = this.b;
        Iterator it = ((e52) j52Var.keySet()).iterator();
        boolean z = true;
        while (true) {
            hig higVar = (hig) it;
            if (!higVar.hasNext()) {
                break;
            }
            ti1 ti1Var = (ti1) higVar.next();
            ConnectionResult connectionResult = (ConnectionResult) j52Var.get(ti1Var);
            cn1.x(connectionResult);
            z &= !connectionResult.isSuccess();
            String str = ti1Var.b.b;
            String strValueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(str.length() + 2 + strValueOf.length());
            sb.append(str);
            sb.append(": ");
            sb.append(strValueOf);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        if (z) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }
}
