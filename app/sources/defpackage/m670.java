package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m670 {
    public int a;
    public int b;
    public int c = 0;
    public d670[] d = new d670[100];

    public final synchronized void a(int i) {
        int i2 = this.a;
        this.a = i;
        if (i < i2) {
            b();
        }
    }

    public final synchronized void b() {
        int i = this.a;
        int i2 = vi50.a;
        int iMax = Math.max(0, ((i + 65535) / AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) - this.b);
        int i3 = this.c;
        if (iMax >= i3) {
            return;
        }
        Arrays.fill(this.d, iMax, i3, (Object) null);
        this.c = iMax;
    }
}
