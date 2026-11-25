package defpackage;

import android.content.Context;
import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fz50 implements b260, mb60, ib60, ra60, g750 {
    public final /* synthetic */ byte b;

    public fz50(Context context) {
        this.b = (byte) 12;
        new g620(context);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.clear();
        map2.clear();
    }

    public static final p860 c(Object obj, Object obj2) {
        p860 p860Var = (p860) obj;
        p860 p860Var2 = (p860) obj2;
        if (!p860Var2.isEmpty()) {
            if (!p860Var.b) {
                if (p860Var.isEmpty()) {
                    p860Var = new p860();
                } else {
                    p860 p860Var3 = new p860(p860Var);
                    p860Var3.b = true;
                    p860Var = p860Var3;
                }
            }
            p860Var.b();
            if (!p860Var2.isEmpty()) {
                p860Var.putAll(p860Var2);
            }
        }
        return p860Var;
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
        uz60.c.get();
        Boolean bool = (Boolean) xz60.e.a();
        bool.getClass();
        return bool;
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) throws GeneralSecurityException {
        switch (this.b) {
            case 1:
                q960 q960Var = (q960) ze50Var;
                ug10 ug10Var = t760.a;
                return ((Cipher) z960.f.get()) != null ? new ea60(((qg60) q960Var.b.b).b(), q960Var.c.b(), (byte) 1) : new ea60(((qg60) q960Var.b.b).b(), q960Var.c.b(), (byte) 4);
            default:
                ac60 ac60Var = (ac60) ze50Var;
                if (ac60Var.a.a == 32) {
                    return new pg60(ac60Var);
                }
                vf30.h("AesCmacKey size wrong, must be 32 bytes");
                return null;
        }
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            k530.l("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            rd60 rd60VarB = rd60.B(bh60VarD, jh60.c);
            gi40 gi40Var = new gi40((byte) 23);
            gi40Var.t(rd60VarB.z());
            gi40Var.m(rd60VarB.C().z());
            gi40Var.w();
            gi40Var.f = u960.a(we60Var.C());
            return gi40Var.I();
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e);
        }
    }

    public /* synthetic */ fz50(byte b) {
        this.b = b;
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) {
        v860 v860Var = (v860) ze50Var;
        fe60 fe60VarA = ge60.A();
        byte[] bArrB = ((qg60) v860Var.b.b).b();
        xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
        fe60VarA.d();
        ((ge60) fe60VarA.c).zzd = xg60VarA;
        return sb60.D("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((ge60) fe60VarA.c()).b(), te60.SYMMETRIC, aa60.b(v860Var.a.a), v860Var.d);
    }
}
