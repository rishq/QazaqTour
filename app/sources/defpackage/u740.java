package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class u740 {
    public static final cgg a = cgg.v("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final cqs b;
    public static final cqs c;
    public static final cqs d;
    public static final cqs e;
    public static final cqs f;

    static {
        ofg ofgVar = sfg.c;
        Object[] objArr = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        ut3.b0(7, objArr);
        b = sfg.r(7, objArr);
        Object[] objArr2 = {"auto", "app", "am"};
        ut3.b0(3, objArr2);
        c = sfg.r(3, objArr2);
        d = sfg.A("_r", "_dbg");
        nfg nfgVar = new nfg(4);
        nfgVar.c(u84.r);
        nfgVar.c(u84.s);
        e = nfgVar.g();
        f = sfg.A("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static boolean a(Bundle bundle, String str) {
        if (!b.contains(str)) {
            if (bundle == null) {
                return true;
            }
            cqs cqsVar = d;
            int i = cqsVar.e;
            int i2 = 0;
            while (i2 < i) {
                Object obj = cqsVar.get(i2);
                i2++;
                if (bundle.containsKey((String) obj)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            if (str.equals("fcm") || str.equals("frc")) {
                return true;
            }
        } else if ("_ln".equals(str2)) {
            if (str.equals("fcm") || str.equals("fiam")) {
                return true;
            }
        } else if (!e.contains(str2)) {
            cqs cqsVar = f;
            int i = cqsVar.e;
            int i2 = 0;
            while (i2 < i) {
                Object obj = cqsVar.get(i2);
                i2++;
                if (str2.matches((String) obj)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean c(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (d(str) && bundle != null) {
            cqs cqsVar = d;
            int i = cqsVar.e;
            int i2 = 0;
            while (i2 < i) {
                Object obj = cqsVar.get(i2);
                i2++;
                if (bundle.containsKey((String) obj)) {
                }
            }
            str.getClass();
            switch (str) {
                case "fcm":
                    bundle.putString("_cis", "fcm_integration");
                    return true;
                case "fdl":
                    bundle.putString("_cis", "fdl_integration");
                    return true;
                case "fiam":
                    bundle.putString("_cis", "fiam_integration");
                    return true;
            }
        }
        return false;
    }

    public static boolean d(String str) {
        return !c.contains(str);
    }
}
