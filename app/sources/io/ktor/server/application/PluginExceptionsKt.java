package io.ktor.server.application;

import defpackage.tos;
import defpackage.u;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "expectedTypeName", "", "subject", "Lio/ktor/server/application/InvalidBodyException;", "noBinaryDataException", "(Ljava/lang/String;Ljava/lang/Object;)Lio/ktor/server/application/InvalidBodyException;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PluginExceptionsKt {
    /* JADX WARN: Code duplicated, block: B:6:0x0024  */
    public static final InvalidBodyException noBinaryDataException(String str, Object obj) {
        String strA;
        str.getClass();
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(str);
        sb.append(" type but ");
        if (obj != null) {
            strA = tos.a.b(obj.getClass()).A();
            if (strA == null) {
                strA = "null";
            }
        } else {
            strA = "null";
        }
        return new InvalidBodyException(u.p(sb, strA, " found"));
    }
}
