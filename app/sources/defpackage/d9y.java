package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d9y {
    public static Object a(zea.a.C0102a c0102a) {
        c0102a.getClass();
        try {
            ect ectVar = gct.c;
            zea.a.C0102a.C0103a user = c0102a.getUser();
            user.getClass();
            String relationshipToMap = c0102a.getRelationshipToMap();
            z8y.Companion.getClass();
            z8y z8yVarA = y8y.a(relationshipToMap);
            Integer id = user.getId();
            if (id == null) {
                throw new IllegalStateException("user id is required");
            }
            long jIntValue = id.intValue();
            Boolean isPro = user.getIsPro();
            if (isPro == null) {
                throw new IllegalStateException("isPro is a required field");
            }
            boolean zBooleanValue = isPro.booleanValue();
            String firstName = user.getFirstName();
            if (firstName == null) {
                throw new IllegalStateException("first name is a required field");
            }
            String lastName = user.getLastName();
            if (lastName == null) {
                throw new IllegalStateException("last name is a required field");
            }
            String slug = user.getSlug();
            if (slug == null) {
                throw new IllegalStateException("slug is a required field");
            }
            int i = c9y.a[z8yVarA.ordinal()];
            if (i == 1) {
                return null;
            }
            if (i == 2) {
                return new v8y(jIntValue, zBooleanValue, firstName, firstName + ServerSentEventKt.SPACE + lastName, slug);
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return new w8y(jIntValue, zBooleanValue, firstName, firstName + ServerSentEventKt.SPACE + lastName, slug);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    public static Object b(zea.a aVar) {
        ?? arrayList;
        aVar.getClass();
        try {
            ect ectVar = gct.c;
            List users = aVar.getUsers();
            if (users != null) {
                arrayList = new ArrayList();
                Iterator it = users.iterator();
                while (it.hasNext()) {
                    Object objA = a((zea.a.C0102a) it.next());
                    hzg.W(objA);
                    x8y x8yVar = (x8y) objA;
                    if (x8yVar != null) {
                        arrayList.add(x8yVar);
                    }
                }
            } else {
                arrayList = y9a.b;
            }
            ArrayList<x8y> arrayListO0 = CollectionsKt.O0((Collection) arrayList);
            Iterator it2 = arrayListO0.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                if (((x8y) it2.next()) instanceof v8y) {
                    break;
                }
                i++;
            }
            x8y x8yVar2 = (x8y) arrayListO0.remove(i);
            x8yVar2.getClass();
            v8y v8yVar = (v8y) x8yVar2;
            vei veiVarB = a.b();
            for (x8y x8yVar3 : arrayListO0) {
                x8yVar3.getClass();
                veiVarB.add((w8y) x8yVar3);
            }
            vei veiVarA = a.a(veiVarB);
            String viewerRelationshipToMap = aVar.getViewerRelationshipToMap();
            if (viewerRelationshipToMap != null) {
                z8y.Companion.getClass();
                z8y z8yVarA = y8y.a(viewerRelationshipToMap);
                if (z8yVarA != null) {
                    return new w7y(z8yVarA, v8yVar, veiVarA);
                }
            }
            throw new IllegalStateException("unknown viewer relationship type");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
