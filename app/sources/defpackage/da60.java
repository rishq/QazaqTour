package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class da60 extends o7 {
    public final /* synthetic */ byte c;

    public da60(byte[] bArr, byte b) throws GeneralSecurityException {
        this.c = b;
        if (!tj50.a(1)) {
            vf30.h("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        this.a = z(1, bArr);
        this.b = z(0, bArr);
    }

    @Override // defpackage.o7
    public final ca60 z(int i, byte[] bArr) {
        switch (this.c) {
            case 0:
                return new ca60(bArr, i, (byte) 0);
            default:
                return new ca60(bArr, i, (byte) 1);
        }
    }
}
