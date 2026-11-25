package io.ktor.server.application.internal;

import defpackage.ceh;
import defpackage.e78;
import defpackage.fgh;
import defpackage.ieh;
import defpackage.jz4;
import defpackage.t310;
import defpackage.x9l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "Lceh;", "klass", "Lfgh;", "starProjectedTypeBridge", "(Lceh;)Lfgh;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TypeUtilsJvmKt {
    public static final <T> fgh starProjectedTypeBridge(ceh cehVar) {
        x9l x9lVarB0;
        cehVar.getClass();
        ieh iehVar = cehVar instanceof ieh ? (ieh) cehVar : null;
        if (iehVar == null || (x9lVarB0 = iehVar.b0()) == null) {
            return e78.v(cehVar, null, false, null, 15);
        }
        List parameters = x9lVarB0.f().getParameters();
        parameters.getClass();
        if (parameters.isEmpty()) {
            return e78.v(cehVar, null, false, null, 15);
        }
        List<t310> list = parameters;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (t310 t310Var : list) {
            KTypeProjection.c.getClass();
            arrayList.add(KTypeProjection.d);
        }
        return e78.v(cehVar, arrayList, false, null, 14);
    }
}
