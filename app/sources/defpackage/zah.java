package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zah {
    public final z5t a;
    public final z5t b;
    public final Map c;
    public final boolean d;

    public zah(z5t z5tVar, z5t z5tVar2) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.a = z5tVar;
        this.b = z5tVar2;
        this.c = aaaVar;
        myh.b(new a6h(this, (byte) 4));
        z5t z5tVar3 = z5t.IGNORE;
        this.d = z5tVar == z5tVar3 && z5tVar2 == z5tVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zah)) {
            return false;
        }
        zah zahVar = (zah) obj;
        return this.a == zahVar.a && this.b == zahVar.b && this.c.equals(zahVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        z5t z5tVar = this.b;
        return this.c.hashCode() + ((iHashCode + (z5tVar == null ? 0 : z5tVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Jsr305Settings(globalLevel=");
        sb.append(this.a);
        sb.append(", migrationLevel=");
        sb.append(this.b);
        sb.append(", userDefinedLevelForSpecificAnnotation=");
        return fbu.m(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
