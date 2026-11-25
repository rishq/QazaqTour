package defpackage;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p760 {
    static {
        int i = rf60.zza;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        eb60 eb60Var = eb60.b;
        eb60Var.b(x760.b);
        eb60Var.a(x760.c);
        mc60.a();
        byte b = b860.e;
        if (!tj50.a(b)) {
            vf30.h("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        jb60 jb60Var = t960.a;
        fb60 fb60Var = fb60.b;
        fb60Var.h(t960.a);
        fb60Var.g(t960.b);
        fb60Var.f(t960.c);
        fb60Var.e(t960.d);
        eb60Var.a(b860.a);
        db60 db60Var = db60.b;
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", l960.e);
        ftg ftgVar = new ftg((byte) 22);
        ftgVar.v(16);
        ftgVar.x(32);
        ftgVar.z(16);
        ftgVar.y(16);
        c860 c860Var = c860.f;
        ftgVar.g = c860Var;
        d860 d860Var = d860.f;
        ftgVar.h = d860Var;
        map.put("AES128_CTR_HMAC_SHA256_RAW", ftgVar.A());
        map.put("AES256_CTR_HMAC_SHA256", l960.f);
        ftg ftgVar2 = new ftg((byte) 22);
        ftgVar2.v(32);
        ftgVar2.x(32);
        ftgVar2.z(32);
        ftgVar2.y(16);
        ftgVar2.g = c860Var;
        ftgVar2.h = d860Var;
        map.put("AES256_CTR_HMAC_SHA256_RAW", ftgVar2.A());
        db60Var.b(Collections.unmodifiableMap(map));
        za60 za60Var = za60.b;
        za60Var.a(b860.c, f860.class);
        ya60 ya60Var = ya60.b;
        ya60Var.a(b860.d, f860.class);
        na60 na60Var = na60.d;
        na60Var.b(b860.b, b);
        byte b2 = l860.e;
        if (!tj50.a(b2)) {
            vf30.h("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        fb60Var.h(x960.a);
        fb60Var.g(x960.b);
        fb60Var.f(x960.c);
        fb60Var.e(x960.d);
        eb60Var.a(l860.a);
        HashMap map2 = new HashMap();
        map2.put("AES128_GCM", l960.a);
        gi40 gi40Var = new gi40((byte) 24);
        gi40Var.l();
        gi40Var.t(16);
        gi40Var.w();
        m860 m860Var = m860.f;
        gi40Var.f = m860Var;
        map2.put("AES128_GCM_RAW", gi40Var.J());
        map2.put("AES256_GCM", l960.b);
        gi40 gi40Var2 = new gi40((byte) 24);
        gi40Var2.l();
        gi40Var2.t(32);
        gi40Var2.w();
        gi40Var2.f = m860Var;
        map2.put("AES256_GCM_RAW", gi40Var2.J());
        db60Var.b(Collections.unmodifiableMap(map2));
        za60Var.a(l860.c, n860.class);
        ya60Var.a(l860.d, n860.class);
        na60Var.b(l860.b, b2);
        if (ma60.a()) {
            return;
        }
        lb60 lb60Var = h860.a;
        if (!tj50.a(1)) {
            vf30.h("Registering AES EAX is not supported in FIPS mode");
            return;
        }
        fb60Var.h(u960.a);
        fb60Var.g(u960.b);
        fb60Var.f(u960.c);
        fb60Var.e(u960.d);
        eb60Var.a(h860.a);
        HashMap map3 = new HashMap();
        map3.put("AES128_EAX", l960.c);
        gi40 gi40Var3 = new gi40((byte) 23);
        gi40Var3.m(16);
        gi40Var3.t(16);
        gi40Var3.w();
        i860 i860Var = i860.e;
        gi40Var3.f = i860Var;
        map3.put("AES128_EAX_RAW", gi40Var3.I());
        map3.put("AES256_EAX", l960.d);
        gi40 gi40Var4 = new gi40((byte) 23);
        gi40Var4.m(16);
        gi40Var4.t(32);
        gi40Var4.w();
        gi40Var4.f = i860Var;
        map3.put("AES256_EAX_RAW", gi40Var4.I());
        db60Var.b(Collections.unmodifiableMap(map3));
        ya60Var.a(h860.c, j860.class);
        na60Var.a(h860.b);
        lb60 lb60Var2 = s860.a;
        if (!tj50.a(1)) {
            vf30.h("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        fb60Var.h(y960.a);
        fb60Var.g(y960.b);
        fb60Var.f(y960.c);
        fb60Var.e(y960.d);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            eb60Var.a(s860.a);
            HashMap map4 = new HashMap();
            t860 t860Var = t860.d;
            map4.put("AES128_GCM_SIV", new u860(16, t860Var));
            t860 t860Var2 = t860.f;
            map4.put("AES128_GCM_SIV_RAW", new u860(16, t860Var2));
            map4.put("AES256_GCM_SIV", new u860(32, t860Var));
            map4.put("AES256_GCM_SIV_RAW", new u860(32, t860Var2));
            db60Var.b(Collections.unmodifiableMap(map4));
            za60Var.a(s860.c, u860.class);
            ya60Var.a(s860.b, u860.class);
            na60Var.a(s860.d);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        lb60 lb60Var3 = w860.a;
        if (!tj50.a(1)) {
            vf30.h("Registering ChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        jb60 jb60Var2 = aa60.a;
        fb60 fb60Var2 = fb60.b;
        fb60Var2.h(aa60.a);
        fb60Var2.g(aa60.b);
        fb60Var2.f(aa60.c);
        fb60Var2.e(aa60.d);
        eb60 eb60Var2 = eb60.b;
        eb60Var2.a(w860.a);
        ya60 ya60Var2 = ya60.b;
        ya60Var2.a(w860.b, y860.class);
        db60 db60Var2 = db60.b;
        HashMap map5 = new HashMap();
        map5.put("CHACHA20_POLY1305", new y860(x860.d));
        map5.put("CHACHA20_POLY1305_RAW", new y860(x860.f));
        db60Var2.b(Collections.unmodifiableMap(map5));
        na60 na60Var2 = na60.d;
        na60Var2.a(w860.c);
        lb60 lb60Var4 = z860.a;
        if (!tj50.a(1)) {
            vf30.h("Registering KMS AEAD is not supported in FIPS mode");
            return;
        }
        fb60Var2.h(g960.a);
        fb60Var2.g(g960.b);
        fb60Var2.f(g960.c);
        fb60Var2.e(g960.d);
        eb60Var2.a(z860.a);
        ya60Var2.a(z860.c, d960.class);
        na60Var2.a(z860.b);
        sa60 sa60Var = b960.a;
        if (!tj50.a(1)) {
            vf30.h("Registering KMS Envelope AEAD is not supported in FIPS mode");
            return;
        }
        fb60Var2.h(k960.a);
        fb60Var2.g(k960.b);
        fb60Var2.f(k960.c);
        fb60Var2.e(k960.d);
        ya60Var2.a(b960.b, j960.class);
        eb60Var2.a(b960.c);
        na60Var2.a(b960.a);
        lb60 lb60Var5 = r960.a;
        if (!tj50.a(1)) {
            vf30.h("Registering XChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        fb60Var2.h(ka60.a);
        fb60Var2.g(ka60.b);
        fb60Var2.f(ka60.c);
        fb60Var2.e(ka60.d);
        eb60Var2.a(r960.a);
        HashMap map6 = new HashMap();
        map6.put("XCHACHA20_POLY1305", new s960(d860.g));
        map6.put("XCHACHA20_POLY1305_RAW", new s960(d860.i));
        db60Var2.b(Collections.unmodifiableMap(map6));
        ya60Var2.a(r960.d, s960.class);
        za60.b.a(r960.c, s960.class);
        na60Var2.a(r960.b);
        fb60Var2.h(ja60.a);
        fb60Var2.g(ja60.b);
        fb60Var2.f(ja60.c);
        fb60Var2.e(ja60.d);
        HashMap map7 = new HashMap();
        map7.put("XAES_256_GCM_192_BIT_NONCE", l960.g);
        map7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", l960.h);
        map7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", l960.i);
        map7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", l960.j);
        db60Var2.b(Collections.unmodifiableMap(map7));
        eb60Var2.a(cd2.q);
        ya60Var2.a(cd2.p, p960.class);
    }
}
