package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qci implements zqd {
    public final float a;

    public qci(float f) {
        this.a = f;
    }

    @Override // defpackage.zqd
    public final float a(float f) {
        return f / this.a;
    }

    @Override // defpackage.zqd
    public final float b(float f) {
        return f * this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qci) && Float.compare(this.a, ((qci) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return cy3.m(new StringBuilder("LinearFontScaleConverter(fontScale="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
