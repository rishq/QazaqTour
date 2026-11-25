package defpackage;

import android.app.Service;
import android.content.Intent;
import android.view.View;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s72 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ int c;
    public /* synthetic */ Object d;
    public /* synthetic */ Object e;
    public /* synthetic */ Object f;

    public /* synthetic */ s72(wt40 wt40Var, View view, do40 do40Var, int i) {
        this.b = (byte) 2;
        this.d = wt40Var;
        this.e = view;
        this.f = do40Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ((t72) this.f).c.execute(new a6e(this, oo3.v(new r72(this), true), false, (byte) 2));
                break;
            case 1:
                HashMap map = new HashMap();
                map.put("event", "precacheComplete");
                map.put("src", (String) this.d);
                map.put("cachedSrc", (String) this.e);
                map.put("totalBytes", Integer.toString(this.c));
                ds40.i((ds40) this.f, map);
                break;
            case 2:
                ((wt40) this.d).t((View) this.e, (do40) this.f, this.c - 1);
                break;
            default:
                iq60 iq60Var = (iq60) this.d;
                int i = this.c;
                qc60 qc60Var = (qc60) this.e;
                Intent intent = (Intent) this.f;
                xv60 xv60Var = (xv60) ((Service) iq60Var.b);
                if (xv60Var.a(i)) {
                    qc60Var.p.a(Integer.valueOf(i), "Local AppMeasurementService processed last upload request. StartId");
                    iq60Var.c().p.b("Completed wakeful intent.");
                    xv60Var.b(intent);
                }
                break;
        }
    }

    public /* synthetic */ s72(Object obj, Serializable serializable, Serializable serializable2, int i, byte b) {
        this.b = b;
        this.f = obj;
        this.d = serializable;
        this.e = serializable2;
        this.c = i;
    }
}
