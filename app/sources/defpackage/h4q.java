package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h4q extends xp implements Function2 {
    public static final h4q b = new h4q(2, k4q.class, "toDomain", "toDomain(Lcom/alltrails/feature/pets/data/retrofit/UserPetsResponse;)Ljava/util/List;", 5);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        y3q y3qVar;
        List<wtc> list = ((d420) obj).a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (wtc wtcVar : list) {
            wtcVar.getClass();
            long j = wtcVar.a;
            String str = wtcVar.b;
            String str2 = wtcVar.c;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            cuc cucVar = wtcVar.d;
            if (cucVar != null) {
                Long l = cucVar.a;
                if (l == null) {
                    k530.f("Pet profile photo id is missing");
                    return null;
                }
                long jLongValue = l.longValue();
                String str4 = cucVar.e;
                if (str4 == null) {
                    k530.f("Pet profile photo hash is missing");
                    return null;
                }
                y3qVar = new y3q(jLongValue, str4);
            } else {
                y3qVar = null;
            }
            arrayList.add(new a4q(j, str, str3, y3qVar, null));
        }
        return arrayList;
    }
}
