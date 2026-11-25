package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hzr {
    public final q1l a;
    public final String b;
    public final Object[] c;
    public final int d;

    public hzr(q1l q1lVar, String str, Object[] objArr) {
        this.a = q1lVar;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    public final mnr a() {
        int i = this.d;
        if ((i & 1) != 0) {
            return mnr.PROTO2;
        }
        return (i & 4) == 4 ? mnr.EDITIONS : mnr.PROTO3;
    }
}
