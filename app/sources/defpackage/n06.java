package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n06 {
    public static final Object toDomain(m06 m06Var) {
        List<uz5> connections;
        m06Var.getClass();
        try {
            ect ectVar = gct.c;
            wq10 user = m06Var.getUser();
            if (user == null) {
                throw new IllegalStateException("user is a required field");
            }
            m06.a contacts = m06Var.getContacts();
            if (contacts == null || (connections = contacts.getConnections()) == null) {
                connections = y9a.b;
            }
            return new ha6(user, connections);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
