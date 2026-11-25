package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class go40 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final Context a;
    public final SharedPreferences b;
    public final mp60 c;
    public String d = "-1";
    public int e = -1;

    public go40(Context context, mp60 mp60Var) {
        this.b = PreferenceManager.getDefaultSharedPreferences(context);
        this.c = mp60Var;
        this.a = context;
    }

    public final void a(int i, String str) {
        Context context;
        qa40 qa40Var = xa40.A0;
        qb40 qb40Var = qb40.d;
        boolean z = true;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() ? !(str.isEmpty() || str.charAt(0) != '1') : !(i == 0 || str.isEmpty() || (str.charAt(0) != '1' && !str.equals("-1")))) {
            z = false;
        }
        this.c.c(z);
        if (((Boolean) qb40Var.c.a(xa40.Q5)).booleanValue() && z && (context = this.a) != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        try {
            qa40 qa40Var = xa40.C0;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                boolean zEquals = Objects.equals(str, "gad_has_consent_for_cookies");
                Context context = this.a;
                mp60 mp60Var = this.c;
                if (zEquals) {
                    int i = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                    mp60Var.l();
                    if (i != mp60Var.m) {
                        mp60Var.c(true);
                        x2j.s0(context);
                    }
                    mp60Var.a(i);
                    return;
                }
                if (Objects.equals(str, "IABTCF_TCString")) {
                    String string = sharedPreferences.getString(str, "-1");
                    mp60Var.l();
                    if (!Objects.equals(string, mp60Var.l)) {
                        mp60Var.c(true);
                        x2j.s0(context);
                    }
                    mp60Var.h(string);
                    return;
                }
                return;
            }
            String string2 = sharedPreferences.getString("IABTCF_PurposeConsents", "-1");
            int i2 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
            String strValueOf = String.valueOf(str);
            int iHashCode = strValueOf.hashCode();
            if (iHashCode == -2004976699) {
                if (!strValueOf.equals("IABTCF_PurposeConsents") || string2.equals("-1") || this.d.equals(string2)) {
                    return;
                }
                this.d = string2;
                a(i2, string2);
                return;
            }
            if (iHashCode == -527267622 && strValueOf.equals("gad_has_consent_for_cookies")) {
                if (!((Boolean) qb40Var.c.a(xa40.A0)).booleanValue() || i2 == -1 || this.e == i2) {
                    return;
                }
                this.e = i2;
                a(i2, string2);
            }
        } catch (Throwable th) {
            g470.A.g.h("AdMobPlusIdlessListener.onSharedPreferenceChanged", th);
            zvz.O("onSharedPreferenceChanged, errorMessage = ", th);
        }
    }
}
