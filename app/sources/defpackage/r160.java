package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r160 implements b260, mb60, pa60, ra60, kb60, jg60, c060, eu60, g750, s750 {
    public final /* synthetic */ byte b;

    public /* synthetic */ r160(byte b) {
        this.b = b;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 9:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 0:
                sy60.c.get();
                Boolean bool = (Boolean) uy60.b.a();
                bool.getClass();
                return bool;
            case 7:
                return new vm60();
            default:
                int i = y670.a;
                try {
                    Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Object objInvoke = cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null);
                    if (objInvoke != null) {
                        return (y670) objInvoke;
                    }
                    throw null;
                } catch (Exception e) {
                    bwm.r(e);
                    return null;
                }
        }
    }

    @Override // defpackage.jg60
    public /* bridge */ /* synthetic */ Object c(String str, Provider provider) {
        return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) {
        k860 k860Var = (k860) ze50Var;
        ud60 ud60VarA = yd60.A();
        byte[] bArrB = ((qg60) k860Var.b.b).b();
        xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
        ud60VarA.d();
        ((yd60) ud60VarA.c).zzd = xg60VarA;
        return sb60.D("type.googleapis.com/google.crypto.tink.AesGcmKey", ((yd60) ud60VarA.c()).b(), te60.SYMMETRIC, x960.b(k860Var.a.b), k860Var.d);
    }

    @Override // defpackage.s750
    public void h(Object obj, d470 d470Var) {
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        switch (this.b) {
            case 2:
                if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    k530.l("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    bh60 bh60Var = (bh60) sb60Var.e;
                    jh60 jh60Var = jh60.b;
                    si60 si60Var = si60.c;
                    nf60 nf60VarB = nf60.B(bh60Var, jh60.c);
                    if (nf60VarB.z() == 0) {
                        return h960.f(k960.a(nf60VarB.C(), (qf60) sb60Var.g), (Integer) sb60Var.h);
                    }
                    throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got ".concat(String.valueOf(nf60VarB)));
                } catch (zzgwz e) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e);
                }
            default:
                if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    k530.l("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
                    return null;
                }
                try {
                    bh60 bh60Var2 = (bh60) sb60Var.e;
                    jh60 jh60Var2 = jh60.b;
                    si60 si60Var2 = si60.c;
                    tf60 tf60VarB = tf60.B(bh60Var2, jh60.c);
                    if (tf60VarB.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (tf60VarB.D().n() == 32) {
                        return m960.f(p960.b(ja60.a((qf60) sb60Var.g), tf60VarB.C().z()), sk40.l(tf60VarB.D().d()), (Integer) sb60Var.h);
                    }
                    throw new GeneralSecurityException("Only 32 byte key size is accepted");
                } catch (zzgwz unused) {
                    vf30.h("Parsing XAesGcmKey failed");
                    return null;
                }
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) {
        cc60 cc60Var = (cc60) d760Var;
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.AesCmacKey");
        yc60 yc60VarA = zc60.A();
        ad60 ad60VarA = dd60.A();
        int i = cc60Var.b;
        ad60VarA.d();
        ((dd60) ad60VarA.c).zzc = i;
        dd60 dd60Var = (dd60) ad60VarA.c();
        yc60VarA.d();
        zc60.E((zc60) yc60VarA.c, dd60Var);
        int i2 = cc60Var.a;
        yc60VarA.d();
        ((zc60) yc60VarA.c).zzd = i2;
        ve60VarZ.h(((zc60) yc60VarA.c()).b());
        ve60VarZ.f(tc60.b(cc60Var.c));
        return tb60.U((we60) ve60VarZ.c());
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) {
        k860 k860Var = (k860) ze50Var;
        return new ea60(((qg60) k860Var.b.b).b(), k860Var.c);
    }
}
