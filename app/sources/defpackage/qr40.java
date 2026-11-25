package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qr40 {
    public final HashMap a = new HashMap();
    public final ArrayList b = new ArrayList();
    public final Context c;

    public qr40(Context context) {
        this.c = context;
    }

    public final void a() {
        qa40 qa40Var = xa40.aa;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            m170 m170Var = g470.A.c;
            HashMap mapI = m170.I((String) qb40Var.c.a(xa40.fa));
            for (String str : mapI.keySet()) {
                synchronized (this) {
                    try {
                        if (!this.a.containsKey(str)) {
                            boolean zEquals = Objects.equals(str, "__default__");
                            Context context = this.c;
                            SharedPreferences defaultSharedPreferences = zEquals ? PreferenceManager.getDefaultSharedPreferences(context) : context.getSharedPreferences(str, 0);
                            to40 to40Var = new to40((byte) 1, this, str);
                            this.a.put(str, to40Var);
                            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(to40Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            wp40 wp40Var = new wp40(mapI);
            synchronized (this) {
                this.b.add(wp40Var);
            }
        }
    }
}
