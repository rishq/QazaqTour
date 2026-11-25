package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z3f {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final zb30 e;

    public z3f(ArrayList arrayList, zb30 zb30Var) {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        zb30Var.getClass();
        Iterator it = arrayList.iterator();
        Float fValueOf4 = null;
        if (it.hasNext()) {
            float fB = ((x3f) it.next()).b();
            while (it.hasNext()) {
                fB = Math.min(fB, ((x3f) it.next()).b());
            }
            fValueOf = Float.valueOf(fB);
        } else {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            float fB2 = ((x3f) it2.next()).b();
            while (it2.hasNext()) {
                fB2 = Math.max(fB2, ((x3f) it2.next()).b());
            }
            fValueOf2 = Float.valueOf(fB2);
        } else {
            fValueOf2 = null;
        }
        float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            float fC = ((x3f) it3.next()).c();
            while (it3.hasNext()) {
                fC = Math.min(fC, ((x3f) it3.next()).c());
            }
            fValueOf3 = Float.valueOf(fC);
        } else {
            fValueOf3 = null;
        }
        float fFloatValue3 = fValueOf3 != null ? fValueOf3.floatValue() : 0.0f;
        Iterator it4 = arrayList.iterator();
        if (it4.hasNext()) {
            float fC2 = ((x3f) it4.next()).c();
            while (it4.hasNext()) {
                fC2 = Math.max(fC2, ((x3f) it4.next()).c());
            }
            fValueOf4 = Float.valueOf(fC2);
        }
        float fFloatValue4 = fValueOf4 != null ? fValueOf4.floatValue() : 0.0f;
        this.a = fFloatValue;
        this.b = fFloatValue2;
        this.c = fFloatValue3;
        this.d = fFloatValue4;
        this.e = zb30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3f)) {
            return false;
        }
        z3f z3fVar = (z3f) obj;
        return Float.compare(this.a, z3fVar.a) == 0 && Float.compare(this.b, z3fVar.b) == 0 && Float.compare(this.c, z3fVar.c) == 0 && Float.compare(this.d, z3fVar.d) == 0 && Intrinsics.f(this.e, z3fVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + h18.b(h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sbU = rr4.u("GraphRange(xMin=", this.a, ", xMax=", this.b, ", yMinValue=");
        sbU.append(this.c);
        sbU.append(", yMaxValue=");
        sbU.append(this.d);
        sbU.append(", yRange=");
        sbU.append(this.e);
        sbU.append(")");
        return sbU.toString();
    }
}
