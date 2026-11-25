package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g540 implements b140 {
    @Override // defpackage.b140
    public final Double c() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.b140
    public final String d() {
        return "undefined";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof g540;
    }

    @Override // defpackage.b140
    public final b140 f(String str, gi40 gi40Var, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    @Override // defpackage.b140
    public final Iterator h() {
        return null;
    }

    @Override // defpackage.b140
    public final b140 i() {
        return b140.p1;
    }

    @Override // defpackage.b140
    public final Boolean k() {
        return Boolean.FALSE;
    }
}
