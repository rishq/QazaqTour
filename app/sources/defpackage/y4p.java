package defpackage;

import java.io.Serializable;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y4p {
    public static Serializable a(List list) {
        try {
            ect ectVar = gct.c;
            List<mfa.a.b> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (mfa.a.b bVar : list2) {
                mfa.a.b.EnumC0072b enumC0072b = bVar.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
                if (enumC0072b == null) {
                    throw new IllegalStateException("unknown alert type");
                }
                arrayList.add(e(enumC0072b, bVar));
            }
            return arrayList;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static v4p b(mfa.a.b.EnumC0072b enumC0072b) {
        int i = x4p.a[enumC0072b.ordinal()];
        if (i == 1) {
            return v4p.Caution;
        }
        if (i == 2) {
            return v4p.Info;
        }
        if (i == 3) {
            return v4p.Closure;
        }
        if (i == 4) {
            return v4p.Danger;
        }
        k530.a();
        return null;
    }

    public static o4p c(mfa.a.b.C0071a c0071a) {
        Instant instantNow;
        c0071a.getClass();
        String updatedAt = c0071a.getUpdatedAt();
        if (updatedAt == null || (instantNow = Instant.parse(updatedAt)) == null) {
            instantNow = Instant.now();
        }
        ZonedDateTime zonedDateTimeAtZone = instantNow.atZone(ZoneId.systemDefault());
        Integer id = c0071a.getId();
        long jIntValue = id != null ? id.intValue() : 0L;
        String str = c0071a.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
        if (str == null) {
            str = "";
        }
        String description = c0071a.getDescription();
        String str2 = description != null ? description : "";
        String str3 = zonedDateTimeAtZone.format(g5p.a);
        str3.getClass();
        String str4 = zonedDateTimeAtZone.format(g5p.b);
        str4.getClass();
        String lowerCase = str4.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new o4p(str, str2, str3, lowerCase, jIntValue);
    }

    public static q4p d(mfa.a.C0070a c0070a) {
        c0070a.getClass();
        String str = c0070a.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String();
        if (str == null) {
            str = "";
        }
        String href = c0070a.getHref();
        return new q4p(str, href != null ? href : "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v15, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    public static w4p e(mfa.a.b.EnumC0072b enumC0072b, mfa.a.b bVar) {
        String str;
        ?? arrayList;
        ?? arrayList2;
        ?? arrayList3;
        ?? arrayList4;
        int i = x4p.a[enumC0072b.ordinal()];
        if (i == 1) {
            String str2 = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            str = str2 != null ? str2 : "";
            v4p v4pVarB = b(enumC0072b);
            List alerts = bVar.getAlerts();
            if (alerts != null) {
                List list = alerts;
                arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(c((mfa.a.b.C0071a) it.next()));
                }
            } else {
                arrayList = y9a.b;
            }
            return new r4p(str, v4pVarB, arrayList);
        }
        if (i == 2) {
            String str3 = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            str = str3 != null ? str3 : "";
            v4p v4pVarB2 = b(enumC0072b);
            List alerts2 = bVar.getAlerts();
            if (alerts2 != null) {
                List list2 = alerts2;
                arrayList2 = new ArrayList(jz4.q(10, list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(c((mfa.a.b.C0071a) it2.next()));
                }
            } else {
                arrayList2 = y9a.b;
            }
            return new u4p(str, v4pVarB2, arrayList2);
        }
        if (i == 3) {
            String str4 = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            str = str4 != null ? str4 : "";
            v4p v4pVarB3 = b(enumC0072b);
            List alerts3 = bVar.getAlerts();
            if (alerts3 != null) {
                List list3 = alerts3;
                arrayList3 = new ArrayList(jz4.q(10, list3));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(c((mfa.a.b.C0071a) it3.next()));
                }
            } else {
                arrayList3 = y9a.b;
            }
            return new s4p(str, v4pVarB3, arrayList3);
        }
        if (i != 4) {
            k530.a();
            return null;
        }
        String str5 = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
        str = str5 != null ? str5 : "";
        v4p v4pVarB4 = b(enumC0072b);
        List alerts4 = bVar.getAlerts();
        if (alerts4 != null) {
            List list4 = alerts4;
            arrayList4 = new ArrayList(jz4.q(10, list4));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(c((mfa.a.b.C0071a) it4.next()));
            }
        } else {
            arrayList4 = y9a.b;
        }
        return new t4p(str, v4pVarB4, arrayList4);
    }
}
