package defpackage;

import androidx.media3.common.DrmInitData;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class svf implements Comparable {
    public final String b;
    public final rvf c;
    public final long d;
    public final int e;
    public final long f;
    public final DrmInitData g;
    public final String h;
    public final String i;
    public final long j;
    public final long k;
    public final boolean l;

    public svf(String str, rvf rvfVar, long j, int i, long j2, DrmInitData drmInitData, String str2, String str3, long j3, long j4, boolean z) {
        this.b = str;
        this.c = rvfVar;
        this.d = j;
        this.e = i;
        this.f = j2;
        this.g = drmInitData;
        this.h = str2;
        this.i = str3;
        this.j = j3;
        this.k = j4;
        this.l = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long jLongValue = l.longValue();
        long j = this.f;
        if (j > jLongValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}
