package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cgn {
    public static final Object i = new Object();
    public final g0r a;
    public final wfn b;
    public final wxc c;
    public qty d;
    public qty e;
    public qty f;
    public ArrayList g;
    public ArrayList h;

    public cgn(g0r g0rVar, wfn wfnVar, wxc wxcVar) {
        this.a = g0rVar;
        this.b = wfnVar;
        this.c = wxcVar;
    }

    public final List a() {
        ArrayList arrayList = this.h;
        if (arrayList == null || arrayList.isEmpty()) {
            hvp hvpVar = new hvp("OTCStorageManager", "Collecting tilestores");
            synchronized (i) {
                try {
                    ArrayList arrayList2 = this.h;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        qty qtyVarC = c();
                        if (qtyVarC != null) {
                            arrayList3.add(qtyVarC);
                        }
                        hvpVar.e("Cache tile store complete");
                        qty qtyVarD = d();
                        if (qtyVarD != null && !arrayList3.contains(qtyVarD)) {
                            arrayList3.add(qtyVarD);
                        }
                        hvpVar.e("Internal tile store complete");
                        this.c.getClass();
                        if (wxc.g()) {
                            for (ya30 ya30Var : (ArrayList) b()) {
                                if (ya30Var != null && !arrayList3.contains(ya30Var)) {
                                    arrayList3.add(ya30Var);
                                }
                            }
                        }
                        hvpVar.e("External aux tile store complete");
                        ya30 ya30VarE = e();
                        if (ya30VarE != null && !arrayList3.contains(ya30VarE)) {
                            arrayList3.add(ya30VarE);
                        }
                        hvpVar.e("Download tile store complete");
                        y.e("OTCStorageManager", String.format("Found %d total tile stores", Integer.valueOf(arrayList3.size())));
                        this.h = arrayList3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hvpVar.a();
        }
        return this.h;
    }

    public final List b() {
        if (this.g == null) {
            synchronized (i) {
                try {
                    if (this.g == null) {
                        this.g = new ArrayList();
                        this.c.getClass();
                        if (wxc.g()) {
                            for (String str : this.c.b()) {
                                qty qtyVar = this.f;
                                if (qtyVar == null || !str.equals(qtyVar.f)) {
                                    y.e("OTCStorageManager", "External tile store found at " + str);
                                    this.g.add(this.b.a(str));
                                } else {
                                    y.e("OTCStorageManager", "Skipping external store at " + str + " - already download store");
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.g;
    }

    public final qty c() {
        qty qtyVarA;
        qty qtyVar = this.d;
        if (qtyVar != null) {
            return qtyVar;
        }
        synchronized (i) {
            try {
                qtyVarA = this.d;
                if (qtyVarA == null) {
                    this.c.getClass();
                    if (wxc.g()) {
                        y.e("OTCStorageManager", "Using external cache store");
                        qtyVarA = this.b.a(this.c.c("tile_cache.db"));
                        this.d = qtyVarA;
                    } else {
                        y.e("OTCStorageManager", "Using internal cache store");
                        qtyVarA = this.b.a(this.c.d("tile_cache.db"));
                        this.d = qtyVarA;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qtyVarA;
    }

    public final qty d() {
        qty qtyVarA;
        qty qtyVar = this.e;
        if (qtyVar != null) {
            return qtyVar;
        }
        synchronized (i) {
            try {
                qtyVarA = this.e;
                if (qtyVarA == null) {
                    qtyVarA = this.b.a(this.c.d("tiles.db"));
                    this.e = qtyVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qtyVarA;
    }

    public final ya30 e() {
        qty qtyVarD;
        qty qtyVar = this.f;
        if (qtyVar != null) {
            return qtyVar;
        }
        synchronized (i) {
            try {
                qtyVarD = this.f;
                if (qtyVarD == null) {
                    String string = this.a.a.getString("TILE_CACHE_DB_LOCATION", "");
                    string.getClass();
                    if ("INTERNAL".equalsIgnoreCase(string)) {
                        y.e("OTCStorageManager", "Using internal download store - user preference");
                        qtyVarD = d();
                        this.f = qtyVarD;
                    } else {
                        this.c.getClass();
                        if (wxc.g()) {
                            String strC = this.c.c("tiles.db");
                            if (!TextUtils.isEmpty(strC)) {
                                y.e("OTCStorageManager", "Using external download store at " + strC);
                                this.f = this.b.a(strC);
                            }
                        }
                        qtyVarD = this.f;
                        if (qtyVarD == null) {
                            y.e("OTCStorageManager", "Using internal download store");
                            qtyVarD = d();
                            this.f = qtyVarD;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qtyVarD;
    }
}
