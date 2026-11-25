package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f3g extends d3g {
    public final n5g e;
    public long f;
    public boolean g;
    public final /* synthetic */ i3g h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3g(i3g i3gVar, n5g n5gVar) {
        super(i3gVar);
        n5gVar.getClass();
        this.h = i3gVar;
        this.e = n5gVar;
        this.f = -1L;
        this.g = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zU;
        if (this.c) {
            return;
        }
        if (this.g) {
            byte[] bArr = ua20.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zU = ua20.u(this, 100);
            } catch (IOException unused) {
                zU = false;
            }
            if (!zU) {
                this.h.b.k();
                a();
            }
        }
        this.c = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r11.g == false) goto L31;
     */
    @Override // defpackage.d3g, defpackage.tsw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long read(defpackage.fm3 r12, long r13) throws java.net.ProtocolException {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f3g.read(fm3, long):long");
    }
}
