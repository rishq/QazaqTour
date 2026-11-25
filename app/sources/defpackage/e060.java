package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.KeyAgreement;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e060 implements c060, mb60, kb60, pa60, jg60, g750 {
    public final /* synthetic */ byte b;

    public /* synthetic */ e060(byte b) {
        this.b = b;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 8:
                ow60 ow60Var = (ow60) obj;
                ow60Var.i(ow60Var.l(), 23, new e060((byte) 9));
                break;
            case 9:
                break;
            case 10:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        throw new IllegalStateException();
    }

    @Override // defpackage.jg60
    public /* bridge */ /* synthetic */ Object c(String str, Provider provider) {
        return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) throws GeneralSecurityException {
        byte[] bArrB;
        switch (this.b) {
            case 1:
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
                s660 s660Var = (s660) g760.a((ue60) se60VarZ.c(), s660.class);
                qf60 qf60Var = (qf60) sb60Var.g;
                int iOrdinal = qf60Var.ordinal();
                if (iOrdinal == 1) {
                    bArrB = gb60.b(num.intValue()).b();
                } else if (iOrdinal == 2) {
                    bArrB = gb60.a(num.intValue()).b();
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(qf60Var)));
                    }
                    bArrB = gb60.a(num.intValue()).b();
                } else {
                    bArrB = gb60.a.b();
                }
                return new ea60(s660Var, bArrB);
            default:
                return new pg60((hc60) ze50Var);
        }
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            k530.l("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
            return null;
        }
        try {
            bh60 bh60Var = (bh60) sb60Var.e;
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            pd60 pd60VarB = pd60.B(bh60Var, jh60.c);
            if (pd60VarB.z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            gi40 gi40Var = new gi40((byte) 23);
            gi40Var.t(pd60VarB.D().n());
            gi40Var.m(pd60VarB.C().z());
            gi40Var.w();
            gi40Var.f = u960.a((qf60) sb60Var.g);
            j860 j860VarI = gi40Var.I();
            gv50 gv50Var = new gv50(false);
            gv50Var.b = j860VarI;
            gv50Var.c = sk40.l(pd60VarB.D().d());
            gv50Var.d = (Integer) sb60Var.h;
            return gv50Var.b();
        } catch (zzgwz unused) {
            vf30.h("Parsing AesEaxcKey failed");
            return null;
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) throws GeneralSecurityException {
        qf60 qf60Var;
        qf60 qf60Var2;
        switch (this.b) {
            case 2:
                j960 j960Var = (j960) d760Var;
                ve60 ve60VarZ = we60.z();
                ve60VarZ.g("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
                ve60VarZ.h(k960.b(j960Var).b());
                y660 y660Var = j960Var.a;
                if (y660.g == y660Var) {
                    qf60Var = qf60.TINK;
                } else {
                    if (y660.h != y660Var) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(y660Var)));
                    }
                    qf60Var = qf60.RAW;
                }
                ve60VarZ.f(qf60Var);
                return tb60.U((we60) ve60VarZ.c());
            default:
                p960 p960Var = (p960) d760Var;
                ve60 ve60VarZ2 = we60.z();
                ve60VarZ2.g("type.googleapis.com/google.crypto.tink.XAesGcmKey");
                uf60 uf60VarA = vf60.A();
                wf60 wf60VarA = xf60.A();
                int i = p960Var.b;
                wf60VarA.d();
                ((xf60) wf60VarA.c).zzc = i;
                xf60 xf60Var = (xf60) wf60VarA.c();
                uf60VarA.d();
                vf60.D((vf60) uf60VarA.c, xf60Var);
                ve60VarZ2.h(((vf60) uf60VarA.c()).b());
                c860 c860Var = p960Var.a;
                if (c860Var == c860.i) {
                    qf60Var2 = qf60.TINK;
                } else {
                    if (c860Var != c860.j) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(c860Var.c));
                    }
                    qf60Var2 = qf60.RAW;
                }
                ve60VarZ2.f(qf60Var2);
                return tb60.U((we60) ve60VarZ2.c());
        }
    }
}
