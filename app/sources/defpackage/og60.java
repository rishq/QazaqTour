package defpackage;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class og60 extends ThreadLocal {
    public final /* synthetic */ uc50 a;

    public og60(uc50 uc50Var) {
        this.a = uc50Var;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        uc50 uc50Var = this.a;
        try {
            ig60 ig60Var = ig60.c;
            Mac mac = (Mac) ig60Var.a.l((String) uc50Var.e);
            mac.init((SecretKeySpec) uc50Var.f);
            return mac;
        } catch (GeneralSecurityException e) {
            bwm.r(e);
            return null;
        }
    }
}
