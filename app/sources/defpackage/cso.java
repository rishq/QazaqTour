package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cso implements aso {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public cso(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            emg.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.aso
    public final float a() {
        return this.d;
    }

    @Override // defpackage.aso
    public final float b(huh huhVar) {
        return huhVar == huh.Ltr ? this.a : this.c;
    }

    @Override // defpackage.aso
    public final float c(huh huhVar) {
        return huhVar == huh.Ltr ? this.c : this.a;
    }

    @Override // defpackage.aso
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cso)) {
            return false;
        }
        cso csoVar = (cso) obj;
        return fp9.b(this.a, csoVar.a) && fp9.b(this.b, csoVar.b) && fp9.b(this.c, csoVar.c) && fp9.b(this.d, csoVar.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) fp9.c(this.a)) + ", top=" + ((Object) fp9.c(this.b)) + ", end=" + ((Object) fp9.c(this.c)) + ", bottom=" + ((Object) fp9.c(this.d)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
