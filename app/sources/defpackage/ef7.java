package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ef7 implements kf7 {
    public final cgc a;
    public final hzk b = new hzk(24.0f);

    public ef7(cgc cgcVar) {
        this.a = cgcVar;
    }

    @Override // defpackage.kf7
    public final jzk a() {
        return this.b;
    }

    @Override // defpackage.kf7
    public final tfg b() {
        return isg.G(new fd7(isg.G(dc7.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ef7) && this.a.equals(((ef7) obj).a);
    }

    @Override // defpackage.kf7
    public final cpy getDescription() {
        Locale locale = Locale.US;
        vie vieVar = this.a.c;
        Double[] dArr = (Double[]) iz4.j(Double.valueOf(vieVar.b), Double.valueOf(vieVar.c)).toArray(new Double[0]);
        Object[] objArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        return new apy(String.format(locale, "%.4f, %.4f", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)));
    }

    @Override // defpackage.kf7
    public final cpy getTitle() {
        String str = this.a.a;
        if (str != null) {
            return new apy(str);
        }
        return null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FeaturePinMenuViewState(featureData=" + this.a + ")";
    }
}
