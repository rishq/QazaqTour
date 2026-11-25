package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qbt {
    public final vd50 a;
    public final ArrayList b = new ArrayList();
    public final eq c;

    public qbt(vd50 vd50Var) {
        this.a = vd50Var;
        if (vd50Var != null) {
            try {
                List<zzv> listJ = vd50Var.j();
                if (listJ != null) {
                    for (zzv zzvVar : listJ) {
                        eq eqVar = zzvVar != null ? new eq(zzvVar) : null;
                        if (eqVar != null) {
                            this.b.add(eqVar);
                        }
                    }
                }
            } catch (RemoteException e) {
                zvz.U("Could not forward getAdapterResponseInfo to ResponseInfo.", e);
            }
        }
        vd50 vd50Var2 = this.a;
        if (vd50Var2 == null) {
            return;
        }
        try {
            zzv zzvVarD = vd50Var2.d();
            if (zzvVarD != null) {
                this.c = new eq(zzvVarD);
            }
        } catch (RemoteException e2) {
            zvz.U("Could not forward getLoadedAdapterResponse to ResponseInfo.", e2);
        }
    }

    public final Bundle a() {
        try {
            vd50 vd50Var = this.a;
            if (vd50Var != null) {
                return vd50Var.c();
            }
        } catch (RemoteException e) {
            zvz.U("Could not forward getResponseExtras to ResponseInfo.", e);
        }
        return new Bundle();
    }

    public final JSONObject b() throws JSONException {
        String strE;
        JSONObject jSONObject = new JSONObject();
        String strF = null;
        vd50 vd50Var = this.a;
        if (vd50Var != null) {
            try {
                strE = vd50Var.e();
            } catch (RemoteException e) {
                zvz.U("Could not forward getResponseId to ResponseInfo.", e);
                strE = null;
            }
        } else {
            strE = null;
        }
        if (strE == null) {
            jSONObject.put("Response ID", "null");
        } else {
            jSONObject.put("Response ID", strE);
        }
        if (vd50Var != null) {
            try {
                strF = vd50Var.f();
            } catch (RemoteException e2) {
                zvz.U("Could not forward getMediationAdapterClassName to ResponseInfo.", e2);
            }
        }
        if (strF == null) {
            jSONObject.put("Mediation Adapter Class Name", "null");
        } else {
            jSONObject.put("Mediation Adapter Class Name", strF);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            jSONArray.put(((eq) it.next()).a());
        }
        jSONObject.put("Adapter Responses", jSONArray);
        eq eqVar = this.c;
        if (eqVar != null) {
            jSONObject.put("Loaded Adapter Response", eqVar.a());
        }
        Bundle bundleA = a();
        if (bundleA != null) {
            jSONObject.put("Response Extras", ua40.f.a.h(bundleA));
        }
        return jSONObject;
    }

    public final String toString() {
        try {
            return b().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
