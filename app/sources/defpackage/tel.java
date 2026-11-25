package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tel {
    public final g7 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public tel(g7 g7Var, long j, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int iG;
        int i5;
        this.a = g7Var;
        this.b = i;
        if (b96.j(j) != 0 || b96.i(j) != 0) {
            hmg.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) g7Var.f;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= size) {
                i3 = 0;
                z = false;
                break;
            }
            k2p k2pVar = (k2p) arrayList2.get(i6);
            u71 u71Var = k2pVar.a;
            int iH = b96.h(j);
            if (b96.c(j)) {
                i4 = i6;
                iG = b96.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                i4 = i6;
                iG = b96.g(j);
            }
            i3 = 0;
            q71 q71Var = new q71(u71Var, this.b - i7, i2, e96.b(0, iH, 0, iG, 5));
            float fB = q71Var.b() + f;
            bny bnyVar = q71Var.d;
            int i8 = i7 + bnyVar.g;
            arrayList.add(new j2p(q71Var, k2pVar.b, k2pVar.c, i7, i8, f, fB));
            if (!bnyVar.d) {
                if (i8 == this.b) {
                    i5 = i4;
                    if (i5 != iz4.i((ArrayList) this.a.f)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = i8;
                f = fB;
            }
            z = true;
            i7 = i8;
            f = fB;
            break;
        }
        this.e = f;
        this.f = i7;
        this.c = z;
        this.h = arrayList;
        this.d = b96.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = i3; i9 < size2; i9++) {
            j2p j2pVar = (j2p) arrayList.get(i9);
            List list = j2pVar.a.f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                zis zisVar = (zis) list.get(i10);
                arrayList4.add(zisVar != null ? j2pVar.a(zisVar) : null);
            }
            oz4.w(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.a.c).size()) {
            int size4 = ((List) this.a.c).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = CollectionsKt.s0(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(long j, float[] fArr) {
        j(tny.f(j));
        k(tny.e(j));
        cls clsVar = new cls();
        clsVar.b = 0;
        vbh.z(this.h, j, new rg3(j, (Serializable) fArr, (Serializable) clsVar, (Serializable) new bls(), (byte) 6));
    }

    public final float b(int i) {
        l(i);
        ArrayList arrayList = this.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.x(i, arrayList));
        q71 q71Var = j2pVar.a;
        return q71Var.d.e(i - j2pVar.d) + j2pVar.f;
    }

    public final int c(int i, boolean z) {
        int iF;
        l(i);
        ArrayList arrayList = this.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.x(i, arrayList));
        q71 q71Var = j2pVar.a;
        int i2 = i - j2pVar.d;
        bny bnyVar = q71Var.d;
        if (z) {
            Layout layout = bnyVar.f;
            if (gny.i(layout, i2) && bnyVar.b == TextUtils.TruncateAt.END) {
                iF = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            } else {
                g7 g7VarC = bnyVar.c();
                Layout layout2 = (Layout) g7VarC.b;
                iF = g7VarC.m(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            }
        } else {
            iF = bnyVar.f(i2);
        }
        return iF + j2pVar.b;
    }

    public final int d(int i) {
        int iW;
        int length = ((vf1) this.a.b).c.length();
        ArrayList arrayList = this.h;
        if (i >= length) {
            iW = arrayList.size() - 1;
        } else {
            iW = i < 0 ? 0 : vbh.w(i, arrayList);
        }
        j2p j2pVar = (j2p) arrayList.get(iW);
        return j2pVar.a.d.f.getLineForOffset(j2pVar.d(i)) + j2pVar.d;
    }

    public final int e(float f) {
        ArrayList arrayList = this.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.y(arrayList, f));
        int i = j2pVar.c - j2pVar.b;
        int i2 = j2pVar.d;
        if (i == 0) {
            return i2;
        }
        q71 q71Var = j2pVar.a;
        float f2 = f - j2pVar.f;
        bny bnyVar = q71Var.d;
        return bnyVar.f.getLineForVertical(((int) f2) - bnyVar.h) + i2;
    }

    public final float f(int i) {
        l(i);
        ArrayList arrayList = this.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.x(i, arrayList));
        q71 q71Var = j2pVar.a;
        return q71Var.d.g(i - j2pVar.d) + j2pVar.f;
    }

    public final int g(long j) {
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.y(arrayList, fIntBitsToFloat));
        int i2 = j2pVar.c;
        int i3 = j2pVar.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        q71 q71Var = j2pVar.a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - j2pVar.f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        bny bnyVar = q71Var.d;
        int lineForVertical = bnyVar.f.getLineForVertical(((int) Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits))) - bnyVar.h);
        return bnyVar.f.getOffsetForHorizontal(lineForVertical, (bnyVar.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))) + i3;
    }

    public final long h(zis zisVar, int i, gww gwwVar) {
        long jB;
        long j;
        float f = zisVar.b;
        ArrayList arrayList = this.h;
        int iY = vbh.y(arrayList, f);
        float f2 = ((j2p) arrayList.get(iY)).g;
        float f3 = zisVar.d;
        if (f2 >= f3 || iY == arrayList.size() - 1) {
            j2p j2pVar = (j2p) arrayList.get(iY);
            return j2pVar.b(j2pVar.a.c(j2pVar.c(zisVar), i, gwwVar), true);
        }
        int iY2 = vbh.y(arrayList, f3);
        long jB2 = tny.b;
        while (true) {
            jB = tny.b;
            if (!tny.b(jB2, jB) || iY > iY2) {
                break;
            }
            j2p j2pVar2 = (j2p) arrayList.get(iY);
            jB2 = j2pVar2.b(j2pVar2.a.c(j2pVar2.c(zisVar), i, gwwVar), true);
            iY++;
        }
        if (tny.b(jB2, jB)) {
            return jB;
        }
        while (true) {
            j = tny.b;
            if (!tny.b(jB, j) || iY > iY2) {
                break;
            }
            j2p j2pVar3 = (j2p) arrayList.get(iY2);
            jB = j2pVar3.b(j2pVar3.a.c(j2pVar3.c(zisVar), i, gwwVar), true);
            iY2--;
        }
        return tny.b(jB, j) ? jB2 : uny.a((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void i(k74 k74Var, long j, fwv fwvVar, ujy ujyVar, vbh vbhVar) {
        k74Var.q();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j2p j2pVar = (j2p) arrayList.get(i);
            j2pVar.a.f(k74Var, j, fwvVar, ujyVar, vbhVar);
            k74Var.g(0.0f, j2pVar.a.b());
        }
        k74Var.i();
    }

    public final void j(int i) {
        vf1 vf1Var = (vf1) this.a.b;
        if (i < 0 || i >= vf1Var.c.length()) {
            StringBuilder sbO = fbu.o(i, "offset(", ") is out of bounds [0, ");
            sbO.append(vf1Var.c.length());
            sbO.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            hmg.a(sbO.toString());
        }
    }

    public final void k(int i) {
        vf1 vf1Var = (vf1) this.a.b;
        if (i < 0 || i > vf1Var.c.length()) {
            StringBuilder sbO = fbu.o(i, "offset(", ") is out of bounds [0, ");
            sbO.append(vf1Var.c.length());
            sbO.append(']');
            hmg.a(sbO.toString());
        }
    }

    public final void l(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        hmg.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
