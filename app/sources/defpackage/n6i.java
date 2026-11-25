package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n6i {
    public static final nx10 toDomain(wq10 wq10Var) {
        wq10Var.getClass();
        long remoteId = wq10Var.getRemoteId();
        String firstName = wq10Var.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        String lastName = wq10Var.getLastName();
        if (lastName == null) {
            lastName = "";
        }
        boolean zIsPro = wq10Var.isPro();
        String slug = wq10Var.getSlug();
        String str = slug != null ? slug : "";
        y30 y30Var = z30.Companion;
        String uuid = wq10Var.getUuid();
        y30Var.getClass();
        return new nx10(remoteId, firstName, lastName, zIsPro, str, y30.a(uuid));
    }
}
