package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.qazaqtour.qazaqtour.R;
import java.net.InetAddress;
import java.net.URI;
import java.util.HashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xf10 implements ifw, pe5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ag10 c;

    public /* synthetic */ xf10(ag10 ag10Var, byte b) {
        this.b = b;
        this.c = ag10Var;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        boolean zEquals;
        byte b = this.b;
        ag10 ag10Var = this.c;
        switch (b) {
            case 0:
                if (!ag10Var.n.getRequiresNetwork()) {
                    y.e("UpdateWorker", "Update does not require network");
                    qewVar.b(Boolean.TRUE);
                } else {
                    ConnectivityManager connectivityManager = ag10Var.b;
                    Context context = ag10Var.a;
                    boolean z = false;
                    if (p0n.e(connectivityManager)) {
                        try {
                            ri1.a.getClass();
                            if (InetAddress.getByName(new URI(ri1.a(context)).getHost()) != null) {
                                z = true;
                            }
                        } catch (Exception unused) {
                            StringBuilder sb = new StringBuilder("Server unreachable, WIFI=");
                            sb.append(p0n.f(connectivityManager));
                            sb.append(" / Cell connection=");
                            try {
                                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
                                zEquals = (networkInfo == null || networkInfo.getState() == null) ? false : networkInfo.getState().equals(NetworkInfo.State.CONNECTED);
                            } catch (Exception unused2) {
                            }
                            sb.append(zEquals);
                            y.h("NetworkUtil", sb.toString());
                        }
                    }
                    y.e("UpdateWorker", "Network availability: " + z);
                    qewVar.b(Boolean.valueOf(z));
                    String strZ = s39.z("Update_Network_Check");
                    String string = ag10Var.n.toString();
                    HashMap map = new HashMap();
                    String strK = fbu.k("reason", map, string, strZ);
                    HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
                    String strValueOf = String.valueOf(z);
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.put(s39.z("result"), strValueOf);
                    r01.d(s39.z(strK), !map2.isEmpty() ? new HashMap(map2) : null);
                }
                break;
            default:
                Resources resources = ag10Var.c;
                try {
                    ws10 ws10Var = ag10Var.d.k;
                    lf20 lf20Var = ag10Var.f;
                    String string2 = resources.getString(R.string.localization_key);
                    string2.getClass();
                    String string3 = resources.getString(R.string.default_localization_key);
                    string3.getClass();
                    String string4 = ag10Var.e.a.getString("LAST_LOCALIZATION", null);
                    boolean zEqualsIgnoreCase = string2.equalsIgnoreCase(string3);
                    if (ag10Var.o) {
                        ag10Var.n = zf10.None;
                        y.e("UpdateWorker", "needsUpdate - Update already completed");
                        qewVar.b(Boolean.FALSE);
                    }
                    boolean z2 = lf20Var.b;
                    boolean z3 = lf20Var.c;
                    if (!z2) {
                        if (string4 != null && string4.length() != 0) {
                            if (!string2.equalsIgnoreCase(string4)) {
                                zf10 zf10Var = ws10Var.t() ? string4.equals(string3) ? zf10.LanguageChangeFromDefault : zf10.LanguageChange : zf10.LanguageChangeNotAuthenticated;
                                ag10Var.n = zf10Var;
                                y.e("UpdateWorker", "needsUpdate - " + zf10Var);
                                qewVar.b(Boolean.TRUE);
                                String strZ2 = s39.z("Update_Check");
                                String string5 = ag10Var.n.toString();
                                HashMap map3 = new HashMap();
                                map3.put(s39.z("result"), string5);
                                String strZ3 = s39.z(strZ2);
                                HashMap map4 = !map3.isEmpty() ? new HashMap(map3) : null;
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(s39.z("previous_locale"), string4);
                                String strZ4 = s39.z(strZ3);
                                HashMap map5 = !map4.isEmpty() ? new HashMap(map4) : null;
                                if (map5 == null) {
                                    map5 = new HashMap();
                                }
                                map5.put(s39.z("current_locale"), string2);
                                uq50.e0(new s39(strZ4, map5).V("new_install", String.valueOf(z2)).V("upgrade", String.valueOf(z3)));
                            } else if (!z3) {
                                zf10 zf10Var2 = zf10.None;
                                ag10Var.n = zf10Var2;
                                y.e("UpdateWorker", "needsUpdate - " + zf10Var2);
                                qewVar.b(Boolean.FALSE);
                                String strZ5 = s39.z("Update_Check");
                                String string6 = ag10Var.n.toString();
                                HashMap map6 = new HashMap();
                                map6.put(s39.z("result"), string6);
                                String strZ6 = s39.z(strZ5);
                                HashMap map7 = !map6.isEmpty() ? new HashMap(map6) : null;
                                if (map7 == null) {
                                    map7 = new HashMap();
                                }
                                map7.put(s39.z("previous_locale"), string4);
                                String strZ7 = s39.z(strZ6);
                                HashMap map8 = !map7.isEmpty() ? new HashMap(map7) : null;
                                if (map8 == null) {
                                    map8 = new HashMap();
                                }
                                map8.put(s39.z("current_locale"), string2);
                                uq50.e0(new s39(strZ7, map8).V("new_install", String.valueOf(z2)).V("upgrade", String.valueOf(z3)));
                            } else {
                                zf10 zf10Var3 = zf10.VersionUpgrade;
                                ag10Var.n = zf10Var3;
                                y.e("UpdateWorker", "needsUpdate - " + zf10Var3);
                                qewVar.b(Boolean.TRUE);
                                String strZ8 = s39.z("Update_Check");
                                String string7 = ag10Var.n.toString();
                                HashMap map9 = new HashMap();
                                map9.put(s39.z("result"), string7);
                                String strZ9 = s39.z(strZ8);
                                HashMap map10 = !map9.isEmpty() ? new HashMap(map9) : null;
                                if (map10 == null) {
                                    map10 = new HashMap();
                                }
                                map10.put(s39.z("previous_locale"), string4);
                                String strZ10 = s39.z(strZ9);
                                HashMap map11 = !map10.isEmpty() ? new HashMap(map10) : null;
                                if (map11 == null) {
                                    map11 = new HashMap();
                                }
                                map11.put(s39.z("current_locale"), string2);
                                uq50.e0(new s39(strZ10, map11).V("new_install", String.valueOf(z2)).V("upgrade", String.valueOf(z3)));
                            }
                        }
                        if (!zEqualsIgnoreCase) {
                            zf10 zf10Var4 = ws10Var.t() ? zf10.LanguageChangeFromDefault : zf10.LanguageChangeNotAuthenticated;
                            ag10Var.n = zf10Var4;
                            y.e("UpdateWorker", "needsUpdate - " + zf10Var4);
                            qewVar.b(Boolean.TRUE);
                            String strZ11 = s39.z("Update_Check");
                            String string8 = ag10Var.n.toString();
                            HashMap map12 = new HashMap();
                            map12.put(s39.z("result"), string8);
                            String strZ12 = s39.z(strZ11);
                            HashMap map13 = !map12.isEmpty() ? new HashMap(map12) : null;
                            if (string4 == null) {
                                string4 = "none";
                            }
                            if (map13 == null) {
                                map13 = new HashMap();
                            }
                            map13.put(s39.z("previous_locale"), string4);
                            String strZ13 = s39.z(strZ12);
                            HashMap map14 = !map13.isEmpty() ? new HashMap(map13) : null;
                            if (map14 == null) {
                                map14 = new HashMap();
                            }
                            map14.put(s39.z("current_locale"), string2);
                            uq50.e0(new s39(strZ13, map14).V("new_install", String.valueOf(z2)).V("upgrade", String.valueOf(z3)));
                        } else {
                            zf10 zf10Var5 = zf10.VersionUpgrade;
                            ag10Var.n = zf10Var5;
                            y.e("UpdateWorker", "needsUpdate - " + zf10Var5);
                            qewVar.b(Boolean.TRUE);
                            String strZ14 = s39.z("Update_Check");
                            String string9 = ag10Var.n.toString();
                            HashMap map15 = new HashMap();
                            map15.put(s39.z("result"), string9);
                            String strZ15 = s39.z(strZ14);
                            HashMap map16 = !map15.isEmpty() ? new HashMap(map15) : null;
                            if (string4 == null) {
                                string4 = "none";
                            }
                            if (map16 == null) {
                                map16 = new HashMap();
                            }
                            map16.put(s39.z("previous_locale"), string4);
                            String strZ16 = s39.z(strZ15);
                            HashMap map17 = !map16.isEmpty() ? new HashMap(map16) : null;
                            if (map17 == null) {
                                map17 = new HashMap();
                            }
                            map17.put(s39.z("current_locale"), string2);
                            uq50.e0(new s39(strZ16, map17).V("new_install", String.valueOf(z2)).V("upgrade", String.valueOf(z3)));
                        }
                    } else {
                        zf10 zf10Var6 = zf10.FirstLaunch;
                        ag10Var.n = zf10Var6;
                        y.e("UpdateWorker", "needsUpdate - " + zf10Var6);
                        qewVar.b(Boolean.TRUE);
                        String strZ17 = s39.z("Update_Check");
                        String string10 = ag10Var.n.toString();
                        HashMap map18 = new HashMap();
                        map18.put(s39.z("result"), string10);
                        String strZ18 = s39.z(strZ17);
                        HashMap map19 = !map18.isEmpty() ? new HashMap(map18) : null;
                        if (string4 == null) {
                            string4 = "none";
                        }
                        if (map19 == null) {
                            map19 = new HashMap();
                        }
                        map19.put(s39.z("previous_locale"), string4);
                        String strZ19 = s39.z(strZ18);
                        HashMap map20 = !map19.isEmpty() ? new HashMap(map19) : null;
                        if (map20 == null) {
                            map20 = new HashMap();
                        }
                        map20.put(s39.z("current_locale"), string2);
                        uq50.e0(new s39(strZ19, map20).V("new_install", String.valueOf(z2)).V("upgrade", String.valueOf(z3)));
                    }
                } catch (Exception e) {
                    y.b("UpdateWorker", "Error determining upgrade state", e);
                    qewVar.a(e);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        ag10 ag10Var = this.c;
        try {
            int i = ag10Var.p;
            lf20 lf20Var = ag10Var.f;
            g0r g0rVar = ag10Var.e;
            ag10Var.p = i + 1;
            hvp hvpVar = new hvp("UpdateWorker", "performUpdate");
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            String string = g0rVar.a.getString("LAST_LOCALIZATION", null);
            String string2 = ag10Var.c.getString(R.string.localization_key);
            string2.getClass();
            HashMap mapD = sjk.d(new Pair("startup_check_id", lf20Var.g), new Pair("current_build_number", Integer.valueOf(lf20Var.e)), new Pair("candidate_build_number", Integer.valueOf(lf20Var.f)), new Pair("current_language", string), new Pair("candidate_language", string2), new Pair("update_reason", ag10Var.n.getAnalyticsString()));
            r01.d(s39.z("Startup_Check_Started"), !mapD.isEmpty() ? new HashMap(mapD) : null);
            if (ag10Var.n == zf10.FirstLaunch) {
                hvpVar.e("Purging any existing OTC databases");
                ag10Var.b(hvpVar, mapD);
            }
            if (ag10Var.n.getClearLocalContent() && !ag10Var.a(hvpVar, mapD)) {
                ee5Var.onError(new q2((byte) 11, false));
                return;
            }
            gn1.V(new yf10(ag10Var, objArr2 == true ? 1 : 0, (byte) 1));
            hvpVar.e("metadataUpdater complete");
            if (ag10Var.n.getClearLocalContent()) {
                ln1.f0(ag10Var.l, null, null, new rv6(ag10Var, objArr == true ? 1 : 0, (byte) 8), 3);
            }
            g0rVar.k("LAST_LOCALIZATION", string2);
            if (ag10Var.d.k.t() && ag10Var.n.getClearLocalContent()) {
                ag10Var.c(hvpVar);
            }
            hvpVar.b("");
            String strZ = s39.z("Startup_Check_Finished");
            HashMap map = !mapD.isEmpty() ? new HashMap(mapD) : null;
            String strValueOf = String.valueOf(hvpVar.a.a());
            if (map == null) {
                map = new HashMap();
            }
            map.put(s39.z("duration"), strValueOf);
            r01.d(s39.z(strZ), map.isEmpty() ? null : new HashMap(map));
            ag10Var.o = true;
            ee5Var.a();
        } catch (Exception e) {
            y.b("UpdateWorker", "Error performing update - " + ag10Var.n + " - " + ag10Var.p, e);
            ee5Var.onError(e);
        }
    }
}
