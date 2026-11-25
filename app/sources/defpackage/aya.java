package defpackage;

import androidx.media3.common.a;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aya implements e2l {
    public static final a g;
    public static final a h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        nud nudVar = new nud();
        nudVar.o = b4l.n("application/id3");
        g = new a(nudVar);
        nud nudVar2 = new nud();
        nudVar2.o = b4l.n("application/x-scte35");
        h = new a(nudVar2);
    }

    public aya(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // defpackage.e2l
    public final a a() {
        switch (this.a) {
            case "urn:scte:scte35:2014:bin":
                return h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
    }

    @Override // defpackage.e2l
    public final byte[] c() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aya.class != obj.getClass()) {
            return false;
        }
        aya ayaVar = (aya) obj;
        return this.c == ayaVar.c && this.d == ayaVar.d && this.a.equals(ayaVar.a) && this.b.equals(ayaVar.b) && Arrays.equals(this.e, ayaVar.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int iA = fbu.a(fbu.a(527, 31, this.a), 31, this.b);
        long j = this.c;
        int i2 = (iA + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int iHashCode = Arrays.hashCode(this.e) + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        this.f = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }
}
