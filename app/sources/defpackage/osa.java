package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class osa implements egh {
    public static final osa a = new osa();
    public static final gmv b = ut3.U("io.embrace.android.embracesdk.internal.payload.EnvelopeResource", new emv[0]);
    public static final Set c = w52.a0(new String[]{"app_version", "app_framework", "build_id", "app_ecosystem_id", "build_type", "build_flavor", "environment", "bundle_version", "sdk_version", "sdk_simple_version", "react_native_bundle_id", "react_native_version", "javascript_patch_number", "hosted_platform_version", "hosted_sdk_version", "unity_build_id", "device_manufacturer", "device_model", "device_architecture", "jailbroken", "disk_total_capacity", "os_type", "os_name", "os_version", "os_code", "screen_resolution", "num_cores", "uses_emmc_storage", "device_soc_model"});

    public static Integer a(bah bahVar, String str) {
        Object obj = bahVar.get(str);
        hah hahVar = obj instanceof hah ? (hah) obj : null;
        if (hahVar != null) {
            return l9h.e(hahVar);
        }
        return null;
    }

    public static void b(x5b x5bVar, String str, Number number) {
        if (number != null) {
        }
    }

    public static void c(x5b x5bVar, String str, String str2) {
        if (str2 != null) {
            hah hahVarB = l9h.b(str2);
            hahVarB.getClass();
        }
    }

    public static String d(bah bahVar, String str) {
        Object obj = bahVar.get(str);
        hah hahVar = obj instanceof hah ? (hah) obj : null;
        if (hahVar != null) {
            if (!hahVar.l()) {
                hahVar = null;
            }
            if (hahVar != null) {
                return hahVar.k();
            }
        }
        return null;
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mo1 mo1Var;
        Long lValueOf;
        Long l;
        String string;
        h9h h9hVar = xh8Var instanceof h9h ? (h9h) xh8Var : null;
        if (h9hVar == null) {
            k530.f("EnvelopeResourceSerializer can only be used with JSON.");
            return null;
        }
        bah bahVarG = l9h.g(h9hVar.h());
        bqj bqjVar = new bqj();
        for (Map.Entry entry : bahVarG.b.entrySet()) {
            String str = (String) entry.getKey();
            k9h k9hVar = (k9h) entry.getValue();
            if (!c.contains(str) && !(k9hVar instanceof y9h)) {
                hah hahVar = k9hVar instanceof hah ? (hah) k9hVar : null;
                if (hahVar == null || (string = hahVar.k()) == null) {
                    string = k9hVar.toString();
                }
                bqjVar.put(str, string);
            }
        }
        bqj bqjVarB = bqjVar.b();
        String strD = d(bahVarG, "app_version");
        Integer numA = a(bahVarG, "app_framework");
        if (numA != null) {
            lo1 lo1Var = mo1.Companion;
            int iIntValue = numA.intValue();
            lo1Var.getClass();
            mo1[] mo1VarArrValues = mo1.values();
            int iA = rjk.a(mo1VarArrValues.length);
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (mo1 mo1Var2 : mo1VarArrValues) {
                linkedHashMap.put(Integer.valueOf(mo1Var2.getValue()), mo1Var2);
            }
            mo1Var = (mo1) linkedHashMap.get(Integer.valueOf(iIntValue));
        } else {
            mo1Var = null;
        }
        String strD2 = d(bahVarG, "build_id");
        String strD3 = d(bahVarG, "app_ecosystem_id");
        String strD4 = d(bahVarG, "build_type");
        String strD5 = d(bahVarG, "build_flavor");
        String strD6 = d(bahVarG, "environment");
        String strD7 = d(bahVarG, "bundle_version");
        String strD8 = d(bahVarG, "sdk_version");
        Integer numA2 = a(bahVarG, "sdk_simple_version");
        String strD9 = d(bahVarG, "react_native_bundle_id");
        String strD10 = d(bahVarG, "react_native_version");
        String strD11 = d(bahVarG, "javascript_patch_number");
        String strD12 = d(bahVarG, "hosted_platform_version");
        String strD13 = d(bahVarG, "hosted_sdk_version");
        String strD14 = d(bahVarG, "unity_build_id");
        String strD15 = d(bahVarG, "device_manufacturer");
        String strD16 = d(bahVarG, "device_model");
        String strD17 = d(bahVarG, "device_architecture");
        Object obj = bahVarG.get("jailbroken");
        hah hahVar2 = obj instanceof hah ? (hah) obj : null;
        Boolean boolD = hahVar2 != null ? l9h.d(hahVar2) : null;
        Object obj2 = bahVarG.get("disk_total_capacity");
        hah hahVar3 = obj2 instanceof hah ? (hah) obj2 : null;
        if (hahVar3 != null) {
            try {
                lValueOf = Long.valueOf(l9h.i(hahVar3));
            } catch (JsonDecodingException unused) {
                lValueOf = null;
            }
            l = lValueOf;
        } else {
            l = null;
        }
        String strD18 = d(bahVarG, "os_type");
        String strD19 = d(bahVarG, "os_name");
        String strD20 = d(bahVarG, "os_version");
        String strD21 = d(bahVarG, "os_code");
        String strD22 = d(bahVarG, "screen_resolution");
        Integer numA3 = a(bahVarG, "num_cores");
        Object obj3 = bahVarG.get("uses_emmc_storage");
        hah hahVar4 = obj3 instanceof hah ? (hah) obj3 : null;
        return new nsa(strD, mo1Var, strD2, strD3, strD4, strD5, strD6, strD7, strD8, numA2, strD9, strD10, strD11, strD12, strD13, strD14, strD15, strD16, strD17, boolD, l, strD18, strD19, strD20, strD21, strD22, numA3, hahVar4 != null ? l9h.d(hahVar4) : null, d(bahVarG, "device_soc_model"), bqjVarB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nsa nsaVar = (nsa) obj;
        nsaVar.getClass();
        q9h q9hVar = taaVar instanceof q9h ? (q9h) taaVar : null;
        if (q9hVar == null) {
            k530.f("EnvelopeResourceSerializer can only be used with JSON.");
            return;
        }
        x5b x5bVar = new x5b((byte) 1);
        c(x5bVar, "app_version", nsaVar.a);
        mo1 mo1Var = nsaVar.b;
        b(x5bVar, "app_framework", mo1Var != null ? Integer.valueOf(mo1Var.getValue()) : null);
        c(x5bVar, "build_id", nsaVar.c);
        c(x5bVar, "app_ecosystem_id", nsaVar.d);
        c(x5bVar, "build_type", nsaVar.e);
        c(x5bVar, "build_flavor", nsaVar.f);
        c(x5bVar, "environment", nsaVar.g);
        c(x5bVar, "bundle_version", nsaVar.h);
        c(x5bVar, "sdk_version", nsaVar.i);
        b(x5bVar, "sdk_simple_version", nsaVar.j);
        c(x5bVar, "react_native_bundle_id", nsaVar.k);
        c(x5bVar, "react_native_version", nsaVar.l);
        c(x5bVar, "javascript_patch_number", nsaVar.m);
        c(x5bVar, "hosted_platform_version", nsaVar.n);
        c(x5bVar, "hosted_sdk_version", nsaVar.o);
        c(x5bVar, "unity_build_id", nsaVar.p);
        c(x5bVar, "device_manufacturer", nsaVar.q);
        c(x5bVar, "device_model", nsaVar.r);
        c(x5bVar, "device_architecture", nsaVar.s);
        Boolean bool = nsaVar.t;
        LinkedHashMap linkedHashMap = x5bVar.a;
        if (bool != null) {
            cmg cmgVar = l9h.a;
        }
        b(x5bVar, "disk_total_capacity", nsaVar.u);
        c(x5bVar, "os_type", nsaVar.v);
        c(x5bVar, "os_name", nsaVar.w);
        c(x5bVar, "os_version", nsaVar.x);
        c(x5bVar, "os_code", nsaVar.y);
        c(x5bVar, "screen_resolution", nsaVar.z);
        b(x5bVar, "num_cores", nsaVar.A);
        Boolean bool2 = nsaVar.B;
        if (bool2 != null) {
            cmg cmgVar2 = l9h.a;
        }
        c(x5bVar, "device_soc_model", nsaVar.C);
        for (Map.Entry entry : nsaVar.D.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            hah hahVarB = l9h.b(str2);
            hahVarB.getClass();
        }
        q9hVar.F(new bah(linkedHashMap));
    }
}
