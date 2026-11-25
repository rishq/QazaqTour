package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zh8 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public int m;

    public /* synthetic */ zh8(byte b) {
        this.a = b;
    }

    public synchronized void a() {
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                int i = this.b;
                int i2 = this.c;
                int i3 = this.d;
                int i4 = this.e;
                int i5 = this.f;
                int i6 = this.g;
                int i7 = this.h;
                int i8 = this.i;
                int i9 = this.j;
                int i10 = this.k;
                long j = this.l;
                int i11 = this.m;
                String str = va20.a;
                Locale locale = Locale.US;
                StringBuilder sbS = d6e.s(i, i2, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
                h18.o(i3, i4, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", sbS);
                h18.o(i5, i6, "\n skippedOutputBuffers=", "\n droppedBuffers=", sbS);
                h18.o(i7, i8, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", sbS);
                h18.o(i9, i10, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", sbS);
                sbS.append(j);
                sbS.append("\n videoFrameProcessingOffsetCount=");
                sbS.append(i11);
                sbS.append("\n}");
                return sbS.toString();
            default:
                int i12 = this.b;
                int i13 = this.c;
                int i14 = this.d;
                int i15 = this.e;
                int i16 = this.f;
                int i17 = this.g;
                int i18 = this.h;
                int i19 = this.i;
                int i20 = this.j;
                int i21 = this.k;
                long j2 = this.l;
                int i22 = this.m;
                int i23 = vi50.a;
                Locale locale2 = Locale.US;
                StringBuilder sbS2 = d6e.s(i12, i13, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
                h18.o(i14, i15, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", sbS2);
                h18.o(i16, i17, "\n skippedOutputBuffers=", "\n droppedBuffers=", sbS2);
                h18.o(i18, i19, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", sbS2);
                h18.o(i20, i21, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", sbS2);
                sbS2.append(j2);
                sbS2.append("\n videoFrameProcessingOffsetCount=");
                sbS2.append(i22);
                sbS2.append("\n}");
                return sbS2.toString();
        }
    }
}
