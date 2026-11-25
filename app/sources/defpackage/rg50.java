package defpackage;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rg50 {
    public final String c;
    public hp50 d = null;
    public fp50 e = null;
    public zzv f = null;
    public final Map b = Collections.synchronizedMap(new HashMap());
    public final List a = Collections.synchronizedList(new ArrayList());

    public rg50(String str) {
        this.c = str;
    }

    public static String b(fp50 fp50Var) {
        return ((Boolean) qb40.d.c.a(xa40.z3)).booleanValue() ? fp50Var.p0 : fp50Var.w;
    }

    public final void a(fp50 fp50Var) {
        String strB = b(fp50Var);
        Map map = this.b;
        Object obj = map.get(strB);
        List list = this.a;
        int iIndexOf = list.indexOf(obj);
        if (iIndexOf < 0 || iIndexOf >= map.size()) {
            iIndexOf = list.indexOf(this.f);
        }
        if (iIndexOf < 0 || iIndexOf >= map.size()) {
            return;
        }
        this.f = (zzv) list.get(iIndexOf);
        while (true) {
            iIndexOf++;
            if (iIndexOf >= list.size()) {
                return;
            }
            zzv zzvVar = (zzv) list.get(iIndexOf);
            zzvVar.c = 0L;
            zzvVar.d = null;
        }
    }

    public final synchronized void c(fp50 fp50Var, int i) {
        Map map = this.b;
        String strB = b(fp50Var);
        if (map.containsKey(strB)) {
            return;
        }
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = fp50Var.v.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                bundle.putString(next, fp50Var.v.getString(next));
            } catch (JSONException unused) {
            }
        }
        zzv zzvVar = new zzv(fp50Var.E, 0L, null, bundle, fp50Var.F, fp50Var.G, fp50Var.H, fp50Var.I);
        try {
            this.a.add(i, zzvVar);
        } catch (IndexOutOfBoundsException e) {
            g470.A.g.h("AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation", e);
        }
        this.b.put(strB, zzvVar);
    }

    public final void d(fp50 fp50Var, long j, zze zzeVar, boolean z) {
        String strB = b(fp50Var);
        Map map = this.b;
        if (map.containsKey(strB)) {
            if (this.e == null) {
                this.e = fp50Var;
            }
            zzv zzvVar = (zzv) map.get(strB);
            zzvVar.c = j;
            zzvVar.d = zzeVar;
            if (((Boolean) qb40.d.c.a(xa40.s6)).booleanValue() && z) {
                this.f = zzvVar;
            }
        }
    }
}
