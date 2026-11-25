package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cdg {
    public final int a;
    public final int b;

    public cdg(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final xcg a(List list, Function1 function1) {
        Object obj;
        list.getClass();
        Function1 hyfVar = function1 == null ? new hyf((byte) 17) : function1;
        int i = this.a;
        int i2 = this.b;
        float f = i / i2;
        hyfVar.invoke("aspectRatioRequired: " + f);
        hyfVar.invoke("width: " + i + ", height: " + i2);
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                leg legVar = (leg) next;
                String str = "";
                hyfVar.invoke("");
                float fC = i - legVar.c();
                float fB = i2 - legVar.b();
                float fSqrt = (float) Math.sqrt((fB * fB) + (fC * fC));
                int iAbs = Math.abs(i2 - legVar.b()) + 1;
                int iAbs2 = Math.abs(i - legVar.c()) + 1;
                float f2 = iAbs2 * iAbs;
                float fAbs = Math.abs(legVar.a() - f) + 1.0f;
                String str2 = ", heightPenalty: ";
                StringBuilder sbS = d6e.s(iAbs2, iAbs, "widthPenalty: ", ", heightPenalty: ", ", sizePenalty: ");
                sbS.append(f2);
                hyfVar.invoke(sbS.toString());
                float f3 = fAbs * f2;
                hyfVar.invoke("Size: " + legVar + ", distance: " + fSqrt + ", aspectRatioPenalty: " + f3);
                hyfVar.invoke("width: " + i + ", height: " + i2 + ", aspectRatioRequired: " + f);
                int iC = legVar.c();
                e610 e610Var = f610.c;
                String strValueOf = String.valueOf(((long) iC) & 4294967295L);
                int i3 = i;
                float f4 = f;
                String strValueOf2 = String.valueOf(((long) legVar.b()) & 4294967295L);
                float fA = legVar.a();
                StringBuilder sbW = rr4.w("width: ", strValueOf, ", height: ", strValueOf2, ", aspectRatio: ");
                sbW.append(fA);
                hyfVar.invoke(sbW.toString());
                float f5 = fSqrt + f3;
                String str3 = "penaltyTotal: ";
                hyfVar.invoke("penaltyTotal: " + f5);
                Object obj2 = next;
                while (true) {
                    Object next2 = it.next();
                    Object obj3 = obj2;
                    leg legVar2 = (leg) next2;
                    hyfVar.invoke(str);
                    String str4 = str;
                    float fC2 = i3 - legVar2.c();
                    float fB2 = i2 - legVar2.b();
                    float f6 = f5;
                    float fSqrt2 = (float) Math.sqrt((fB2 * fB2) + (fC2 * fC2));
                    int iAbs3 = Math.abs(i2 - legVar2.b()) + 1;
                    int iAbs4 = Math.abs(i3 - legVar2.c()) + 1;
                    String str5 = str3;
                    float f7 = iAbs4 * iAbs3;
                    float fAbs2 = Math.abs(legVar2.a() - f4) + 1.0f;
                    StringBuilder sbS2 = d6e.s(iAbs4, iAbs3, "widthPenalty: ", str2, ", sizePenalty: ");
                    sbS2.append(f7);
                    hyfVar.invoke(sbS2.toString());
                    float f8 = f7 * fAbs2;
                    hyfVar.invoke("Size: " + legVar2 + ", distance: " + fSqrt2 + ", aspectRatioPenalty: " + f8);
                    StringBuilder sb = new StringBuilder("width: ");
                    int i4 = i3;
                    sb.append(i4);
                    sb.append(", height: ");
                    sb.append(i2);
                    int i5 = i2;
                    sb.append(", aspectRatioRequired: ");
                    float f9 = f4;
                    sb.append(f9);
                    hyfVar.invoke(sb.toString());
                    String strValueOf3 = String.valueOf(((long) legVar2.c()) & 4294967295L);
                    String str6 = str2;
                    String strValueOf4 = String.valueOf(((long) legVar2.b()) & 4294967295L);
                    float fA2 = legVar2.a();
                    StringBuilder sbW2 = rr4.w("width: ", strValueOf3, ", height: ", strValueOf4, ", aspectRatio: ");
                    sbW2.append(fA2);
                    hyfVar.invoke(sbW2.toString());
                    float f10 = fSqrt2 + f8;
                    str3 = str5;
                    hyfVar.invoke(str3 + f10);
                    if (Float.compare(f6, f10) > 0) {
                        obj2 = next2;
                    } else {
                        f10 = f6;
                        obj2 = obj3;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    f4 = f9;
                    str2 = str6;
                    i2 = i5;
                    f5 = f10;
                    i3 = i4;
                    str = str4;
                }
                obj = obj2;
            } else {
                obj = next;
            }
        } else {
            obj = null;
        }
        leg legVar3 = (leg) obj;
        hyfVar.invoke("bestMatch: " + legVar3);
        if (legVar3 == null) {
            legVar3 = wdg.c;
        }
        return new xcg(legVar3);
    }
}
