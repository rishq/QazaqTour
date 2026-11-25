package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rw implements d98 {
    public final d98 b;
    public final byte[] c;
    public final byte[] d;
    public CipherInputStream e;

    public rw(d98 d98Var, byte[] bArr, byte[] bArr2) {
        this.b = d98Var;
        this.c = bArr;
        this.d = bArr2;
    }

    @Override // defpackage.d98
    public final void close() {
        if (this.e != null) {
            this.e = null;
            this.b.close();
        }
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.c, "AES"), new IvParameterSpec(this.d));
                f98 f98Var = new f98(this.b, j98Var);
                this.e = new CipherInputStream(f98Var, cipher);
                if (f98Var.e) {
                    return -1L;
                }
                f98Var.b.e(f98Var.c);
                f98Var.e = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                i1f.q(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            i1f.q(e2);
            return 0L;
        }
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        return this.b.getUri();
    }

    @Override // defpackage.d98
    public final Map h() {
        return this.b.h();
    }

    @Override // defpackage.d98
    public final void n(nl8 nl8Var) {
        nl8Var.getClass();
        this.b.n(nl8Var);
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.e.getClass();
        int i3 = this.e.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }
}
