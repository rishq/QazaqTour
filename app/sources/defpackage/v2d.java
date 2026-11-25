package defpackage;

import android.os.Bundle;
import com.google.firebase.abt.AbtException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v2d {
    public final Cfor a;
    public Integer b = null;

    public v2d(Cfor cfor) {
        this.a = cfor;
    }

    public static boolean a(ArrayList arrayList, o6 o6Var) {
        String strC = o6Var.c();
        String strD = o6Var.d();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o6 o6Var2 = (o6) it.next();
            if (o6Var2.c().equals(strC) && o6Var2.d().equals(strD)) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList b() {
        lc0 lc0Var = (lc0) ((ic0) this.a.get());
        lc0Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : ((je50) lc0Var.a.c).c("frc", "")) {
            cgg cggVar = u740.a;
            cn1.x(bundle);
            hc0 hc0Var = new hc0();
            String str = (String) nz50.a(bundle, "origin", String.class, null);
            cn1.x(str);
            hc0Var.a = str;
            String str2 = (String) nz50.a(bundle, "name", String.class, null);
            cn1.x(str2);
            hc0Var.b = str2;
            hc0Var.c = nz50.a(bundle, "value", Object.class, null);
            hc0Var.d = (String) nz50.a(bundle, "trigger_event_name", String.class, null);
            hc0Var.e = ((Long) nz50.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            hc0Var.f = (String) nz50.a(bundle, "timed_out_event_name", String.class, null);
            hc0Var.g = (Bundle) nz50.a(bundle, "timed_out_event_params", Bundle.class, null);
            hc0Var.h = (String) nz50.a(bundle, "triggered_event_name", String.class, null);
            hc0Var.i = (Bundle) nz50.a(bundle, "triggered_event_params", Bundle.class, null);
            hc0Var.j = ((Long) nz50.a(bundle, "time_to_live", Long.class, 0L)).longValue();
            hc0Var.k = (String) nz50.a(bundle, "expired_event_name", String.class, null);
            hc0Var.l = (Bundle) nz50.a(bundle, "expired_event_params", Bundle.class, null);
            hc0Var.n = ((Boolean) nz50.a(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            hc0Var.m = ((Long) nz50.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            hc0Var.o = ((Long) nz50.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(hc0Var);
        }
        return arrayList;
    }

    public final void c(ArrayList arrayList) {
        Object obj;
        String str;
        String str2;
        String str3;
        Cfor cfor = this.a;
        if (cfor.get() == null) {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
        ArrayList<o6> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(o6.b((Map) it.next()));
        }
        String str4 = null;
        if (arrayList2.isEmpty()) {
            if (cfor.get() == null) {
                throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
            }
            Iterator it2 = b().iterator();
            while (it2.hasNext()) {
                String str5 = ((hc0) it2.next()).b;
                je50 je50Var = (je50) ((lc0) ((ic0) cfor.get())).a.c;
                je50Var.g(new jg50(je50Var, str5, str4, str4, (byte) 1));
            }
            return;
        }
        if (cfor.get() == null) {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
        ArrayList arrayListB = b();
        ArrayList<o6> arrayList3 = new ArrayList();
        Iterator it3 = arrayListB.iterator();
        while (it3.hasNext()) {
            arrayList3.add(o6.a((hc0) it3.next()));
        }
        ArrayList arrayList4 = new ArrayList();
        for (o6 o6Var : arrayList3) {
            if (!a(arrayList2, o6Var)) {
                arrayList4.add(o6Var.e());
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            String str6 = ((hc0) it4.next()).b;
            je50 je50Var2 = (je50) ((lc0) ((ic0) cfor.get())).a.c;
            je50Var2.g(new jg50(je50Var2, str6, str4, str4, (byte) 1));
        }
        ArrayList<o6> arrayList5 = new ArrayList();
        for (o6 o6Var2 : arrayList2) {
            if (!a(arrayList3, o6Var2)) {
                arrayList5.add(o6Var2);
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(b());
        Integer numValueOf = this.b;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(((je50) ((lc0) ((ic0) cfor.get())).a.c).a("frc"));
            this.b = numValueOf;
        }
        int iIntValue = numValueOf.intValue();
        for (o6 o6Var3 : arrayList5) {
            while (arrayDeque.size() >= iIntValue) {
                String str7 = ((hc0) arrayDeque.pollFirst()).b;
                je50 je50Var3 = (je50) ((lc0) ((ic0) cfor.get())).a.c;
                je50Var3.g(new jg50(je50Var3, str7, str4, str4, (byte) 1));
            }
            hc0 hc0VarE = o6Var3.e();
            lc0 lc0Var = (lc0) ((ic0) cfor.get());
            lc0Var.getClass();
            cgg cggVar = u740.a;
            String str8 = hc0VarE.a;
            if (str8 != null && !str8.isEmpty() && (((obj = hc0VarE.c) == null || d160.a(obj) != null) && u740.d(str8) && u740.b(str8, hc0VarE.b) && (((str = hc0VarE.k) == null || (u740.a(hc0VarE.l, str) && u740.c(str8, hc0VarE.k, hc0VarE.l))) && (((str2 = hc0VarE.h) == null || (u740.a(hc0VarE.i, str2) && u740.c(str8, hc0VarE.h, hc0VarE.i))) && ((str3 = hc0VarE.f) == null || (u740.a(hc0VarE.g, str3) && u740.c(str8, hc0VarE.f, hc0VarE.g))))))) {
                s0f s0fVar = lc0Var.a;
                Bundle bundle = new Bundle();
                String str9 = hc0VarE.a;
                if (str9 != null) {
                    bundle.putString("origin", str9);
                }
                String str10 = hc0VarE.b;
                if (str10 != null) {
                    bundle.putString("name", str10);
                }
                Object obj2 = hc0VarE.c;
                if (obj2 != null) {
                    nz50.b(bundle, obj2);
                }
                String str11 = hc0VarE.d;
                if (str11 != null) {
                    bundle.putString("trigger_event_name", str11);
                }
                bundle.putLong("trigger_timeout", hc0VarE.e);
                String str12 = hc0VarE.f;
                if (str12 != null) {
                    bundle.putString("timed_out_event_name", str12);
                }
                Bundle bundle2 = hc0VarE.g;
                if (bundle2 != null) {
                    bundle.putBundle("timed_out_event_params", bundle2);
                }
                String str13 = hc0VarE.h;
                if (str13 != null) {
                    bundle.putString("triggered_event_name", str13);
                }
                Bundle bundle3 = hc0VarE.i;
                if (bundle3 != null) {
                    bundle.putBundle("triggered_event_params", bundle3);
                }
                bundle.putLong("time_to_live", hc0VarE.j);
                String str14 = hc0VarE.k;
                if (str14 != null) {
                    bundle.putString("expired_event_name", str14);
                }
                Bundle bundle4 = hc0VarE.l;
                if (bundle4 != null) {
                    bundle.putBundle("expired_event_params", bundle4);
                }
                bundle.putLong("creation_timestamp", hc0VarE.m);
                bundle.putBoolean("active", hc0VarE.n);
                bundle.putLong("triggered_timestamp", hc0VarE.o);
                je50 je50Var4 = (je50) s0fVar.c;
                je50Var4.g(new xe50(je50Var4, bundle, (byte) 0));
            }
            arrayDeque.offer(hc0VarE);
        }
    }
}
