package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l060 implements b260, mb60, ib60, kb60, jg60, g750 {
    public final /* synthetic */ byte b;

    public /* synthetic */ l060(byte b) {
        this.b = b;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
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

    @Override // defpackage.b260
    public Object b() {
        sy60.c.get();
        Boolean bool = (Boolean) uy60.a.a();
        bool.getClass();
        return bool;
    }

    @Override // defpackage.jg60
    public /* bridge */ /* synthetic */ Object c(String str, Provider provider) {
        return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) throws GeneralSecurityException {
        switch (this.b) {
            case 1:
                return gg60.a((y760) ze50Var);
            default:
                sb60 sb60Var = ((ua60) ze50Var).a;
                Integer num = (Integer) sb60Var.h;
                int[] iArr = ta60.b;
                te60 te60Var = (te60) sb60Var.f;
                int i = iArr[te60Var.ordinal()];
                se60 se60VarZ = ue60.z();
                String str = (String) sb60Var.c;
                se60VarZ.d();
                ue60.F((ue60) se60VarZ.c, str);
                bh60 bh60Var = (bh60) sb60Var.e;
                se60VarZ.d();
                ue60.G((ue60) se60VarZ.c, bh60Var);
                se60VarZ.d();
                ((ue60) se60VarZ.c).zze = te60Var.zza();
                int iOrdinal = ((qf60) sb60Var.g).ordinal();
                if (iOrdinal == 1) {
                    gb60.b(num.intValue()).b();
                } else if (iOrdinal == 2) {
                    gb60.a(num.intValue()).b();
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        vf30.h("unknown output prefix type");
                        return null;
                    }
                    gb60.a(num.intValue()).b();
                } else {
                    gb60.a.b();
                }
                return new oc60();
        }
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        switch (this.b) {
            case 2:
                we60 we60Var = (we60) tb60Var.d;
                if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    k530.l("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
                    return null;
                }
                try {
                    bh60 bh60VarD = we60Var.D();
                    jh60 jh60Var = jh60.b;
                    si60 si60Var = si60.c;
                    return k960.a(pf60.C(bh60VarD, jh60.c), we60Var.C());
                } catch (zzgwz e) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
                }
            default:
                we60 we60Var2 = (we60) tb60Var.d;
                if (!we60Var2.E().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    k530.l("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var2.E())));
                    return null;
                }
                try {
                    bh60 bh60VarD2 = we60Var2.D();
                    jh60 jh60Var2 = jh60.b;
                    si60 si60Var2 = si60.c;
                    vf60 vf60VarB = vf60.B(bh60VarD2, jh60.c);
                    if (vf60VarB.z() == 0) {
                        return p960.b(ja60.a(we60Var2.C()), vf60VarB.C().z());
                    }
                    vf30.h("Only version 0 parameters are accepted");
                    return null;
                } catch (zzgwz e2) {
                    throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e2);
                }
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) {
        n860 n860Var = (n860) d760Var;
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.AesGcmKey");
        zd60 zd60VarB = ae60.B();
        int i = n860Var.a;
        zd60VarB.d();
        ((ae60) zd60VarB.c).zzc = i;
        ve60VarZ.h(((ae60) zd60VarB.c()).b());
        ve60VarZ.f(x960.b(n860Var.b));
        return tb60.U((we60) ve60VarZ.c());
    }
}
