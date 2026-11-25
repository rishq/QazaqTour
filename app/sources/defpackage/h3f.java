package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h3f extends jih {
    public final g3f i;

    public h3f(List list) {
        super(list);
        int iMax = 0;
        for (int i = 0; i < list.size(); i++) {
            g3f g3fVar = (g3f) ((iih) list.get(i)).b;
            if (g3fVar != null) {
                iMax = Math.max(iMax, g3fVar.b.length);
            }
        }
        this.i = new g3f(new float[iMax], new int[iMax]);
    }

    @Override // defpackage.t33
    public final Object g(iih iihVar, float f) {
        g3f g3fVar = (g3f) iihVar.b;
        g3f g3fVar2 = (g3f) iihVar.c;
        g3f g3fVar3 = this.i;
        int[] iArr = g3fVar3.b;
        float[] fArr = g3fVar3.a;
        boolean zEquals = g3fVar.equals(g3fVar2);
        int[] iArr2 = g3fVar.b;
        if (zEquals) {
            g3fVar3.a(g3fVar);
            return g3fVar3;
        }
        if (f <= 0.0f) {
            g3fVar3.a(g3fVar);
            return g3fVar3;
        }
        if (f >= 1.0f) {
            g3fVar3.a(g3fVar2);
            return g3fVar3;
        }
        int length = iArr2.length;
        int[] iArr3 = g3fVar2.b;
        if (length != iArr3.length) {
            StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb.append(iArr2.length);
            sb.append(" vs ");
            k530.l(d6e.q(sb, ")", iArr3.length));
            return null;
        }
        for (int i = 0; i < iArr2.length; i++) {
            fArr[i] = t4l.f(g3fVar.a[i], g3fVar2.a[i], f);
            iArr[i] = ln1.P(iArr2[i], f, iArr3[i]);
        }
        for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
            fArr[length2] = fArr[iArr2.length - 1];
            iArr[length2] = iArr[iArr2.length - 1];
        }
        return g3fVar3;
    }
}
