package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tzd implements Runnable {
    public final /* synthetic */ byte b = 2;
    public /* synthetic */ int c;
    public /* synthetic */ Object d;
    public /* synthetic */ Object e;
    public /* synthetic */ Object f;
    public /* synthetic */ Object g;

    public /* synthetic */ tzd(ws60 ws60Var, Pair pair, r270 r270Var, w270 w270Var, int i) {
        this.d = ws60Var;
        this.e = pair;
        this.f = r270Var;
        this.g = w270Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                for (int i = 0; i < this.c; i++) {
                    View view = (View) ((ArrayList) this.d).get(i);
                    String str = (String) ((ArrayList) this.e).get(i);
                    WeakHashMap weakHashMap = tj20.a;
                    view.setTransitionName(str);
                    ((View) ((ArrayList) this.f).get(i)).setTransitionName((String) ((ArrayList) this.g).get(i));
                }
                break;
            case 1:
                Pair pair = (Pair) this.e;
                ((ow60) ((ws60) this.d).b.i).a(((Integer) pair.first).intValue(), (z270) pair.second, (r270) this.f, (w270) this.g, this.c);
                break;
            default:
                c86 c86Var = (c86) this.d;
                int i2 = this.c;
                Exception exc = (Exception) this.e;
                byte[] bArr = (byte[]) this.f;
                ln60 ln60Var = ((bm60) c86Var.d).a;
                qy60 qy60Var = ln60Var.m;
                wu30 wu30Var = ln60Var.h;
                qc60 qc60Var = ln60Var.j;
                if ((i2 == 200 || i2 == 204 || i2 == 304) && exc == null) {
                    uj60 uj60Var = ln60Var.i;
                    ln60.c(uj60Var);
                    uj60Var.w.c(true);
                    if (bArr == null || bArr.length == 0) {
                        ln60.e(qc60Var);
                        qc60Var.o.b("Deferred Deep Link response empty.");
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(new String(bArr));
                            String strOptString = jSONObject.optString("deeplink", "");
                            if (TextUtils.isEmpty(strOptString)) {
                                ln60.e(qc60Var);
                                qc60Var.o.b("Deferred Deep Link is empty.");
                            } else {
                                String strOptString2 = jSONObject.optString("gclid", "");
                                String strOptString3 = jSONObject.optString("gbraid", "");
                                String strOptString4 = jSONObject.optString("gad_source", "");
                                double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                                Bundle bundle = new Bundle();
                                ry60.a();
                                i460 i460Var = se40.S0;
                                if (!wu30Var.e2(null, i460Var)) {
                                    ln60.c(qy60Var);
                                    if (!qy60Var.c3(strOptString)) {
                                        ln60.e(qc60Var);
                                        qc60Var.k.c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                                    }
                                } else {
                                    ln60.c(qy60Var);
                                    if (!qy60Var.c3(strOptString)) {
                                        ln60.e(qc60Var);
                                        qc60Var.k.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                                    } else {
                                        if (!TextUtils.isEmpty(strOptString3)) {
                                            bundle.putString("gbraid", strOptString3);
                                        }
                                        if (!TextUtils.isEmpty(strOptString4)) {
                                            bundle.putString("gad_source", strOptString4);
                                        }
                                    }
                                }
                                ry60.a();
                                wu30Var.e2(null, i460Var);
                                bundle.putString("gclid", strOptString2);
                                bundle.putString("_cis", "ddp");
                                ln60Var.q.x2("auto", "_cmp", bundle);
                                ln60.c(qy60Var);
                                if (!TextUtils.isEmpty(strOptString) && qy60Var.A2(dOptDouble, strOptString)) {
                                    ((ln60) qy60Var.c).b.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                    break;
                                }
                            }
                        } catch (JSONException e) {
                            ln60.e(qc60Var);
                            qc60Var.h.a(e, "Failed to parse the Deferred Deep Link response. exception");
                            return;
                        }
                    }
                } else {
                    ln60.e(qc60Var);
                    qc60Var.k.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), exc);
                }
                break;
        }
    }

    public /* synthetic */ tzd() {
    }

    public tzd(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.c = i;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = arrayList3;
        this.g = arrayList4;
    }
}
