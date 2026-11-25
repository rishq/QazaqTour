package defpackage;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jq50 {
    public static final String a(byte[] bArr, byte[] bArr2, String str, ia50 ia50Var) {
        xd50 xd50VarB;
        if (str != null) {
            try {
                try {
                    xd50VarB = td50.b(new gfz((Object) new ByteArrayInputStream(Base64.decode(str, 11)), (byte) 27));
                } catch (IOException unused) {
                    throw new GeneralSecurityException("Parse keyset failed");
                }
            } catch (GeneralSecurityException e) {
                zvz.N("Failed to get keysethandle".concat(e.toString()));
                g470.A.g.h("CryptoUtils.getHandle", e);
                xd50VarB = null;
            }
            if (xd50VarB != null) {
                try {
                    byte[] bArrF = ((s660) xd50VarB.k(t760.a())).f(bArr, bArr2);
                    ia50Var.a.put("ds", "1");
                    return new String(bArrF, "UTF-8");
                } catch (UnsupportedEncodingException | UnsupportedOperationException | GeneralSecurityException e2) {
                    zvz.N("Failed to decrypt ".concat(e2.toString()));
                    g470.A.g.h("CryptoUtils.decrypt", e2);
                    ia50Var.a.put("dsf", e2.toString());
                }
            }
        }
        return null;
    }
}
