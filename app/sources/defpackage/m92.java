package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m92 implements rsv {
    public final AtomicInteger b = new AtomicInteger(0);

    @Override // defpackage.rsv
    public final void a() {
        this.b.set(0);
    }

    public final i92 b(byte[] bArr) {
        return new i92(bArr, new ha(0, this, m92.class, "incrementAndCheckAttachmentLimit", "incrementAndCheckAttachmentLimit()Z", 0, (byte) 28));
    }

    public final j92 c(String str, String str2) {
        return new j92(str, str2, new ha(0, this, m92.class, "incrementAndCheckAttachmentLimit", "incrementAndCheckAttachmentLimit()Z", 0, (byte) 29));
    }
}
