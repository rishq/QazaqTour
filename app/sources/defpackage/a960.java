package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a960 implements mb60, ib60, ra60, pa60, kb60, g750 {
    public final /* synthetic */ byte b;

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 6:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                ow60Var.i(ow60Var.l(), 24, new t360((byte) 11));
                break;
            case 7:
                break;
            case 8:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) {
        o860 o860Var = (o860) ze50Var;
        be60 be60VarA = ce60.A();
        byte[] bArrB = ((qg60) o860Var.b.b).b();
        xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
        be60VarA.d();
        ((ce60) be60VarA.c).zzd = xg60VarA;
        return sb60.D("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((ce60) be60VarA.c()).b(), te60.SYMMETRIC, y960.b(o860Var.a.b), o860Var.d);
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            k530.l("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            hd60 hd60VarA = hd60.A(bh60VarD, jh60.c);
            if (hd60VarA.C().A() != 0) {
                vf30.h("Only version 0 keys are accepted");
                return null;
            }
            ftg ftgVar = new ftg((byte) 22);
            ftgVar.v(hd60VarA.B().z());
            ftgVar.x(hd60VarA.C().z());
            ftgVar.y(hd60VarA.B().C().z());
            ftgVar.z(hd60VarA.C().E().z());
            ftgVar.g = t960.a(hd60VarA.C().E().A());
            ftgVar.h = t960.b(we60Var.C());
            return ftgVar.A();
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e);
        }
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            k530.l("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
            return null;
        }
        try {
            bh60 bh60Var = (bh60) sb60Var.e;
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            zf60 zf60VarB = zf60.B(bh60Var, jh60.c);
            if (zf60VarB.z() == 0) {
                return q960.f(ka60.a((qf60) sb60Var.g), sk40.l(zf60VarB.C().d()), (Integer) sb60Var.h);
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzgwz unused) {
            vf30.h("Parsing XChaCha20Poly1305Key failed");
            return null;
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) {
        lc60 lc60Var = (lc60) d760Var;
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.HmacKey");
        le60 le60VarB = me60.B();
        ne60 ne60VarB = re60.B();
        int i = lc60Var.b;
        ne60VarB.d();
        ((re60) ne60VarB.c).zzd = i;
        ie60 ie60Var = (ie60) uc60.b.A(lc60Var.d);
        ne60VarB.d();
        ((re60) ne60VarB.c).zzc = ie60Var.zza();
        re60 re60Var = (re60) ne60VarB.c();
        le60VarB.d();
        me60.G((me60) le60VarB.c, re60Var);
        int i2 = lc60Var.a;
        le60VarB.d();
        ((me60) le60VarB.c).zze = i2;
        ve60VarZ.h(((me60) le60VarB.c()).b());
        ve60VarZ.f((qf60) uc60.a.A(lc60Var.c));
        return tb60.U((we60) ve60VarZ.c());
    }

    public /* synthetic */ a960(byte b) {
        this.b = b;
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) throws GeneralSecurityException {
        sa60 sa60Var = b960.a;
        b760.a(((h960) ze50Var).a.b);
        throw null;
    }
}
