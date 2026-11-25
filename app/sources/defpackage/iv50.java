package defpackage;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iv50 extends fv50 {
    public final HashSet c;
    public final JSONObject d;
    public final long e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv50(ne20 ne20Var, HashSet hashSet, JSONObject jSONObject, long j, byte b) {
        super(ne20Var);
        this.f = b;
        this.c = new HashSet(hashSet);
        this.d = jSONObject;
        this.e = j;
    }

    @Override // defpackage.fv50
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        iu50 iu50Var;
        switch (this.f) {
            case 0:
                b(str);
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (iu50Var = iu50.c) != null) {
                    for (xt50 xt50Var : Collections.unmodifiableCollection(iu50Var.a)) {
                        if (this.c.contains(xt50Var.g)) {
                            vu50 vu50Var = xt50Var.d;
                            if (this.e >= vu50Var.c) {
                                vu50Var.d = (byte) 2;
                                ou50.b(vu50Var.a(), "setNativeViewHierarchy", str, vu50Var.a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    public void b(String str) {
        iu50 iu50Var = iu50.c;
        if (iu50Var != null) {
            for (xt50 xt50Var : Collections.unmodifiableCollection(iu50Var.a)) {
                if (this.c.contains(xt50Var.g)) {
                    vu50 vu50Var = xt50Var.d;
                    if (this.e >= vu50Var.c && vu50Var.d != 3) {
                        vu50Var.d = (byte) 3;
                        ou50.b(vu50Var.a(), "setNativeViewHierarchy", str, vu50Var.a);
                    }
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        byte b = this.f;
        JSONObject jSONObject = this.d;
        switch (b) {
            case 0:
                return jSONObject.toString();
            default:
                ne20 ne20Var = this.b;
                if (yu50.e(jSONObject, (JSONObject) ne20Var.c)) {
                    return null;
                }
                ne20Var.c = jSONObject;
                return jSONObject.toString();
        }
    }

    @Override // defpackage.fv50, android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f) {
            case 0:
                String str = (String) obj;
                b(str);
                super.onPostExecute(str);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
