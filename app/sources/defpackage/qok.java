package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qok {
    public final int a;
    public final List b;
    public final long c;
    public final Object d;
    public final ja3 e;
    public final huh f;
    public final boolean g;
    public final int h;
    public final int[] i;
    public int j;
    public int k;

    public qok(int i, int i2, List list, long j, Object obj, lbo lboVar, ja3 ja3Var, huh huhVar) {
        this.a = i;
        this.b = list;
        this.c = j;
        this.d = obj;
        this.e = ja3Var;
        this.f = huhVar;
        this.g = lboVar == lbo.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            jdq jdqVar = (jdq) list.get(i3);
            iMax = Math.max(iMax, !this.g ? jdqVar.c : jdqVar.b);
        }
        this.h = iMax;
        this.i = new int[this.b.size() * 2];
        this.k = Level.ALL_INT;
    }

    public final void a(int i) {
        this.j += i;
        int[] iArr = this.i;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean z = this.g;
            if ((z && i2 % 2 == 1) || (!z && i2 % 2 == 0)) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final void b(int i, int i2, int i3) {
        int i4;
        this.j = i;
        boolean z = this.g;
        this.k = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            jdq jdqVar = (jdq) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.i;
            if (z) {
                iArr[i6] = Math.round((1.0f + (this.f != huh.Ltr ? 0.0f * (-1.0f) : 0.0f)) * ((i2 - jdqVar.b) / 2.0f));
                iArr[i6 + 1] = i;
                i4 = jdqVar.c;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                ja3 ja3Var = this.e;
                if (ja3Var == null) {
                    throw d6e.x("null verticalAlignment");
                }
                iArr[i7] = ja3Var.a(jdqVar.c, i3);
                i4 = jdqVar.b;
            }
            i += i4;
        }
    }
}
