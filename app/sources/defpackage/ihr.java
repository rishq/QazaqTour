package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ihr implements jhr {
    public final vok b;
    public final v4e c;
    public final v4e d;

    public ihr(vok vokVar) {
        v4e v4eVar;
        v4e v4eVar2;
        this.b = vokVar;
        int[] iArr = dhr.a;
        int i = iArr[vokVar.ordinal()];
        if (i == 1) {
            v4eVar = ghr.b;
        } else {
            if (i != 2) {
                k530.a();
                throw null;
            }
            v4eVar = hhr.b;
        }
        this.c = v4eVar;
        int i2 = iArr[vokVar.ordinal()];
        if (i2 == 1) {
            v4eVar2 = ehr.b;
        } else {
            if (i2 != 2) {
                k530.a();
                throw null;
            }
            v4eVar2 = fhr.b;
        }
        this.d = v4eVar2;
    }

    @Override // defpackage.jhr
    public final float c(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((n720) it.next()).f.d;
        }
        return (float) ((lb10) ((Function1) this.c).invoke(new n3l(d))).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ihr) && this.b == ((ihr) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Elevation(measurementSystem=" + this.b + ")";
    }

    @Override // defpackage.jhr
    public final cpy u(float f) {
        return e8x.e(((lb10) ((Function1) this.d).invoke(Double.valueOf(f))).f(), this.b);
    }
}
