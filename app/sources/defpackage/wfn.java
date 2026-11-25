package defpackage;

import android.content.Context;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wfn {
    public final Context a;
    public final ofy b;
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    public wfn(ofy ofyVar, Context context) {
        this.a = context;
        this.b = ofyVar;
    }

    public final qty a(String str) {
        qty qtyVar;
        boolean zExists;
        qty qtyVar2 = (qty) this.c.get(str);
        if (qtyVar2 != null) {
            return qtyVar2;
        }
        synchronized (this.d) {
            qtyVar = (qty) this.c.get(str);
            if (qtyVar == null) {
                boolean zExists2 = false;
                try {
                    zExists = new File(str).exists();
                } catch (Exception e) {
                    y.b("OTCDatabaseFactory", "Error attempting to determine if file exists", e);
                    zExists = false;
                }
                try {
                    qty qtyVar3 = new qty(this.a, str, this.b);
                    this.c.put(str, qtyVar3);
                    qtyVar = qtyVar3;
                } catch (Exception e2) {
                    try {
                        zExists2 = new File(str).exists();
                    } catch (Exception e3) {
                        y.b("OTCDatabaseFactory", "Error attempting to determine if file exists", e3);
                    }
                    y.b("OTCDatabaseFactory", String.format("Error while opening db at %s.  Exists before: %s, after: %s.  Size %d", str, Boolean.valueOf(zExists), Boolean.valueOf(zExists2), Long.valueOf(zExists2 ? new File(str).length() : 0L)), e2);
                    return null;
                }
            }
        }
        return qtyVar;
    }
}
