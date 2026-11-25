package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s760 implements mb60, ib60, pa60, kb60, ra60, ji60, s750, g750, s170 {
    public final /* synthetic */ byte b;

    public /* synthetic */ s760(byte b) {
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
            default:
                break;
        }
    }

    @Override // defpackage.s170
    public int b() {
        return MediaCodecList.getCodecCount();
    }

    @Override // defpackage.s170
    public boolean c() {
        return false;
    }

    @Override // defpackage.ji60
    /* JADX INFO: renamed from: d */
    public ui60 mo665d(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // defpackage.ji60
    public boolean e(Class cls) {
        return false;
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) {
        hc60 hc60Var = (hc60) ze50Var;
        je60 je60VarA = ke60.A();
        lc60 lc60Var = hc60Var.a;
        ne60 ne60VarB = re60.B();
        int i = lc60Var.b;
        ne60VarB.d();
        ((re60) ne60VarB.c).zzd = i;
        ie60 ie60Var = (ie60) uc60.b.A(lc60Var.d);
        ne60VarB.d();
        ((re60) ne60VarB.c).zzc = ie60Var.zza();
        re60 re60Var = (re60) ne60VarB.c();
        je60VarA.d();
        ke60.H((ke60) je60VarA.c, re60Var);
        byte[] bArrB = ((qg60) hc60Var.b.b).b();
        xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
        je60VarA.d();
        ((ke60) je60VarA.c).zzf = xg60VarA;
        return sb60.D("type.googleapis.com/google.crypto.tink.HmacKey", ((ke60) je60VarA.c()).b(), te60.SYMMETRIC, (qf60) uc60.a.A(hc60Var.a.c), hc60Var.d);
    }

    @Override // defpackage.s170
    public boolean g(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // defpackage.s750
    public void h(Object obj, d470 d470Var) {
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            k530.l("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            return new d960(lf60.B(bh60VarD, jh60.c).C(), g960.a(we60Var.C()));
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
        }
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            k530.l("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            bh60 bh60Var = (bh60) sb60Var.e;
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            fd60 fd60VarB = fd60.B(bh60Var, jh60.c);
            if (fd60VarB.z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (fd60VarB.C().z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (fd60VarB.D().z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            ftg ftgVar = new ftg((byte) 22);
            ftgVar.v(fd60VarB.C().D().n());
            ftgVar.x(fd60VarB.D().E().n());
            ftgVar.y(fd60VarB.C().C().z());
            ftgVar.z(fd60VarB.D().D().z());
            ftgVar.g = t960.a(fd60VarB.D().D().A());
            ftgVar.h = t960.b((qf60) sb60Var.g);
            f860 f860VarA = ftgVar.A();
            gi40 gi40Var = new gi40((byte) 22);
            gi40Var.c = f860VarA;
            gi40Var.d = sk40.l(fd60VarB.C().D().d());
            gi40Var.e = sk40.l(fd60VarB.D().E().d());
            gi40Var.f = (Integer) sb60Var.h;
            return gi40Var.H();
        } catch (zzgwz unused) {
            vf30.h("Parsing AesCtrHmacAeadKey failed");
            return null;
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) {
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        ve60VarZ.h(he60.z().b());
        ve60VarZ.f(aa60.b(((y860) d760Var).a));
        return tb60.U((we60) ve60VarZ.c());
    }

    @Override // defpackage.s170
    public boolean l(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // defpackage.s170
    public MediaCodecInfo w(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) {
        return fg60.a((g860) ze50Var);
    }
}
