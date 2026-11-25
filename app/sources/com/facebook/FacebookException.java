package com.facebook;

import defpackage.bhc;
import defpackage.ehc;
import defpackage.jk3;
import defpackage.y8c;
import java.util.Random;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/FacebookException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class FacebookException extends RuntimeException {
    public FacebookException(String str) {
        super(str);
        Random random = new Random();
        if (str == null || !y8c.o.get() || random.nextInt(100) <= 50) {
            return;
        }
        ehc ehcVar = ehc.a;
        ehc.a(new jk3(str), bhc.ErrorReport);
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? "" : message;
    }

    public FacebookException() {
    }
}
