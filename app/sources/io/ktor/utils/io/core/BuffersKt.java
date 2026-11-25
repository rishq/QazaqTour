package io.ktor.utils.io.core;

import defpackage.d8j;
import defpackage.em3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lem3;", "", "count", "", "readBytes", "(Lem3;I)[B", "", "isEmpty", "(Lem3;)Z", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BuffersKt {
    public static final boolean isEmpty(em3 em3Var) {
        em3Var.getClass();
        return em3Var.d == 0;
    }

    public static final byte[] readBytes(em3 em3Var, int i) {
        em3Var.getClass();
        return d8j.O(em3Var, i);
    }

    public static byte[] readBytes$default(em3 em3Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = (int) em3Var.d;
        }
        return readBytes(em3Var, i);
    }
}
