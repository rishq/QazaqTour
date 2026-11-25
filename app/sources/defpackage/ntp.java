package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ntp {
    public static otp a(String str) {
        Object next;
        Iterator<E> it = otp.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((otp) next).getValue(), str));
        otp otpVar = (otp) next;
        return otpVar == null ? otp.UNKNOWN : otpVar;
    }
}
