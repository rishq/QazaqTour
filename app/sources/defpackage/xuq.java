package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xuq extends f5 {
    public final ceh a;
    public List b;
    public final xvh c;

    public xuq(ceh cehVar) {
        cehVar.getClass();
        this.a = cehVar;
        this.b = y9a.b;
        this.c = myh.a(f2i.PUBLICATION, new qyn(this, (byte) 26));
    }

    @Override // defpackage.f5
    public final ceh c() {
        return this.a;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return (emv) this.c.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
