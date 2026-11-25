package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements b4f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ List b;

    public /* synthetic */ q(List list, byte b) {
        this.a = b;
        this.b = list;
    }

    @Override // defpackage.b4f
    public final void a(h4f h4fVar) {
        byte b = this.a;
        Boolean boolValueOf = null;
        List list = this.b;
        switch (b) {
            case 0:
                if (!qp6.a.contains(r.class)) {
                    try {
                        h4fVar.getClass();
                        try {
                            if (h4fVar.c == null) {
                                JSONObject jSONObject = h4fVar.d;
                                if (jSONObject != null) {
                                    boolValueOf = Boolean.valueOf(jSONObject.getBoolean("success"));
                                }
                                if (Intrinsics.f(boolValueOf, Boolean.TRUE)) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        pjf.B(((jtg) it.next()).a);
                                    }
                                }
                            }
                        } catch (JSONException unused) {
                            return;
                        }
                    } catch (Throwable th) {
                        qp6.a(r.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                h4fVar.getClass();
                try {
                    if (h4fVar.c == null) {
                        JSONObject jSONObject2 = h4fVar.d;
                        if (jSONObject2 != null) {
                            boolValueOf = Boolean.valueOf(jSONObject2.getBoolean("success"));
                        }
                        if (Intrinsics.f(boolValueOf, Boolean.TRUE)) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                pjf.B(((jtg) it2.next()).a);
                            }
                        }
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
        }
    }
}
