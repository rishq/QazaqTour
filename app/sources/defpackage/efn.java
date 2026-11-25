package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class efn extends kfn {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || efn.class != obj.getClass()) {
            return false;
        }
        efn efnVar = (efn) obj;
        if (Objects.equals(this.b, efnVar.b)) {
            return Objects.equals(this.c, efnVar.c);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.c) + ((Objects.hashCode(this.b) + 219) * 73);
    }
}
