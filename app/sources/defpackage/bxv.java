package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bxv extends t33 {
    public final vwv i;
    public final Path j;
    public Path k;
    public Path l;
    public ArrayList m;

    public bxv(List list) {
        super(list);
        this.i = new vwv();
        this.j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x017a  */
    @Override // defpackage.t33
    public final Object g(iih iihVar, float f) {
        vwv vwvVar;
        vwv vwvVar2;
        int i;
        int i2;
        vwv vwvVar3;
        vwv vwvVar4 = (vwv) iihVar.b;
        vwv vwvVar5 = (vwv) iihVar.c;
        vwv vwvVar6 = vwvVar5 == null ? vwvVar4 : vwvVar5;
        vwv vwvVar7 = this.i;
        ArrayList arrayList = vwvVar7.a;
        if (vwvVar7.b == null) {
            vwvVar7.b = new PointF();
        }
        boolean z = vwvVar4.c;
        ArrayList arrayList2 = vwvVar4.a;
        boolean z2 = true;
        vwvVar7.c = z || vwvVar6.c;
        int size = arrayList2.size();
        ArrayList arrayList3 = vwvVar6.a;
        if (size != arrayList3.size()) {
            ygj.b("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new vz6());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = vwvVar4.b;
        PointF pointF2 = vwvVar6.b;
        float f2 = t4l.f(pointF.x, pointF2.x, f);
        float f3 = t4l.f(pointF.y, pointF2.y, f);
        PointF pointF3 = vwvVar7.b;
        if (pointF3 == null) {
            pointF3 = new PointF();
            vwvVar7.b = pointF3;
        }
        pointF3.set(f2, f3);
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            vz6 vz6Var = (vz6) arrayList2.get(size4);
            vz6 vz6Var2 = (vz6) arrayList3.get(size4);
            PointF pointF4 = vz6Var.a;
            PointF pointF5 = vz6Var.b;
            PointF pointF6 = vz6Var.c;
            boolean z3 = z2;
            PointF pointF7 = vz6Var2.a;
            PointF pointF8 = vz6Var2.b;
            PointF pointF9 = vz6Var2.c;
            ((vz6) arrayList.get(size4)).a.set(t4l.f(pointF4.x, pointF7.x, f), t4l.f(pointF4.y, pointF7.y, f));
            ((vz6) arrayList.get(size4)).b.set(t4l.f(pointF5.x, pointF8.x, f), t4l.f(pointF5.y, pointF8.y, f));
            ((vz6) arrayList.get(size4)).c.set(t4l.f(pointF6.x, pointF9.x, f), t4l.f(pointF6.y, pointF9.y, f));
            size4--;
            z2 = z3;
            arrayList2 = arrayList2;
            vwvVar7 = vwvVar7;
            arrayList3 = arrayList3;
        }
        vwv vwvVar8 = vwvVar7;
        boolean z4 = z2;
        ArrayList arrayList4 = this.m;
        if (arrayList4 != null) {
            int size5 = arrayList4.size() - 1;
            vwvVar = vwvVar8;
            while (true) {
                ArrayList arrayList5 = vwvVar.a;
                if (size5 < 0) {
                    break;
                }
                twt twtVar = (twt) this.m.get(size5);
                twtVar.getClass();
                if (arrayList5.size() <= 2) {
                    i = size5;
                } else {
                    float fFloatValue = ((Float) twtVar.b.f()).floatValue();
                    if (fFloatValue == 0.0f) {
                        i = size5;
                    } else {
                        boolean z5 = vwvVar.c;
                        int size6 = arrayList5.size() - 1;
                        int i3 = 0;
                        while (size6 >= 0) {
                            vz6 vz6Var3 = (vz6) arrayList5.get(size6);
                            vz6 vz6Var4 = (vz6) arrayList5.get(twt.c(size6 - 1, arrayList5.size()));
                            PointF pointF10 = (size6 != 0 || z5) ? vz6Var4.c : vwvVar.b;
                            int i4 = size5;
                            i3 = (((size6 != 0 || z5) ? vz6Var4.b : pointF10).equals(pointF10) && vz6Var3.a.equals(pointF10) && !((vwvVar.c || (size6 != 0 && size6 != arrayList5.size() + (-1))) ? false : z4)) ? i3 + 2 : i3 + 1;
                            size6--;
                            size5 = i4;
                        }
                        i = size5;
                        vwv vwvVar9 = twtVar.c;
                        if (vwvVar9 == null || vwvVar9.a.size() != i3) {
                            ArrayList arrayList6 = new ArrayList(i3);
                            for (int i5 = 0; i5 < i3; i5++) {
                                arrayList6.add(new vz6());
                            }
                            i2 = 0;
                            twtVar.c = new vwv(new PointF(0.0f, 0.0f), false, arrayList6);
                        } else {
                            i2 = 0;
                        }
                        vwv vwvVar10 = twtVar.c;
                        vwvVar10.c = z5;
                        PointF pointF11 = vwvVar.b;
                        float f4 = pointF11.x;
                        float f5 = pointF11.y;
                        PointF pointF12 = vwvVar10.b;
                        if (pointF12 == null) {
                            pointF12 = new PointF();
                            vwvVar10.b = pointF12;
                        }
                        pointF12.set(f4, f5);
                        ArrayList arrayList7 = vwvVar10.a;
                        boolean z6 = vwvVar.c;
                        int i6 = i2;
                        int i7 = i6;
                        while (i6 < arrayList5.size()) {
                            vz6 vz6Var5 = (vz6) arrayList5.get(i6);
                            vz6 vz6Var6 = (vz6) arrayList5.get(twt.c(i6 - 1, arrayList5.size()));
                            vz6 vz6Var7 = (vz6) arrayList5.get(twt.c(i6 - 2, arrayList5.size()));
                            PointF pointF13 = (i6 != 0 || z6) ? vz6Var6.c : vwvVar.b;
                            PointF pointF14 = (i6 != 0 || z6) ? vz6Var6.b : pointF13;
                            float f6 = fFloatValue;
                            PointF pointF15 = vz6Var5.a;
                            PointF pointF16 = vz6Var7.c;
                            boolean z7 = z6;
                            PointF pointF17 = vz6Var5.c;
                            boolean z8 = (vwvVar.c || !(i6 == 0 || i6 == arrayList5.size() + (-1))) ? false : z4;
                            if (pointF14.equals(pointF13) && pointF15.equals(pointF13) && !z8) {
                                float f7 = pointF13.x;
                                float f8 = f7 - pointF16.x;
                                float f9 = pointF13.y;
                                float f10 = f9 - pointF16.y;
                                float f11 = pointF17.x - f7;
                                float f12 = pointF17.y - f9;
                                vwv vwvVar11 = vwvVar;
                                float fHypot = (float) Math.hypot(f8, f10);
                                float fHypot2 = (float) Math.hypot(f11, f12);
                                float fMin = Math.min(f6 / fHypot, 0.5f);
                                float fMin2 = Math.min(f6 / fHypot2, 0.5f);
                                float f13 = pointF13.x;
                                float fA = u.a(pointF16.x, f13, fMin, f13);
                                float f14 = pointF13.y;
                                float fA2 = u.a(pointF16.y, f14, fMin, f14);
                                float fA3 = u.a(pointF17.x, f13, fMin2, f13);
                                float fA4 = u.a(pointF17.y, f14, fMin2, f14);
                                float f15 = fA - ((fA - f13) * 0.5519f);
                                float f16 = fA2 - ((fA2 - f14) * 0.5519f);
                                float f17 = fA3 - ((fA3 - f13) * 0.5519f);
                                float f18 = fA4 - ((fA4 - f14) * 0.5519f);
                                vz6 vz6Var8 = (vz6) arrayList7.get(twt.c(i7 - 1, arrayList7.size()));
                                vz6 vz6Var9 = (vz6) arrayList7.get(i7);
                                vwvVar3 = vwvVar11;
                                vz6Var8.b.set(fA, fA2);
                                vz6Var8.c.set(fA, fA2);
                                if (i6 == 0) {
                                    PointF pointF18 = vwvVar10.b;
                                    if (pointF18 == null) {
                                        pointF18 = new PointF();
                                        vwvVar10.b = pointF18;
                                    }
                                    pointF18.set(fA, fA2);
                                }
                                vz6Var9.a.set(f15, f16);
                                vz6 vz6Var10 = (vz6) arrayList7.get(i7 + 1);
                                vz6Var9.b.set(f17, f18);
                                vz6Var9.c.set(fA3, fA4);
                                vz6Var10.a.set(fA3, fA4);
                                i7 += 2;
                            } else {
                                vwvVar3 = vwvVar;
                                vz6 vz6Var11 = (vz6) arrayList7.get(twt.c(i7 - 1, arrayList7.size()));
                                vz6 vz6Var12 = (vz6) arrayList7.get(i7);
                                PointF pointF19 = vz6Var6.b;
                                vz6Var11.b.set(pointF19.x, pointF19.y);
                                PointF pointF20 = vz6Var6.c;
                                vz6Var11.c.set(pointF20.x, pointF20.y);
                                PointF pointF21 = vz6Var5.a;
                                vz6Var12.a.set(pointF21.x, pointF21.y);
                                i7++;
                            }
                            i6++;
                            arrayList5 = arrayList5;
                            fFloatValue = f6;
                            z6 = z7;
                            vwvVar4 = vwvVar4;
                            vwvVar5 = vwvVar5;
                            vwvVar = vwvVar3;
                        }
                        vwvVar = vwvVar10;
                    }
                }
                size5 = i - 1;
                vwvVar4 = vwvVar4;
                vwvVar5 = vwvVar5;
            }
        } else {
            vwvVar = vwvVar8;
        }
        vwv vwvVar12 = vwvVar4;
        vwv vwvVar13 = vwvVar5;
        Path path = this.j;
        t4l.e(vwvVar, path);
        if (this.e == null) {
            return path;
        }
        if (this.k == null) {
            this.k = new Path();
            this.l = new Path();
        }
        t4l.e(vwvVar12, this.k);
        if (vwvVar13 != null) {
            vwvVar2 = vwvVar13;
            t4l.e(vwvVar2, this.l);
        } else {
            vwvVar2 = vwvVar13;
        }
        s39 s39Var = this.e;
        float f19 = iihVar.g;
        float fFloatValue2 = iihVar.h.floatValue();
        vwv vwvVar14 = vwvVar2;
        Path path2 = this.k;
        return (Path) s39Var.E(f19, fFloatValue2, path2, vwvVar14 == null ? path2 : this.l, f, e(), this.d);
    }

    @Override // defpackage.t33
    public final boolean l() {
        ArrayList arrayList = this.m;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }
}
