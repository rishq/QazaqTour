package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Provider;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t360 implements b260, mb60, pa60, kb60, ib60, jg60, it60, g750 {
    public final /* synthetic */ byte b;

    public /* synthetic */ t360(byte b) {
        this.b = b;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 9:
                break;
            case 10:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        ey60.c.get();
        Boolean bool = (Boolean) iy60.a.a();
        bool.getClass();
        return bool;
    }

    @Override // defpackage.jg60
    public /* bridge */ /* synthetic */ Object c(String str, Provider provider) {
        return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
    }

    @Override // defpackage.it60
    public boolean d(Class cls) {
        return false;
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) {
        switch (this.b) {
            case 1:
                o860 o860Var = (o860) ze50Var;
                return new la60(((qg60) o860Var.b.b).b(), o860Var.c.b());
            default:
                m960 m960Var = (m960) ze50Var;
                return new fa60(((qg60) m960Var.b.b).b(), m960Var.c, m960Var.a.b);
        }
    }

    @Override // defpackage.it60
    public nu60 h(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            k530.l("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            zc60 zc60VarB = zc60.B(bh60VarD, jh60.c);
            xd50 xd50Var = new xd50();
            xd50Var.b(zc60VarB.z());
            xd50Var.g(zc60VarB.C().z());
            xd50Var.e = tc60.a(we60Var.C());
            return xd50Var.n();
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e);
        }
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            k530.l("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            bh60 bh60Var = (bh60) sb60Var.e;
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            yd60 yd60VarB = yd60.B(bh60Var, jh60.c);
            if (yd60VarB.z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            gi40 gi40Var = new gi40((byte) 24);
            gi40Var.t(yd60VarB.C().n());
            gi40Var.l();
            gi40Var.w();
            gi40Var.f = x960.a((qf60) sb60Var.g);
            n860 n860VarJ = gi40Var.J();
            xq50 xq50Var = new xq50((byte) 2);
            xq50Var.c = n860VarJ;
            xq50Var.d = sk40.l(yd60VarB.C().d());
            xq50Var.e = (Integer) sb60Var.h;
            return xq50Var.d();
        } catch (zzgwz unused) {
            vf30.h("Parsing AesGcmKey failed");
            return null;
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) {
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        ve60VarZ.h(dg60.A().b());
        ve60VarZ.f(ka60.b(((s960) d760Var).a));
        return tb60.U((we60) ve60VarZ.c());
    }
}
