package io.ktor.utils.io.core.internal;

import defpackage.lr6;
import defpackage.rr4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0081\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "", "name", "", "toIntOrFail", "(JLjava/lang/String;)I", "value", "", "failLongToIntConversion", "(JLjava/lang/String;)Ljava/lang/Void;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NumbersKt {
    public static final Void failLongToIntConversion(long j, String str) {
        str.getClass();
        StringBuilder sbS = rr4.s(j, "Long value ", " of ", str);
        sbS.append(" doesn't fit into 32-bit integer");
        throw new IllegalArgumentException(sbS.toString());
    }

    public static final int toIntOrFail(long j, String str) {
        str.getClass();
        if (j < 2147483647L) {
            return (int) j;
        }
        failLongToIntConversion(j, str);
        lr6.f();
        return 0;
    }
}
