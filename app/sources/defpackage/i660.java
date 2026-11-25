package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i660 implements ga60, mb60, kb60, ib60, ra60, jg60, g750 {
    public final /* synthetic */ byte b;

    public /* synthetic */ i660(byte b) {
        this.b = b;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 7:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                ow60Var.i(ow60Var.g(), 14, new r160((byte) 11));
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.jg60
    public /* bridge */ /* synthetic */ Object c(String str, Provider provider) {
        return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
    }

    @Override // defpackage.ga60
    public kg60 d(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // defpackage.ga60
    public boolean e(Class cls) {
        return false;
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) {
        switch (this.b) {
            case 1:
                v860 v860Var = (v860) ze50Var;
                lb60 lb60Var = w860.a;
                return z960.f.get() != null ? new z960(((qg60) v860Var.b.b).b(), v860Var.c.b()) : new ea60(((qg60) v860Var.b.b).b(), v860Var.c.b(), (byte) 3);
            default:
                q960 q960Var = (q960) ze50Var;
                lb60 lb60Var2 = r960.a;
                return ((Cipher) z960.f.get()) != null ? new ea60(((qg60) q960Var.b.b).b(), q960Var.c.b(), (byte) 1) : new ea60(((qg60) q960Var.b.b).b(), q960Var.c.b(), (byte) 4);
        }
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            k530.l("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            if (dg60.B(bh60VarD, jh60.c).z() == 0) {
                return new s960(ka60.a(we60Var.C()));
            }
            vf30.h("Only version 0 parameters are accepted");
            return null;
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e);
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) {
        u860 u860Var = (u860) d760Var;
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        de60 de60VarB = ee60.B();
        int i = u860Var.a;
        de60VarB.d();
        ((ee60) de60VarB.c).zzc = i;
        ve60VarZ.h(((ee60) de60VarB.c()).b());
        ve60VarZ.f(y960.b(u860Var.b));
        return tb60.U((we60) ve60VarZ.c());
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) {
        ac60 ac60Var = (ac60) ze50Var;
        wc60 wc60VarA = xc60.A();
        cc60 cc60Var = ac60Var.a;
        ad60 ad60VarA = dd60.A();
        int i = cc60Var.b;
        ad60VarA.d();
        ((dd60) ad60VarA.c).zzc = i;
        dd60 dd60Var = (dd60) ad60VarA.c();
        wc60VarA.d();
        xc60.G((xc60) wc60VarA.c, dd60Var);
        byte[] bArrB = ((qg60) ac60Var.b.b).b();
        xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
        wc60VarA.d();
        ((xc60) wc60VarA.c).zze = xg60VarA;
        return sb60.D("type.googleapis.com/google.crypto.tink.AesCmacKey", ((xc60) wc60VarA.c()).b(), te60.SYMMETRIC, tc60.b(ac60Var.a.c), ac60Var.d);
    }
}
