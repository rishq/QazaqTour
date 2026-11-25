package defpackage;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vr8 extends bs8 implements Comparable {
    public final int f;
    public final int g;

    public vr8(int i, gbz gbzVar, int i2, yr8 yr8Var, int i3) {
        int i4;
        super(i, gbzVar, i2);
        this.f = f63.n(i3, yr8Var.C) ? 1 : 0;
        a aVar = this.e;
        int i5 = aVar.w;
        int i6 = -1;
        if (i5 != -1 && (i4 = aVar.x) != -1) {
            i6 = i5 * i4;
        }
        this.g = i6;
    }

    @Override // defpackage.bs8
    public final int a() {
        return this.f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.g, ((vr8) obj).g);
    }
}
