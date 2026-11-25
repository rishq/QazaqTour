package defpackage;

import com.qazaqtour.model.rpc.Error;
import com.qazaqtour.model.rpc.ErrorCollection;
import com.qazaqtour.model.rpc.response.BaseResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gzx {
    public final yct a;

    public gzx(yct yctVar) {
        yctVar.getClass();
        this.a = yctVar;
    }

    public static List b(ErrorCollection errorCollection) {
        List<Error> errors;
        if (errorCollection == null || (errors = errorCollection.getErrors()) == null) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = errors.iterator();
        while (it.hasNext()) {
            String code = ((Error) it.next()).getCode();
            if (code != null) {
                arrayList.add(code);
            }
        }
        return arrayList;
    }

    public static boolean c(lbt lbtVar) {
        kbt kbtVar = lbtVar.a;
        if (kbtVar.b()) {
            return false;
        }
        int i = kbtVar.e;
        return i == 404 || i == 403;
    }

    public static void d(String str, String str2, BaseResponse baseResponse) {
        List<Error> errors;
        ErrorCollection errors2 = baseResponse.getErrors();
        String strB = d6e.B(str2, "\n", (errors2 == null || (errors = errors2.getErrors()) == null) ? null : CollectionsKt.b0(errors, null, null, null, new ais((byte) 21), 31));
        if (str == null) {
            str = "ResponseLogger";
        }
        y.c(str, strB, true);
    }

    public final qgn a(Throwable th, Class cls) {
        th.getClass();
        return cn3.E(th, this.a, cls);
    }
}
