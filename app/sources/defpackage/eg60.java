package defpackage;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eg60 {
    public static final t0b d = new t0b((byte) 14);
    public final SecretKeySpec a;
    public final int b;
    public final int c;

    public eg60(byte[] bArr, int i) throws GeneralSecurityException {
        if (!tj50.a(2)) {
            vf30.h("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        iq50.b(bArr.length);
        this.a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) d.get()).getBlockSize();
        this.c = blockSize;
        if (i <= blockSize) {
            this.b = i;
        } else {
            vf30.h("invalid IV size");
            throw null;
        }
    }
}
