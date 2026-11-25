package androidx.compose.foundation.lazy.layout;

import ch.qos.logback.core.CoreConstants;
import defpackage.a930;
import defpackage.cil;
import defpackage.fbu;
import defpackage.ign;
import defpackage.jmg;
import defpackage.pl1;
import defpackage.ugl;
import defpackage.wyg;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final ugl a;
    public final Object[] b;
    public final int c;

    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    public b(IntRange intRange, a aVar) {
        Object defaultLazyKey;
        pl1 pl1VarB = aVar.b();
        int i = intRange.b;
        if (i < 0) {
            jmg.c("negative nearestRange.first");
        }
        int iMin = Math.min(intRange.c, pl1VarB.b - 1);
        if (iMin < i) {
            ugl uglVar = ign.a;
            uglVar.getClass();
            this.a = uglVar;
            this.b = new Object[0];
            this.c = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.b = new Object[i2];
        this.c = i;
        ugl uglVar2 = new ugl(i2);
        cil cilVar = (cil) pl1VarB.c;
        if (i < 0 || i >= pl1VarB.b) {
            StringBuilder sbO = fbu.o(i, "Index ", ", size ");
            sbO.append(pl1VarB.b);
            jmg.e(sbO.toString());
        }
        if (iMin < 0 || iMin >= pl1VarB.b) {
            StringBuilder sbO2 = fbu.o(iMin, "Index ", ", size ");
            sbO2.append(pl1VarB.b);
            jmg.e(sbO2.toString());
        }
        if (iMin < i) {
            jmg.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        int iN = a930.n(i, cilVar);
        int i3 = ((wyg) cilVar.b[iN]).a;
        while (i3 <= iMin) {
            wyg wygVar = (wyg) cilVar.b[iN];
            Function1 key = wygVar.c.getKey();
            int i4 = wygVar.a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (wygVar.b + i4) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        defaultLazyKey = key.invoke(Integer.valueOf(iMax - i4));
                        defaultLazyKey = defaultLazyKey == null ? new DefaultLazyKey(iMax) : defaultLazyKey;
                    }
                    uglVar2.g(iMax, defaultLazyKey);
                    this.b[iMax - this.c] = defaultLazyKey;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            Unit unit = Unit.a;
            i3 += wygVar.b;
            iN++;
        }
        this.a = uglVar2;
    }

    public final int a(Object obj) {
        ugl uglVar = this.a;
        int iD = uglVar.d(obj);
        if (iD >= 0) {
            return uglVar.c[iD];
        }
        return -1;
    }

    public final Object b(int i) {
        int i2 = i - this.c;
        if (i2 < 0) {
            return null;
        }
        Object[] objArr = this.b;
        if (i2 < objArr.length) {
            return objArr[i2];
        }
        return null;
    }
}
