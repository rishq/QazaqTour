package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import defpackage.fbu;
import defpackage.k530;
import defpackage.qg30;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class IntegrityServiceException extends ApiException {
    public final Throwable c;

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    /* JADX WARN: Illegal instructions before constructor call */
    public IntegrityServiceException(Throwable th, int i) {
        String strJ;
        Locale locale = Locale.ROOT;
        HashMap map = qg30.a;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            HashMap map2 = qg30.b;
            if (map2.containsKey(numValueOf)) {
                strJ = fbu.j((String) map.get(numValueOf), " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/IntegrityErrorCode.html#", (String) map2.get(numValueOf), ")");
            } else {
                strJ = "";
            }
        } else {
            strJ = "";
        }
        super(new Status(i, "Integrity API error (" + i + "): " + strJ + ".", null, null));
        if (i != 0) {
            this.c = th;
        } else {
            k530.l("ErrorCode should not be 0.");
            throw null;
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.c;
    }
}
