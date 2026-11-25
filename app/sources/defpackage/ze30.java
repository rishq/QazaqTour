package defpackage;

import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ze30 implements egh {
    public static final ze30 a = new ze30();
    public static final i5r b = ut3.P("ZonedDateTime", e5r.C);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(xh8Var.B());
        zonedDateTime.getClass();
        return zonedDateTime;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
        zonedDateTime.getClass();
        String string = zonedDateTime.toString();
        string.getClass();
        taaVar.G(string);
    }
}
