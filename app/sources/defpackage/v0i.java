package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v0i implements npw {
    public final /* synthetic */ e1i a;

    public v0i(e1i e1iVar) {
        this.a = e1iVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    @Override // defpackage.npw
    public final float a(float f) {
        e1i e1iVar = this.a;
        List list = e1iVar.h().k;
        int size = list.size();
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            t0i t0iVar = (t0i) list.get(i);
            t0i t0iVar2 = t0iVar != null ? t0iVar : null;
            if (t0iVar2 == null || !t0iVar2.s) {
                int I = oy2.I(e1iVar.h());
                int i2 = -e1iVar.h().l;
                int i3 = e1iVar.h().p;
                int i4 = t0iVar.p;
                int i5 = t0iVar.o;
                int i6 = e1iVar.h().n;
                float f4 = i5 - ((((I - i2) - i3) / 2) - (i4 / 2));
                if (f4 <= 0.0f && f4 > f3) {
                    f3 = f4;
                }
                if (f4 >= 0.0f && f4 < f2) {
                    f2 = f4;
                }
            }
        }
        char c = Math.abs(f) >= ((s0i) ((nqw) e1iVar.f).getValue()).i.x0(400.0f) ? f > 0.0f ? (char) 1 : (char) 2 : (char) 0;
        if (c == 0) {
            if (Math.abs(f2) <= Math.abs(f3)) {
                f3 = f2;
            }
        } else if (c == 1) {
            f3 = f2;
        } else if (c != 2) {
            f3 = 0.0f;
        }
        if (f3 == Float.POSITIVE_INFINITY || f3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return f3;
    }

    @Override // defpackage.npw
    public final float b(float f, float f2) {
        float fAbs = Math.abs(f2);
        s0i s0iVarH = this.a.h();
        int i = 0;
        if (!s0iVarH.k.isEmpty()) {
            List list = s0iVarH.k;
            int size = list.size();
            int size2 = list.size();
            int i2 = 0;
            while (i < size2) {
                i2 += ((t0i) list.get(i)).p;
                i++;
            }
            i = i2 / size;
        }
        float f3 = fAbs - i;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        return Math.signum(f2) * f3;
    }
}
