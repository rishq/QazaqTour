package io.ktor.utils.io.core;

import defpackage.em3;
import defpackage.v39;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lem3;", "other", "", "maxSize", "writeBufferAppend", "(Lem3;Lem3;I)I", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BufferAppendKt {
    @v39
    public static final int writeBufferAppend(em3 em3Var, em3 em3Var2, int i) {
        em3Var.getClass();
        em3Var2.getClass();
        long jMin = Math.min(em3Var2.d, i);
        em3Var.write(em3Var2, jMin);
        return (int) jMin;
    }
}
