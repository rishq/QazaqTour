package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t8q {
    public static final s8q a(x9q x9qVar) {
        r8q r8qVar;
        x9qVar.getClass();
        Long id = x9qVar.getId();
        if (id == null) {
            k530.f("id is a required field");
            return null;
        }
        long jLongValue = id.longValue();
        x9q.a metadata = x9qVar.getMetadata();
        String created = metadata != null ? metadata.getCreated() : null;
        x9q.b user = x9qVar.getUser();
        if (user != null) {
            Long id2 = user.getId();
            if (id2 == null) {
                k530.f("id is a required field");
                return null;
            }
            r8qVar = new r8q(id2.longValue(), user.getFirstName(), user.getLastName());
        } else {
            r8qVar = null;
        }
        return new s8q(jLongValue, created, r8qVar, x9qVar.getThumbHash());
    }
}
