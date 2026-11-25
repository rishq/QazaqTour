package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i4m {
    public final uhl a = b.d(Boolean.FALSE, vlf.t);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!i4m.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return ((Boolean) ((nqw) this.a).getValue()).booleanValue() == ((Boolean) ((nqw) ((i4m) obj).a).getValue()).booleanValue();
    }

    public final int hashCode() {
        return Boolean.hashCode(((Boolean) ((nqw) this.a).getValue()).booleanValue());
    }
}
