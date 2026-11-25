package defpackage;

import com.google.android.filament.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uz4 {
    public final View a;
    public final ArrayList b;

    public uz4(View view) {
        view.getClass();
        this.a = view;
        this.b = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x01df A[PHI: r2 r10
  0x01df: PHI (r2v14 float) = (r2v13 float), (r2v18 float) binds: [B:56:0x01db, B:51:0x01ca] A[DONT_GENERATE, DONT_INLINE]
  0x01df: PHI (r10v13 float) = (r10v12 float), (r10v16 float) binds: [B:56:0x01db, B:51:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x0203  */
    /* JADX WARN: Code duplicated, block: B:63:0x020f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0221  */
    /* JADX WARN: Code duplicated, block: B:69:0x022a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0232 A[PHI: r10
  0x0232: PHI (r10v14 float) = (r10v13 float), (r10v15 float) binds: [B:70:0x022f, B:65:0x021e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0257  */
    /* JADX WARN: Code duplicated, block: B:78:0x0262  */
    /* JADX WARN: Code duplicated, block: B:79:0x0264  */
    /* JADX WARN: Code duplicated, block: B:81:0x0267  */
    /* JADX WARN: Code duplicated, block: B:87:0x026a A[SYNTHETIC] */
    public final List a(tzr tzrVar) {
        Iterator it;
        xuf xufVar;
        rgy rgyVar;
        float fMin;
        float fMax;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float fMin2;
        float f9;
        float f10;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            sz4 sz4Var = (sz4) it2.next();
            xuf xufVar2 = new xuf();
            n640 n640Var = sz4Var.c;
            if (n640Var != null) {
                ad2 ad2Var = (ad2) n640Var.c;
                int i = sz4Var.f;
                int i2 = ad2Var.c;
                if ((i2 != i && i2 != 0) || sz4Var.e || sz4Var.d == null) {
                    n640 n640Var2 = sz4Var.d;
                    z340 z340Var = sz4Var.g;
                    if (n640Var2 == null) {
                        gfj.X(z340Var, "Parameter \"transformProvider\" was null.");
                        n640 n640Var3 = new n640((byte) 15);
                        n640Var.M(z340Var, n640Var3);
                        sz4Var.d = n640Var3;
                    } else {
                        n640Var.M(z340Var, n640Var2);
                    }
                    sz4Var.f = ((ad2) sz4Var.c.c).c;
                }
            }
            n640 n640Var4 = sz4Var.d;
            if (n640Var4 != null) {
                ubd ubdVar = tzrVar.a;
                hd20 hd20Var = new hd20(ubdVar.a, ubdVar.b, ubdVar.c);
                ubd ubdVar2 = tzrVar.b;
                ubdVar2.getClass();
                hd20 hd20Var2 = new hd20(ubdVar2.a, ubdVar2.b, ubdVar2.c);
                hd20 hd20Var3 = new hd20();
                hd20 hd20Var4 = new hd20();
                hd20Var4.a = 0.0f;
                hd20Var4.b = 0.0f;
                hd20Var4.c = -1.0f;
                hd20Var3.b(hd20Var);
                hd20 hd20Var5 = new hd20(hd20Var2);
                float f11 = (hd20Var2.c * hd20Var2.c) + (hd20Var2.b * hd20Var2.b) + (hd20Var2.a * hd20Var2.a);
                if (u2j.A(f11, 0.0f)) {
                    hd20Var5.a = 0.0f;
                    hd20Var5.b = 0.0f;
                    hd20Var5.c = 0.0f;
                } else if (f11 != 1.0f) {
                    hd20Var5.b(hd20Var2.a((float) (1.0d / Math.sqrt(f11))));
                }
                hd20Var4.b(hd20Var5);
                hd20 hd20Var6 = new hd20(hd20Var4);
                hd20 hd20Var7 = new hd20(hd20Var3);
                hd20 hd20VarA = new hd20((hd20) n640Var4.e).a(0.5f);
                float f12 = -hd20VarA.a;
                float f13 = -hd20VarA.b;
                float f14 = -hd20VarA.c;
                hd20 hd20Var8 = (hd20) n640Var4.d;
                gfj.X(hd20Var8, "Parameter \"lhs\" was null.");
                float f15 = hd20Var8.a - hd20Var7.a;
                float f16 = hd20Var8.b - hd20Var7.b;
                float f17 = hd20Var8.c - hd20Var7.c;
                float[] fArr = (float[]) ((n030) n640Var4.f).b;
                float f18 = fArr[0];
                float f19 = fArr[1];
                float f20 = fArr[2];
                float f21 = (f20 * f17) + (f19 * f16) + (f18 * f15);
                it = it2;
                float f22 = (hd20Var6.c * f20) + (hd20Var6.b * f19) + (hd20Var6.a * f18);
                if (u2j.A(f22, 0.0f)) {
                    fMin = Float.MAX_VALUE;
                    float f23 = -f21;
                    if (f12 + f23 <= 0.0f && f23 + hd20VarA.a >= 0.0f) {
                        fMax = Float.MIN_VALUE;
                        float f24 = fArr[4];
                        float f25 = fArr[5];
                        float f26 = fArr[6];
                        f = (f26 * f17) + (f25 * f16) + (f24 * f15);
                        f2 = (hd20Var6.c * f26) + (hd20Var6.b * f25) + (hd20Var6.a * f24);
                        if (u2j.A(f2, 0.0f)) {
                            f3 = -f;
                            if (f13 + f3 > 0.0f) {
                            }
                        } else {
                            f9 = (f13 + f) / f2;
                            f10 = (f + hd20VarA.b) / f2;
                            if (f9 <= f10) {
                                f9 = f10;
                                f10 = f9;
                            }
                            fMin = Math.min(f9, fMin);
                            fMax = Math.max(f10, fMax);
                            if (fMin < fMax) {
                                float f27 = fArr[8];
                                float f28 = fArr[9];
                                float f29 = fArr[10];
                                f4 = (f17 * f29) + (f28 * f16) + (f15 * f27);
                                f5 = (hd20Var6.c * f29) + (hd20Var6.b * f28) + (hd20Var6.a * f27);
                                if (u2j.A(f5, 0.0f)) {
                                    f6 = -f4;
                                    if (f6 + f14 > 0.0f) {
                                    }
                                } else {
                                    f7 = (f4 + f14) / f5;
                                    f8 = (f4 + hd20VarA.c) / f5;
                                    if (f7 <= f8) {
                                        f8 = f7;
                                        f7 = f8;
                                    }
                                    fMin2 = Math.min(f7, fMin);
                                    fMax = Math.max(f8, fMax);
                                    if (fMin2 >= fMax) {
                                        xufVar2.a = fMax;
                                        hd20 hd20VarA2 = hd20Var4.a(fMax);
                                        xufVar2.b.b(new hd20(hd20Var3.a + hd20VarA2.a, hd20Var3.b + hd20VarA2.b, hd20Var3.c + hd20VarA2.c));
                                    }
                                }
                            }
                        }
                    }
                    if (xufVar2 != null) {
                        rgyVar = sz4Var.a;
                        rgyVar.getClass();
                        xufVar2.c = rgyVar;
                        if (rgyVar.d) {
                            xufVar = xufVar2;
                        } else {
                            xufVar = null;
                        }
                    } else {
                        xufVar = null;
                    }
                    if (xufVar != null) {
                        arrayList.add(xufVar);
                    }
                    it2 = it;
                } else {
                    float f30 = (f12 + f21) / f22;
                    float f31 = (f21 + hd20VarA.a) / f22;
                    if (f30 <= f31) {
                        f30 = f31;
                        f31 = f30;
                    }
                    float fMin3 = Math.min(f30, Float.MAX_VALUE);
                    float fMax2 = Math.max(f31, Float.MIN_VALUE);
                    if (fMin3 >= fMax2) {
                        fMin = fMin3;
                        fMax = fMax2;
                        float f210 = fArr[4];
                        float f211 = fArr[5];
                        float f212 = fArr[6];
                        f = (f212 * f17) + (f211 * f16) + (f210 * f15);
                        f2 = (hd20Var6.c * f212) + (hd20Var6.b * f211) + (hd20Var6.a * f210);
                        if (u2j.A(f2, 0.0f)) {
                            f9 = (f13 + f) / f2;
                            f10 = (f + hd20VarA.b) / f2;
                            if (f9 <= f10) {
                                f9 = f10;
                                f10 = f9;
                            }
                            fMin = Math.min(f9, fMin);
                            fMax = Math.max(f10, fMax);
                            if (fMin < fMax) {
                                float f213 = fArr[8];
                                float f214 = fArr[9];
                                float f215 = fArr[10];
                                f4 = (f17 * f215) + (f214 * f16) + (f15 * f213);
                                f5 = (hd20Var6.c * f215) + (hd20Var6.b * f214) + (hd20Var6.a * f213);
                                if (u2j.A(f5, 0.0f)) {
                                    f7 = (f4 + f14) / f5;
                                    f8 = (f4 + hd20VarA.c) / f5;
                                    if (f7 <= f8) {
                                        f8 = f7;
                                        f7 = f8;
                                    }
                                    fMin2 = Math.min(f7, fMin);
                                    fMax = Math.max(f8, fMax);
                                    if (fMin2 >= fMax) {
                                        xufVar2.a = fMax;
                                        hd20 hd20VarA3 = hd20Var4.a(fMax);
                                        xufVar2.b.b(new hd20(hd20Var3.a + hd20VarA3.a, hd20Var3.b + hd20VarA3.b, hd20Var3.c + hd20VarA3.c));
                                    }
                                } else {
                                    f6 = -f4;
                                    if (f6 + f14 > 0.0f && f6 + hd20VarA.c >= 0.0f) {
                                        xufVar2.a = fMax;
                                        hd20 hd20VarA4 = hd20Var4.a(fMax);
                                        xufVar2.b.b(new hd20(hd20Var3.a + hd20VarA4.a, hd20Var3.b + hd20VarA4.b, hd20Var3.c + hd20VarA4.c));
                                    }
                                }
                            }
                        } else {
                            f3 = -f;
                            if (f13 + f3 > 0.0f && f3 + hd20VarA.b >= 0.0f) {
                                float f216 = fArr[8];
                                float f217 = fArr[9];
                                float f218 = fArr[10];
                                f4 = (f17 * f218) + (f217 * f16) + (f15 * f216);
                                f5 = (hd20Var6.c * f218) + (hd20Var6.b * f217) + (hd20Var6.a * f216);
                                if (u2j.A(f5, 0.0f)) {
                                    f7 = (f4 + f14) / f5;
                                    f8 = (f4 + hd20VarA.c) / f5;
                                    if (f7 <= f8) {
                                        f8 = f7;
                                        f7 = f8;
                                    }
                                    fMin2 = Math.min(f7, fMin);
                                    fMax = Math.max(f8, fMax);
                                    if (fMin2 >= fMax) {
                                        xufVar2.a = fMax;
                                        hd20 hd20VarA5 = hd20Var4.a(fMax);
                                        xufVar2.b.b(new hd20(hd20Var3.a + hd20VarA5.a, hd20Var3.b + hd20VarA5.b, hd20Var3.c + hd20VarA5.c));
                                    }
                                } else {
                                    f6 = -f4;
                                    if (f6 + f14 > 0.0f) {
                                    }
                                }
                            }
                        }
                    }
                    if (xufVar2 != null) {
                        rgyVar = sz4Var.a;
                        rgyVar.getClass();
                        xufVar2.c = rgyVar;
                        if (rgyVar.d) {
                            xufVar = xufVar2;
                        } else {
                            xufVar = null;
                        }
                    } else {
                        xufVar = null;
                    }
                    if (xufVar != null) {
                        arrayList.add(xufVar);
                    }
                    it2 = it;
                }
            } else {
                it = it2;
            }
            xufVar2 = null;
            if (xufVar2 != null) {
                rgyVar = sz4Var.a;
                rgyVar.getClass();
                xufVar2.c = rgyVar;
                if (rgyVar.d) {
                    xufVar = xufVar2;
                } else {
                    xufVar = null;
                }
            } else {
                xufVar = null;
            }
            if (xufVar != null) {
                arrayList.add(xufVar);
            }
            it2 = it;
        }
        return CollectionsKt.B0(arrayList, new tz4(new xx4((byte) 1), (byte) 0));
    }
}
