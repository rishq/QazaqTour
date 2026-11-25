package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class mc60 {
    static {
        int i = rf60.zza;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() throws GeneralSecurityException {
        eb60 eb60Var = eb60.b;
        eb60Var.b(x760.e);
        eb60Var.a(x760.f);
        eb60Var.b(x760.d);
        byte b = ic60.f;
        if (!tj50.a(b)) {
            vf30.h("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        f000 f000Var = uc60.a;
        fb60 fb60Var = fb60.b;
        fb60Var.h(uc60.c);
        fb60Var.g(uc60.d);
        fb60Var.f(uc60.e);
        fb60Var.e(uc60.f);
        eb60Var.a(ic60.a);
        eb60Var.a(ic60.b);
        db60 db60Var = db60.b;
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", sc60.a);
        gi40 gi40Var = new gi40((byte) 26);
        gi40Var.t(32);
        gi40Var.x(16);
        kc60 kc60Var = kc60.e;
        gi40Var.f = kc60Var;
        jc60 jc60Var = jc60.d;
        gi40Var.e = jc60Var;
        map.put("HMAC_SHA256_128BITTAG_RAW", gi40Var.K());
        gi40 gi40Var2 = new gi40((byte) 26);
        gi40Var2.t(32);
        gi40Var2.x(32);
        kc60 kc60Var2 = kc60.b;
        gi40Var2.f = kc60Var2;
        gi40Var2.e = jc60Var;
        map.put("HMAC_SHA256_256BITTAG", gi40Var2.K());
        gi40 gi40Var3 = new gi40((byte) 26);
        gi40Var3.t(32);
        gi40Var3.x(32);
        gi40Var3.f = kc60Var;
        gi40Var3.e = jc60Var;
        map.put("HMAC_SHA256_256BITTAG_RAW", gi40Var3.K());
        gi40 gi40Var4 = new gi40((byte) 26);
        gi40Var4.t(64);
        gi40Var4.x(16);
        gi40Var4.f = kc60Var2;
        jc60 jc60Var2 = jc60.f;
        gi40Var4.e = jc60Var2;
        map.put("HMAC_SHA512_128BITTAG", gi40Var4.K());
        gi40 gi40Var5 = new gi40((byte) 26);
        gi40Var5.t(64);
        gi40Var5.x(16);
        gi40Var5.f = kc60Var;
        gi40Var5.e = jc60Var2;
        map.put("HMAC_SHA512_128BITTAG_RAW", gi40Var5.K());
        gi40 gi40Var6 = new gi40((byte) 26);
        gi40Var6.t(64);
        gi40Var6.x(32);
        gi40Var6.f = kc60Var2;
        gi40Var6.e = jc60Var2;
        map.put("HMAC_SHA512_256BITTAG", gi40Var6.K());
        gi40 gi40Var7 = new gi40((byte) 26);
        gi40Var7.t(64);
        gi40Var7.x(32);
        gi40Var7.f = kc60Var;
        gi40Var7.e = jc60Var2;
        map.put("HMAC_SHA512_256BITTAG_RAW", gi40Var7.K());
        map.put("HMAC_SHA512_512BITTAG", sc60.b);
        gi40 gi40Var8 = new gi40((byte) 26);
        gi40Var8.t(64);
        gi40Var8.x(64);
        gi40Var8.f = kc60Var;
        gi40Var8.e = jc60Var2;
        map.put("HMAC_SHA512_512BITTAG_RAW", gi40Var8.K());
        db60Var.b(Collections.unmodifiableMap(map));
        ya60 ya60Var = ya60.b;
        ya60Var.a(ic60.e, lc60.class);
        za60.b.a(ic60.d, lc60.class);
        na60 na60Var = na60.d;
        na60Var.b(ic60.c, b);
        if (ma60.a()) {
            return;
        }
        a860 a860Var = bc60.a;
        if (!tj50.a(1)) {
            vf30.h("Registering AES CMAC is not supported in FIPS mode");
            return;
        }
        fb60Var.h(tc60.a);
        fb60Var.g(tc60.b);
        fb60Var.f(tc60.c);
        fb60Var.e(tc60.d);
        ya60Var.a(bc60.a, cc60.class);
        eb60Var.a(bc60.b);
        eb60Var.a(bc60.c);
        HashMap map2 = new HashMap();
        cc60 cc60Var = sc60.c;
        map2.put("AES_CMAC", cc60Var);
        map2.put("AES256_CMAC", cc60Var);
        xd50 xd50Var = new xd50();
        xd50Var.b(32);
        xd50Var.g(16);
        xd50Var.e = i860.i;
        map2.put("AES256_CMAC_RAW", xd50Var.n());
        db60Var.b(Collections.unmodifiableMap(map2));
        na60Var.a(bc60.d);
    }
}
