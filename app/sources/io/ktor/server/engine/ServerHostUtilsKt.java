package io.ktor.server.engine;

import ch.qos.logback.core.CoreConstants;
import defpackage.b4e;
import defpackage.d3j;
import defpackage.d6e;
import defpackage.dfh;
import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb4e;", "", "methodName", "(Lb4e;)Ljava/lang/String;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ServerHostUtilsKt {
    public static final String methodName(b4e b4eVar) {
        Method methodL;
        b4eVar.getClass();
        dfh dfhVar = b4eVar instanceof dfh ? (dfh) b4eVar : null;
        return (dfhVar == null || (methodL = d3j.L(dfhVar)) == null) ? b4eVar.getClass().getName().concat(".invoke") : d6e.e(CoreConstants.DOT, methodL.getDeclaringClass().getName(), methodL.getName());
    }
}
