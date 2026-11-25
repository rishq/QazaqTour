package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class srv {
    public final fc2 a;
    public final String b;
    public ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public int e;

    public srv(fc2 fc2Var, String str) {
        this.a = fc2Var;
        this.b = str;
    }

    public final synchronized void a(zm1 zm1Var) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            zm1Var.getClass();
            if (this.c.size() + this.d.size() >= 1000) {
                this.e++;
            } else {
                this.c.add(zm1Var);
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final synchronized void b(boolean z) {
        if (qp6.a.contains(this)) {
            return;
        }
        if (z) {
            try {
                this.c.addAll(this.d);
            } catch (Throwable th) {
                qp6.a(this, th);
                return;
            }
        }
        this.d.clear();
        this.e = 0;
    }

    public final synchronized List c() {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            ArrayList arrayList = this.c;
            this.c = new ArrayList();
            return arrayList;
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public final int d(e4f e4fVar, Context context, boolean z, boolean z2) {
        Throwable th;
        Throwable th2;
        boolean zF;
        if (qp6.a.contains(this)) {
            return 0;
        }
        try {
            try {
                synchronized (this) {
                    try {
                        int i = this.e;
                        gxa gxaVar = gxa.a;
                        gxa.c(this.c);
                        this.d.addAll(this.c);
                        this.c.clear();
                        JSONArray jSONArray = new JSONArray();
                        for (zm1 zm1Var : this.d) {
                            try {
                                String str = zm1Var.f;
                                if (str == null) {
                                    zF = true;
                                } else {
                                    String string = zm1Var.b.toString();
                                    string.getClass();
                                    zF = Intrinsics.f(cb60.F(string), str);
                                }
                                if (!zF) {
                                    Intrinsics.j(zm1Var, "Event with invalid checksum: ");
                                    y8c y8cVar = y8c.a;
                                } else if (z || !zm1Var.c) {
                                    jSONArray.put(zm1Var.b);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            Unit unit = Unit.a;
                            e(e4fVar, context, i, jSONArray, z2);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th4) {
                            th = th4;
                            qp6.a(this, th);
                            return 0;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                qp6.a(this, th);
                return 0;
            }
        } catch (Throwable th7) {
            th = th7;
            th = th;
            qp6.a(this, th);
            return 0;
        }
    }

    public final void e(e4f e4fVar, Context context, int i, JSONArray jSONArray, boolean z) {
        JSONObject jSONObject;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            try {
                HashMap map = co1.a;
                jSONObject = co1.a(bo1.CUSTOM_APP_EVENTS, this.a, this.b, z, context);
                if (this.e > 0) {
                    jSONObject.put("num_skipped_events", i);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            e4fVar.c = jSONObject;
            Bundle bundle = e4fVar.d;
            String string = jSONArray.toString();
            string.getClass();
            bundle.putString("custom_events", string);
            e4fVar.e = string;
            e4fVar.d = bundle;
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
