package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.google.android.gms.internal.measurement.zzdw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zzq {
    public final Context a;
    public final String b;
    public long c;
    public boolean d;
    public Object e;
    public Object f;
    public Comparable g;
    public Object h;
    public Object i;
    public Object j;

    public zzq(Context context, zzdw zzdwVar, Long l) {
        this.d = true;
        cn1.x(context);
        Context applicationContext = context.getApplicationContext();
        cn1.x(applicationContext);
        this.a = applicationContext;
        this.i = l;
        if (zzdwVar != null) {
            this.h = zzdwVar;
            this.b = zzdwVar.g;
            this.e = zzdwVar.f;
            this.f = zzdwVar.e;
            this.d = zzdwVar.d;
            this.c = zzdwVar.c;
            this.j = zzdwVar.i;
            Bundle bundle = zzdwVar.h;
            if (bundle != null) {
                this.g = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }

    public SharedPreferences.Editor a() {
        if (!this.d) {
            return b().edit();
        }
        SharedPreferences.Editor editor = (SharedPreferences.Editor) this.f;
        if (editor != null) {
            return editor;
        }
        SharedPreferences.Editor editorEdit = b().edit();
        this.f = editorEdit;
        return editorEdit;
    }

    public SharedPreferences b() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = this.a.getSharedPreferences(this.b, 0);
        this.e = sharedPreferences2;
        return sharedPreferences2;
    }

    public PreferenceScreen c(Context context, int i, PreferenceScreen preferenceScreen) {
        this.d = true;
        tzq tzqVar = new tzq(context, this);
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            PreferenceGroup preferenceGroupC = tzqVar.c(xml, preferenceScreen);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preferenceGroupC;
            preferenceScreen2.k(this);
            SharedPreferences.Editor editor = (SharedPreferences.Editor) this.f;
            if (editor != null) {
                editor.apply();
            }
            this.d = false;
            return preferenceScreen2;
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    public zzq(Context context) {
        this.c = 0L;
        this.a = context;
        this.b = context.getPackageName() + "_preferences";
        this.e = null;
    }
}
