package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n9h {
    public final e0a a;
    public boolean b;

    public n9h(emv emvVar) {
        emvVar.getClass();
        this.a = new e0a(emvVar, new m9h(2, this, n9h.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0, (byte) 0));
    }

    public final void a(int i) {
        e0a e0aVar = this.a;
        if (i < 64) {
            e0aVar.b = (1 << i) | e0aVar.b;
        } else {
            int i2 = (i >>> 6) - 1;
            long[] jArr = (long[]) e0aVar.e;
            jArr[i2] = (1 << (i & 63)) | jArr[i2];
        }
    }

    public final int b() {
        int iNumberOfTrailingZeros;
        e0a e0aVar = this.a;
        m9h m9hVar = (m9h) e0aVar.d;
        emv emvVar = (emv) e0aVar.c;
        int iE = emvVar.e();
        do {
            long j = e0aVar.b;
            if (j == -1) {
                if (iE <= 64) {
                    return -1;
                }
                long[] jArr = (long[]) e0aVar.e;
                int length = jArr.length;
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    int i3 = i2 * 64;
                    long j2 = jArr[i];
                    while (j2 != -1) {
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                        j2 |= 1 << iNumberOfTrailingZeros2;
                        int i4 = iNumberOfTrailingZeros2 + i3;
                        if (((Boolean) m9hVar.invoke(emvVar, Integer.valueOf(i4))).booleanValue()) {
                            jArr[i] = j2;
                            return i4;
                        }
                    }
                    jArr[i] = j2;
                    i = i2;
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
            e0aVar.b |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) m9hVar.invoke(emvVar, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
