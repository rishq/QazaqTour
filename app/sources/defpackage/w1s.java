package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w1s implements mvg {
    public final n1s a;
    public final ArrayList b;
    public final int c;
    public final oza d;
    public final n6t e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public w1s(n1s n1sVar, ArrayList arrayList, int i, oza ozaVar, n6t n6tVar, int i2, int i3, int i4) {
        n6tVar.getClass();
        this.a = n1sVar;
        this.b = arrayList;
        this.c = i;
        this.d = ozaVar;
        this.e = n6tVar;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static w1s a(w1s w1sVar, int i, oza ozaVar, n6t n6tVar, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = w1sVar.c;
        }
        int i6 = i;
        if ((i5 & 2) != 0) {
            ozaVar = w1sVar.d;
        }
        oza ozaVar2 = ozaVar;
        if ((i5 & 4) != 0) {
            n6tVar = w1sVar.e;
        }
        n6t n6tVar2 = n6tVar;
        if ((i5 & 8) != 0) {
            i2 = w1sVar.f;
        }
        int i7 = i2;
        if ((i5 & 16) != 0) {
            i3 = w1sVar.g;
        }
        int i8 = i3;
        int i9 = (i5 & 32) != 0 ? w1sVar.h : i4;
        n6tVar2.getClass();
        return new w1s(w1sVar.a, w1sVar.b, i6, ozaVar2, n6tVar2, i7, i8, i9);
    }

    public final kbt b(n6t n6tVar) {
        n6t n6tVar2;
        n6tVar.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            k530.f("Check failed.");
            return null;
        }
        this.i++;
        oza ozaVar = this.d;
        if (ozaVar != null) {
            qza qzaVar = ozaVar.c;
            n6tVar2 = n6tVar;
            n5g n5gVar = n6tVar2.a;
            qzaVar.getClass();
            n5gVar.getClass();
            n5g n5gVar2 = qzaVar.b.i;
            if (n5gVar.e != n5gVar2.e || !Intrinsics.f(n5gVar.d, n5gVar2.d)) {
                wg3.n("network interceptor ", arrayList.get(i - 1), " must retain the same host and port");
                return null;
            }
            if (this.i != 1) {
                wg3.n("network interceptor ", arrayList.get(i - 1), " must call proceed() exactly once");
                return null;
            }
        } else {
            n6tVar2 = n6tVar;
        }
        int i2 = i + 1;
        w1s w1sVarA = a(this, i2, null, n6tVar2, 0, 0, 0, 58);
        nvg nvgVar = (nvg) arrayList.get(i);
        kbt kbtVarIntercept = nvgVar.intercept(w1sVarA);
        if (kbtVarIntercept == null) {
            throw new NullPointerException("interceptor " + nvgVar + " returned null");
        }
        if (ozaVar != null && i2 < arrayList.size() && w1sVarA.i != 1) {
            wg3.n("network interceptor ", nvgVar, " must call proceed() exactly once");
            return null;
        }
        if (kbtVarIntercept.h != null) {
            return kbtVarIntercept;
        }
        wg3.n("interceptor ", nvgVar, " returned a response with no body");
        return null;
    }
}
