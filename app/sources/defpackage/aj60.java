package defpackage;

import libcore.io.Memory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class aj60 extends dd10 {
    @Override // defpackage.dd10
    public final byte k(long j) {
        return Memory.peekByte((int) j);
    }

    @Override // defpackage.dd10
    public final void w(long j, byte[] bArr, long j2, long j3) {
        Memory.peekByteArray((int) j, bArr, (int) j2, (int) j3);
    }
}
