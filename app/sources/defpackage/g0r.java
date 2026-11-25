package defpackage;

import android.content.SharedPreferences;
import android.content.res.Resources;
import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g0r {
    public final SharedPreferences a;
    public final Resources b;
    public Boolean c;

    public g0r(SharedPreferences sharedPreferences, Resources resources) {
        sharedPreferences.getClass();
        resources.getClass();
        this.a = sharedPreferences;
        this.b = resources;
    }

    public final boolean a() {
        return this.a.getBoolean("DISPLAY_SPEED", false);
    }

    public final String b() {
        Resources resources = this.b;
        String string = resources.getString(R.string.gps_tracking_type_fused_value);
        string.getClass();
        String string2 = resources.getString(R.string.gps_tracking_type_fused);
        string2.getClass();
        String string3 = resources.getString(R.string.preference_key_gps_tracking);
        string3.getClass();
        String string4 = this.a.getString(string3, string);
        string4.getClass();
        return string2.equalsIgnoreCase(string4) ? string : string4;
    }

    public final String c() {
        String string = this.b.getString(R.string.preference_key_marketing_language);
        string.getClass();
        String string2 = this.a.getString(string, "");
        string2.getClass();
        return string2;
    }

    public final boolean d() {
        Resources resources = this.b;
        String string = resources.getString(R.string.preference_key_email_preferences);
        string.getClass();
        String string2 = this.a.getString(string, resources.getString(R.string.pref_email_subscribed));
        return string2 != null && string2.equalsIgnoreCase(resources.getString(R.string.pref_email_unsubscribed));
    }

    public final boolean e() {
        Boolean boolValueOf = this.c;
        if (boolValueOf == null) {
            Resources resources = this.b;
            String string = resources.getString(R.string.preference_key_unit_system);
            string.getClass();
            String string2 = this.a.getString(string, null);
            boolValueOf = mbj.h0(string2) ? Boolean.valueOf(Intrinsics.f(resources.getString(R.string.preference_units_metric), string2)) : null;
        }
        if (boolValueOf == null) {
            String country = w2l.j.T0().getCountry();
            boolValueOf = Boolean.valueOf(("US".equals(country) || "LR".equals(country) || "MM".equals(country)) ? false : true);
        }
        return boolValueOf.booleanValue();
    }

    public final void f(String str) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public final void g(int i) {
        y.g("PreferencesManager", "setRecorderStatus: " + eez.getEntries().get(i));
        i(i, "RECORDER_STATUS");
    }

    public final void h(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public final void i(int i, String str) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public final void j(long j, String str) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    public final void k(String str, String str2) {
        str.getClass();
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public final boolean l() {
        String string = this.b.getString(R.string.gps_tracking_type_fused_value);
        string.getClass();
        return !string.equalsIgnoreCase(b());
    }
}
