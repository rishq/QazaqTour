package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ard {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile yvw b = new yvw(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.c(115, new brd(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.c(130, new brd(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.c(150, new brd(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.c(180, new brd(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.c(200, new brd(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            Unit unit = Unit.a;
        }
        if ((b.b(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        img.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static zqd a(float f) {
        float fB;
        zqd brdVar;
        float[] fArr = a;
        if (f < 1.03f) {
            return null;
        }
        yvw yvwVar = b;
        int i = (int) (f * 100.0f);
        yvwVar.getClass();
        zqd zqdVar = (zqd) ut3.h0(yvwVar, i);
        if (zqdVar != null) {
            return zqdVar;
        }
        yvw yvwVar2 = b;
        if (yvwVar2.b) {
            ut3.q0(yvwVar2);
        }
        int iM = ln1.m(yvwVar2.e, i, yvwVar2.c);
        if (iM >= 0) {
            return (zqd) b.e(iM);
        }
        int i2 = -(iM + 1);
        int i3 = i2 - 1;
        if (i2 >= b.d()) {
            brd brdVar2 = new brd(new float[]{1.0f}, new float[]{f});
            b(f, brdVar2);
            return brdVar2;
        }
        if (i3 < 0) {
            brdVar = new brd(fArr, fArr);
            fB = 1.0f;
        } else {
            fB = b.b(i3) / 100.0f;
            brdVar = (zqd) b.e(i3);
        }
        float fV = b3j.v(0.0f, 1.0f, fB, b.b(i2) / 100.0f, f);
        zqd zqdVar2 = (zqd) b.e(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            fArr2[i4] = b3j.D(brdVar.b(f2), zqdVar2.b(f2), fV);
        }
        brd brdVar3 = new brd(fArr, fArr2);
        b(f, brdVar3);
        return brdVar3;
    }

    public static void b(float f, brd brdVar) {
        synchronized (c) {
            yvw yvwVarClone = b.clone();
            yvwVarClone.c((int) (f * 100.0f), brdVar);
            b = yvwVarClone;
            Unit unit = Unit.a;
        }
    }
}
