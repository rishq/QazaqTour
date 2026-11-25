package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j140 extends kl60 {
    public int j;
    public Date k;
    public Date l;
    public long m;
    public long n;
    public double o;
    public float p;
    public ol60 q;
    public long r;

    @Override // defpackage.kl60
    public final void c(ByteBuffer byteBuffer) {
        int i = byteBuffer.get();
        if (i < 0) {
            i += 256;
        }
        this.j = i;
        byteBuffer.get();
        byteBuffer.get();
        byteBuffer.get();
        if (!this.c) {
            d();
        }
        if (this.j == 1) {
            this.k = ou50.a(scj.Y(byteBuffer));
            this.l = ou50.a(scj.Y(byteBuffer));
            this.m = scj.X(byteBuffer);
            this.n = scj.Y(byteBuffer);
        } else {
            this.k = ou50.a(scj.X(byteBuffer));
            this.l = ou50.a(scj.X(byteBuffer));
            this.m = scj.X(byteBuffer);
            this.n = scj.X(byteBuffer);
        }
        this.o = scj.W(byteBuffer);
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        this.p = ((short) ((bArr[1] & 255) | ((short) (65280 & (bArr[0] << 8))))) / 256.0f;
        byteBuffer.get();
        byteBuffer.get();
        scj.X(byteBuffer);
        scj.X(byteBuffer);
        this.q = new ol60(scj.W(byteBuffer), scj.W(byteBuffer), scj.W(byteBuffer), scj.W(byteBuffer), scj.V(byteBuffer), scj.V(byteBuffer), scj.V(byteBuffer), scj.W(byteBuffer), scj.W(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.r = scj.X(byteBuffer);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        sb.append(this.k);
        sb.append(";modificationTime=");
        sb.append(this.l);
        sb.append(";timescale=");
        sb.append(this.m);
        sb.append(";duration=");
        sb.append(this.n);
        sb.append(";rate=");
        sb.append(this.o);
        sb.append(";volume=");
        sb.append(this.p);
        sb.append(";matrix=");
        sb.append(this.q);
        sb.append(";nextTrackId=");
        return d6e.r(sb, "]", this.r);
    }
}
