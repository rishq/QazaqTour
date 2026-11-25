package defpackage;

import android.util.Base64;
import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q760 implements mb60, kb60, ib60, ra60, pa60, g750, c060 {
    public final /* synthetic */ byte b;

    public /* synthetic */ q760(byte b) {
        this.b = b;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 7:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                ow60Var.i(ow60Var.l(), 22, new l060((byte) 9));
                break;
            case 8:
                break;
            case 9:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        byte[] bArr = new byte[12];
        ww60.h.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) {
        q960 q960Var = (q960) ze50Var;
        yf60 yf60VarA = zf60.A();
        byte[] bArrB = ((qg60) q960Var.b.b).b();
        xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
        yf60VarA.d();
        ((zf60) yf60VarA.c).zzd = xg60VarA;
        return sb60.D("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((zf60) yf60VarA.c()).b(), te60.SYMMETRIC, ka60.b(q960Var.a.a), q960Var.d);
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            k530.l("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            ee60 ee60VarC = ee60.C(bh60VarD, jh60.c);
            if (ee60VarC.A() != 0) {
                vf30.h("Only version 0 parameters are accepted");
                return null;
            }
            int iZ = ee60VarC.z();
            if (iZ == 16 || iZ == 32) {
                return new u860(iZ, y960.a(we60Var.C()));
            }
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(iZ)));
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e);
        }
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            k530.l("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
            return null;
        }
        try {
            bh60 bh60Var = (bh60) sb60Var.e;
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            xc60 xc60VarB = xc60.B(bh60Var, jh60.c);
            if (xc60VarB.z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            xd50 xd50Var = new xd50();
            xd50Var.b(xc60VarB.D().n());
            xd50Var.g(xc60VarB.C().z());
            xd50Var.e = tc60.a((qf60) sb60Var.g);
            cc60 cc60VarN = xd50Var.n();
            xq50 xq50Var = new xq50((byte) 3);
            xq50Var.c = cc60VarN;
            xq50Var.d = sk40.l(xc60VarB.D().d());
            xq50Var.e = (Integer) sb60Var.h;
            return xq50Var.e();
        } catch (zzgwz | IllegalArgumentException unused) {
            vf30.h("Parsing AesCmacKey failed");
            return null;
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) {
        f860 f860Var = (f860) d760Var;
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        gd60 gd60VarZ = hd60.z();
        kd60 kd60VarA = ld60.A();
        md60 md60VarA = nd60.A();
        int i = f860Var.c;
        md60VarA.d();
        ((nd60) md60VarA.c).zzc = i;
        nd60 nd60Var = (nd60) md60VarA.c();
        kd60VarA.d();
        ld60.E((ld60) kd60VarA.c, nd60Var);
        int i2 = f860Var.a;
        kd60VarA.d();
        ((ld60) kd60VarA.c).zze = i2;
        ld60 ld60Var = (ld60) kd60VarA.c();
        gd60VarZ.d();
        hd60.D((hd60) gd60VarZ.c, ld60Var);
        le60 le60VarB = me60.B();
        re60 re60VarC = t960.c(f860Var);
        le60VarB.d();
        me60.G((me60) le60VarB.c, re60VarC);
        int i3 = f860Var.b;
        le60VarB.d();
        ((me60) le60VarB.c).zze = i3;
        me60 me60Var = (me60) le60VarB.c();
        gd60VarZ.d();
        hd60.E((hd60) gd60VarZ.c, me60Var);
        ve60VarZ.h(((hd60) gd60VarZ.c()).b());
        ve60VarZ.f(t960.d(f860Var.e));
        return tb60.U((we60) ve60VarZ.c());
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) throws GeneralSecurityException {
        switch (this.b) {
            case 0:
                return gg60.a((y760) ze50Var);
            default:
                lb60 lb60Var = z860.a;
                b760.a(((c960) ze50Var).a.a);
                throw null;
        }
    }
}
