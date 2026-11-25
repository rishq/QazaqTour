package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.internal.ads.zzgwz;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.internal.ads.zzju;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r760 implements mb60, kb60, ra60, pa60, ib60, g750, t170 {
    public final /* synthetic */ byte b;

    public /* synthetic */ r760(byte b) {
        this.b = b;
    }

    public static final zh60 b(long j, Object obj) {
        zh60 zh60Var = (zh60) cj60.h(j, obj);
        if (((sg60) zh60Var).b) {
            return zh60Var;
        }
        int size = zh60Var.size();
        zh60 zh60VarG = zh60Var.g(size == 0 ? 10 : size + size);
        cj60.l(obj, j, zh60VarG);
        return zh60VarG;
    }

    public static final void c(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z, pa50 pa50Var) {
        if (adOverlayInfoParcel.l == 4 && adOverlayInfoParcel.d == null) {
            pq30 pq30Var = adOverlayInfoParcel.c;
            if (pq30Var != null) {
                pq30Var.f0();
            }
            o450 o450Var = adOverlayInfoParcel.v;
            if (o450Var != null) {
                o450Var.p0();
            }
            Activity activityE = adOverlayInfoParcel.e.e();
            zzc zzcVar = adOverlayInfoParcel.b;
            Context context2 = (zzcVar == null || !zzcVar.k || activityE == null) ? context : activityE;
            igu iguVar = g470.A.a;
            igu.o(context2, zzcVar, adOverlayInfoParcel.j, zzcVar != null ? zzcVar.j : null, pa50Var, adOverlayInfoParcel.r);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.n.e);
        intent.putExtra("shouldCallOnOverlayOpened", z);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (((Boolean) qb40.d.c.a(xa40.Gc)).booleanValue()) {
            m170 m170Var = g470.A.c;
            m170.r(context, intent, pa50Var, adOverlayInfoParcel.r);
        } else {
            m170 m170Var2 = g470.A.c;
            m170.p(context, intent);
        }
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 7:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                zzhs zzhsVar = new zzhs(2, new zzju("Player release timed out."), 1003);
                ow60Var.getClass();
                z270 z270Var = zzhsVar.i;
                gu60 gu60VarJ = z270Var != null ? ow60Var.j(z270Var) : ow60Var.g();
                ow60Var.i(gu60VarJ, 10, new ym60(gu60VarJ, zzhsVar));
                break;
            case 8:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) {
        switch (this.b) {
            case 2:
                y760 y760Var = (y760) ze50Var;
                ed60 ed60VarA = fd60.A();
                id60 id60VarA = jd60.A();
                md60 md60VarA = nd60.A();
                int i = y760Var.a.c;
                md60VarA.d();
                ((nd60) md60VarA.c).zzc = i;
                nd60 nd60Var = (nd60) md60VarA.c();
                id60VarA.d();
                jd60.F((jd60) id60VarA.c, nd60Var);
                byte[] bArrB = ((qg60) y760Var.b.b).b();
                xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
                id60VarA.d();
                ((jd60) id60VarA.c).zzf = xg60VarA;
                jd60 jd60Var = (jd60) id60VarA.c();
                ed60VarA.d();
                fd60.F((fd60) ed60VarA.c, jd60Var);
                je60 je60VarA = ke60.A();
                f860 f860Var = y760Var.a;
                re60 re60VarC = t960.c(f860Var);
                je60VarA.d();
                ke60.H((ke60) je60VarA.c, re60VarC);
                byte[] bArrB2 = ((qg60) y760Var.c.b).b();
                xg60 xg60VarA2 = bh60.A(bArrB2, 0, bArrB2.length);
                je60VarA.d();
                ((ke60) je60VarA.c).zzf = xg60VarA2;
                ke60 ke60Var = (ke60) je60VarA.c();
                ed60VarA.d();
                fd60.G((fd60) ed60VarA.c, ke60Var);
                return sb60.D("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((fd60) ed60VarA.c()).b(), te60.SYMMETRIC, t960.d(f860Var.e), y760Var.e);
            default:
                sb60 sb60Var = ((ua60) ze50Var).a;
                int i2 = ta60.b[((te60) sb60Var.f).ordinal()];
                return sb60Var;
        }
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            k530.l("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            me60 me60VarD = me60.D(bh60VarD, jh60.c);
            if (me60VarD.A() != 0) {
                throw new GeneralSecurityException(fbu.f(me60VarD.A(), "Parsing HmacParameters failed: unknown Version "));
            }
            gi40 gi40Var = new gi40((byte) 26);
            gi40Var.t(me60VarD.z());
            gi40Var.x(me60VarD.E().z());
            gi40Var.e = (jc60) uc60.b.F(me60VarD.E().A());
            gi40Var.f = (kc60) uc60.a.F(we60Var.C());
            return gi40Var.K();
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e);
        }
    }

    @Override // defpackage.pa60
    public ze50 j(sb60 sb60Var) throws GeneralSecurityException {
        if (!((String) sb60Var.c).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            k530.l("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
            return null;
        }
        try {
            bh60 bh60Var = (bh60) sb60Var.e;
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            ce60 ce60VarB = ce60.B(bh60Var, jh60.c);
            if (ce60VarB.z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            int iN = ce60VarB.C().n();
            if (iN != 16 && iN != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(iN)));
            }
            u860 u860Var = new u860(iN, y960.a((qf60) sb60Var.g));
            xd50 xd50Var = new xd50((byte) 5);
            xd50Var.c = u860Var;
            xd50Var.d = sk40.l(ce60VarB.C().d());
            xd50Var.e = (Integer) sb60Var.h;
            return xd50Var.m();
        } catch (zzgwz unused) {
            vf30.h("Parsing AesGcmSivKey failed");
            return null;
        }
    }

    @Override // defpackage.kb60
    public tb60 k(d760 d760Var) throws GeneralSecurityException {
        qf60 qf60Var;
        d960 d960Var = (d960) d760Var;
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        if60 if60VarZ = lf60.z();
        String str = d960Var.a;
        if60VarZ.d();
        lf60.D((lf60) if60VarZ.c, str);
        ve60VarZ.h(((lf60) if60VarZ.c()).b());
        tx9 tx9Var = d960Var.b;
        if (tx9.f == tx9Var) {
            qf60Var = qf60.TINK;
        } else {
            if (tx9.g != tx9Var) {
                throw new GeneralSecurityException("Unable to serialize variant: ".concat(tx9Var.c));
            }
            qf60Var = qf60.RAW;
        }
        ve60VarZ.f(qf60Var);
        return tb60.U((we60) ve60VarZ.c());
    }

    @Override // defpackage.t170
    public int a(Object obj) {
        HashMap map = u170.a;
        String str = ((h170) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (vi50.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) {
        o860 o860Var = (o860) ze50Var;
        return new la60(((qg60) o860Var.b.b).b(), o860Var.c.b());
    }
}
