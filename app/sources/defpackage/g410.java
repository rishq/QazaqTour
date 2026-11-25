package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g410 implements fgh {
    public static final e410 f = new e410(null);
    public final peh b;
    public final List c;
    public final fgh d;
    public final int e;

    public g410(peh pehVar, List list, fgh fghVar, int i) {
        pehVar.getClass();
        list.getClass();
        this.b = pehVar;
        this.c = list;
        this.d = fghVar;
        this.e = i;
    }

    public final String d(boolean z) {
        String name;
        peh pehVar = this.b;
        ceh cehVar = pehVar instanceof ceh ? (ceh) pehVar : null;
        Class clsE = cehVar != null ? vbh.E(cehVar) : null;
        if (clsE == null) {
            name = pehVar.toString();
        } else if ((this.e & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsE.isArray()) {
            name = (z && clsE.isPrimitive()) ? vbh.F((ceh) pehVar).getName() : clsE.getName();
        } else if (clsE.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsE.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsE.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsE.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsE.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsE.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsE.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsE.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        List list = this.c;
        String strO = d6e.o(name, list.isEmpty() ? "" : CollectionsKt.b0(list, ", ", "<", ">", new gl00(this, (byte) 20), 24), f() ? CallerData.NA : "");
        fgh fghVar = this.d;
        if (fghVar instanceof g410) {
            String strD = ((g410) fghVar).d(true);
            if (!strD.equals(strO)) {
                if (strD.equals(strO.concat(CallerData.NA))) {
                    return strO.concat("!");
                }
                return "(" + strO + CallerDataConverter.DEFAULT_RANGE_DELIMITER + strD + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }
        return strO;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g410)) {
            return false;
        }
        g410 g410Var = (g410) obj;
        return Intrinsics.f(this.b, g410Var.b) && Intrinsics.f(this.c, g410Var.c) && Intrinsics.f(this.d, g410Var.d) && this.e == g410Var.e;
    }

    @Override // defpackage.fgh
    public final boolean f() {
        return (this.e & 1) != 0;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return y9a.b;
    }

    @Override // defpackage.fgh
    public final List getArguments() {
        return this.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + fbu.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final int n() {
        return this.e;
    }

    @Override // defpackage.fgh
    public final peh o() {
        return this.b;
    }

    public final fgh s() {
        return this.d;
    }

    public final String toString() {
        return d(false).concat(" (Kotlin reflection is not available)");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g410(peh pehVar, List list, boolean z) {
        this(pehVar, list, null, z ? 1 : 0);
        pehVar.getClass();
        list.getClass();
    }
}
