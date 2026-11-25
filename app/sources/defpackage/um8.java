package defpackage;

import com.amplitude.experiment.util.FetchException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class um8 implements jw3 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ e72 c;

    public um8(e72 e72Var) {
        this.c = e72Var;
    }

    @Override // defpackage.jw3
    public final void onFailure(xv3 xv3Var, IOException iOException) {
        byte b = this.b;
        e72 e72Var = this.c;
        switch (b) {
            case 0:
                e72Var.b(iOException);
                break;
            default:
                e72Var.b(iOException);
                break;
        }
    }

    @Override // defpackage.jw3
    public final void onResponse(xv3 xv3Var, kbt kbtVar) {
        String strString;
        byte b = this.b;
        e72 e72Var = this.c;
        switch (b) {
            case 0:
                try {
                    kbtVar.toString();
                    if (kbtVar.b()) {
                        e72Var.a(xm8.h(kbtVar));
                        return;
                    }
                    throw new FetchException(kbtVar.e, "fetch error response: " + kbtVar);
                } catch (Exception e) {
                    e72Var.b(e);
                    return;
                }
            default:
                try {
                    kbtVar.toString();
                    boolean zB = kbtVar.b();
                    int i = kbtVar.e;
                    if (!zB) {
                        cb60.x("Non-successful response: " + i);
                        e72Var.b(new IOException("Non-successful response: " + i));
                        return;
                    }
                    pbt pbtVar = kbtVar.h;
                    if (pbtVar == null || (strString = pbtVar.string()) == null) {
                        strString = "";
                    }
                    try {
                        t9h t9hVar = wva.a;
                        xzo xzoVar = t9hVar.b;
                        mgh mghVar = KTypeProjection.c;
                        fgh fghVarB = tos.b(sva.class);
                        mghVar.getClass();
                        Iterable iterable = (Iterable) t9hVar.b(jq6.i0(xzoVar, tos.c(List.class, mgh.a(fghVarB))), strString);
                        int iA = rjk.a(jz4.q(10, iterable));
                        if (iA < 16) {
                            iA = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                        for (Object obj : iterable) {
                            linkedHashMap.put(((sva) obj).a, obj);
                        }
                        e72Var.a(linkedHashMap);
                        return;
                    } catch (SerializationException e2) {
                        cb60.x("Error decoding JSON: " + e2.getMessage());
                        e72Var.b(e2);
                        return;
                    }
                } catch (IOException e3) {
                    e72Var.b(e3);
                    return;
                }
        }
    }

    public um8(xm8 xm8Var, e72 e72Var) {
        this.c = e72Var;
    }
}
