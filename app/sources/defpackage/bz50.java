package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bz50 implements c060, mb60, ra60, kb60, ib60, pa60, g750 {
    public final /* synthetic */ byte b;

    public /* synthetic */ bz50(fq60 fq60Var) {
        this.b = (byte) 8;
    }

    public static final hi60 c(Object obj, Object obj2) {
        hi60 hi60VarA = (hi60) obj;
        hi60 hi60Var = (hi60) obj2;
        if (!hi60Var.isEmpty()) {
            if (!hi60VarA.b) {
                hi60VarA = hi60VarA.a();
            }
            hi60VarA.c();
            if (!hi60Var.isEmpty()) {
                hi60VarA.putAll(hi60Var);
            }
        }
        return hi60VarA;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 8:
                ow60 ow60Var = (ow60) obj;
                ow60Var.i(ow60Var.g(), 13, new bz50((byte) 9));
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
        HandlerThread handlerThread = new HandlerThread("OverlayDisplayService", 10);
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) throws GeneralSecurityException {
        switch (this.b) {
            case 1:
                v860 v860Var = (v860) ze50Var;
                ug10 ug10Var = t760.a;
                return z960.f.get() != null ? new z960(((qg60) v860Var.b.b).b(), v860Var.c.b()) : new ea60(((qg60) v860Var.b.b).b(), v860Var.c.b(), (byte) 3);
            default:
                if (((ac60) ze50Var).a.a != 32) {
                    vf30.h("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                gc60 gc60Var = new gc60();
                if (tj50.a(1)) {
                    return gc60Var;
                }
                vf30.h("Can not use AES-CMAC in FIPS-mode.");
                return null;
        }
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            k530.l("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            he60.A(bh60VarD, jh60.c);
            return new y860(aa60.a(we60Var.C()));
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e);
        }
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            k530.l("Wrong type URL in call to HmacProtoSerialization.parseKey");
            return null;
        }
        try {
            bh60 bh60Var = (bh60) sb60Var.e;
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            ke60 ke60VarC = ke60.C(bh60Var, jh60.c);
            if (ke60VarC.z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            gi40 gi40Var = new gi40((byte) 26);
            gi40Var.t(ke60VarC.E().n());
            gi40Var.x(ke60VarC.D().z());
            gi40Var.e = (jc60) uc60.b.F(ke60VarC.D().A());
            gi40Var.f = (kc60) uc60.a.F((qf60) sb60Var.g);
            lc60 lc60VarK = gi40Var.K();
            gv50 gv50Var = new gv50(false);
            gv50Var.b = lc60VarK;
            gv50Var.c = sk40.l(ke60VarC.E().d());
            gv50Var.d = (Integer) sb60Var.h;
            return gv50Var.c();
        } catch (zzgwz | IllegalArgumentException unused) {
            vf30.h("Parsing HmacKey failed");
            return null;
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) {
        j860 j860Var = (j860) d760Var;
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.AesEaxKey");
        qd60 qd60VarA = rd60.A();
        sd60 sd60VarA = td60.A();
        int i = j860Var.b;
        sd60VarA.d();
        ((td60) sd60VarA.c).zzc = i;
        td60 td60Var = (td60) sd60VarA.c();
        qd60VarA.d();
        rd60.E((rd60) qd60VarA.c, td60Var);
        int i2 = j860Var.a;
        qd60VarA.d();
        ((rd60) qd60VarA.c).zze = i2;
        ve60VarZ.h(((rd60) qd60VarA.c()).b());
        ve60VarZ.f(u960.b(j860Var.c));
        return tb60.U((we60) ve60VarZ.c());
    }

    public /* synthetic */ bz50(byte b) {
        this.b = b;
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) throws GeneralSecurityException {
        qf60 qf60Var;
        c960 c960Var = (c960) ze50Var;
        gf60 gf60VarA = hf60.A();
        if60 if60VarZ = lf60.z();
        String str = c960Var.a.a;
        if60VarZ.d();
        lf60.D((lf60) if60VarZ.c, str);
        lf60 lf60Var = (lf60) if60VarZ.c();
        gf60VarA.d();
        hf60.E((hf60) gf60VarA.c, lf60Var);
        xg60 xg60VarB = ((hf60) gf60VarA.c()).b();
        te60 te60Var = te60.REMOTE;
        tx9 tx9Var = c960Var.a.b;
        if (tx9.f == tx9Var) {
            qf60Var = qf60.TINK;
        } else if (tx9.g == tx9Var) {
            qf60Var = qf60.RAW;
        } else {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(tx9Var.c));
        }
        return sb60.D("type.googleapis.com/google.crypto.tink.KmsAeadKey", xg60VarB, te60Var, qf60Var, c960Var.b);
    }
}
