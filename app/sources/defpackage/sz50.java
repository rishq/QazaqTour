package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sz50 implements b260, mb60, pa60, ra60, jg60, g750, u350 {
    public final /* synthetic */ byte b;

    public /* synthetic */ sz50(byte b) {
        this.b = b;
    }

    public static String d(byte[] bArr, int i, int i2) {
        int i3;
        int length = bArr.length;
        if ((((length - i) - i2) | i | i2) < 0) {
            ea20.k("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(i2)});
            return null;
        }
        int i4 = i + i2;
        char[] cArr = new char[i2];
        int i5 = 0;
        while (i < i4) {
            byte b = bArr[i];
            if (b < 0) {
                break;
            }
            i++;
            cArr[i5] = (char) b;
            i5++;
        }
        int i6 = i5;
        while (i < i4) {
            int i7 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                cArr[i6] = (char) b2;
                i6++;
                i = i7;
                while (i < i4) {
                    byte b3 = bArr[i];
                    if (b3 < 0) {
                        break;
                    }
                    i++;
                    cArr[i6] = (char) b3;
                    i6++;
                }
            } else {
                if (b2 < -32) {
                    if (i7 >= i4) {
                        vf30.j("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    i3 = i6 + 1;
                    i += 2;
                    cs50.e(b2, bArr[i7], cArr, i6);
                } else if (b2 < -16) {
                    if (i7 >= i4 - 1) {
                        vf30.j("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    i3 = i6 + 1;
                    int i8 = i + 2;
                    i += 3;
                    cs50.d(b2, bArr[i7], bArr[i8], cArr, i6);
                } else {
                    if (i7 >= i4 - 2) {
                        vf30.j("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    byte b4 = bArr[i7];
                    int i9 = i + 3;
                    byte b5 = bArr[i + 2];
                    i += 4;
                    cs50.b(b2, b4, b5, bArr[i9], cArr, i6);
                    i6 += 2;
                }
                i6 = i3;
            }
        }
        return new String(cArr, 0, i6);
    }

    public static final String e(ByteBuffer byteBuffer, int i, int i2) throws zzgwz {
        int i3;
        if ((((byteBuffer.limit() - i) - i2) | i | i2) < 0) {
            ea20.k("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)});
            return null;
        }
        int i4 = i + i2;
        char[] cArr = new char[i2];
        int i5 = 0;
        while (i < i4) {
            byte b = byteBuffer.get(i);
            if (b < 0) {
                break;
            }
            i++;
            cArr[i5] = (char) b;
            i5++;
        }
        int i6 = i5;
        while (i < i4) {
            int i7 = i + 1;
            byte b2 = byteBuffer.get(i);
            if (b2 >= 0) {
                cArr[i6] = (char) b2;
                i6++;
                i = i7;
                while (i < i4) {
                    byte b3 = byteBuffer.get(i);
                    if (b3 < 0) {
                        break;
                    }
                    i++;
                    cArr[i6] = (char) b3;
                    i6++;
                }
            } else {
                if (b2 < -32) {
                    if (i7 >= i4) {
                        vf30.j("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    i3 = i6 + 1;
                    i += 2;
                    cs50.e(b2, byteBuffer.get(i7), cArr, i6);
                } else if (b2 < -16) {
                    if (i7 >= i4 - 1) {
                        vf30.j("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    i3 = i6 + 1;
                    int i8 = i + 2;
                    i += 3;
                    cs50.d(b2, byteBuffer.get(i7), byteBuffer.get(i8), cArr, i6);
                } else {
                    if (i7 >= i4 - 2) {
                        vf30.j("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    byte b4 = byteBuffer.get(i7);
                    int i9 = i + 3;
                    byte b5 = byteBuffer.get(i + 2);
                    i += 4;
                    cs50.b(b2, b4, b5, byteBuffer.get(i9), cArr, i6);
                    i6 += 2;
                }
                i6 = i3;
            }
        }
        return new String(cArr, 0, i6);
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 8:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                ow60Var.i(ow60Var.g(), 1, new sz50((byte) 9));
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            default:
                ((m470) obj).getClass();
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        cw60.c.get();
        return Integer.valueOf((int) ((Long) fw60.Z.a()).longValue());
    }

    @Override // defpackage.jg60
    public /* bridge */ /* synthetic */ Object c(String str, Provider provider) {
        return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) {
        g860 g860Var = (g860) ze50Var;
        od60 od60VarA = pd60.A();
        j860 j860Var = g860Var.a;
        sd60 sd60VarA = td60.A();
        int i = j860Var.b;
        sd60VarA.d();
        ((td60) sd60VarA.c).zzc = i;
        td60 td60Var = (td60) sd60VarA.c();
        od60VarA.d();
        pd60.G((pd60) od60VarA.c, td60Var);
        byte[] bArrB = ((qg60) g860Var.b.b).b();
        xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
        od60VarA.d();
        ((pd60) od60VarA.c).zzf = xg60VarA;
        return sb60.D("type.googleapis.com/google.crypto.tink.AesEaxKey", ((pd60) od60VarA.c()).b(), te60.SYMMETRIC, u960.b(g860Var.a.c), g860Var.d);
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        switch (this.b) {
            case 2:
                if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    k530.l("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    bh60 bh60Var = (bh60) sb60Var.e;
                    jh60 jh60Var = jh60.b;
                    si60 si60Var = si60.c;
                    hf60 hf60VarB = hf60.B(bh60Var, jh60.c);
                    if (hf60VarB.z() == 0) {
                        return c960.f(new d960(hf60VarB.C().C(), g960.a((qf60) sb60Var.g)), (Integer) sb60Var.h);
                    }
                    throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(hf60VarB)));
                } catch (zzgwz e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
                }
            default:
                if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    k530.l("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
                    return null;
                }
                try {
                    bh60 bh60Var2 = (bh60) sb60Var.e;
                    jh60 jh60Var2 = jh60.b;
                    si60 si60Var2 = si60.c;
                    ge60 ge60VarB = ge60.B(bh60Var2, jh60.c);
                    if (ge60VarB.z() == 0) {
                        return v860.f(aa60.a((qf60) sb60Var.g), sk40.l(ge60VarB.C().d()), (Integer) sb60Var.h);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (zzgwz unused) {
                    vf30.h("Parsing ChaCha20Poly1305Key failed");
                    return null;
                }
        }
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) throws GeneralSecurityException {
        switch (this.b) {
            case 1:
                m960 m960Var = (m960) ze50Var;
                return new fa60(((qg60) m960Var.b.b).b(), m960Var.c, m960Var.a.b);
            default:
                gc60 gc60Var = new gc60();
                if (tj50.a(2)) {
                    return gc60Var;
                }
                vf30.h("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                return null;
        }
    }
}
