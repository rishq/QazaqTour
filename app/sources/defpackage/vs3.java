package defpackage;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vs3 {
    public static final String k;
    public static final String l;
    public final n5g a;
    public final vkf b;
    public final String c;
    public final aor d;
    public final int e;
    public final String f;
    public final vkf g;
    public final iif h;
    public final long i;
    public final long j;

    static {
        yeq yeqVar = yeq.a;
        yeq.a.getClass();
        k = "OkHttp-Sent-Millis";
        yeq.a.getClass();
        l = "OkHttp-Received-Millis";
    }

    public vs3(tsw tswVar) throws IOException {
        n5g n5gVarC;
        zvy zvyVarA;
        tswVar.getClass();
        try {
            j1s j1sVar = new j1s(tswVar);
            String strJ = j1sVar.J(Long.MAX_VALUE);
            try {
                m5g m5gVar = new m5g();
                m5gVar.f(null, strJ);
                n5gVarC = m5gVar.c();
            } catch (IllegalArgumentException unused) {
                n5gVarC = null;
            }
            if (n5gVarC == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(strJ));
                yeq yeqVar = yeq.a;
                yeq.a.getClass();
                yeq.i(5, "cache corruption", iOException);
                throw iOException;
            }
            this.a = n5gVarC;
            this.c = j1sVar.J(Long.MAX_VALUE);
            lb1 lb1Var = new lb1((byte) 4);
            int iM = e78.M(j1sVar);
            for (int i = 0; i < iM; i++) {
                lb1Var.e(j1sVar.J(Long.MAX_VALUE));
            }
            this.b = lb1Var.k();
            pl1 pl1VarH = szr.H(j1sVar.J(Long.MAX_VALUE));
            this.d = (aor) pl1VarH.c;
            this.e = pl1VarH.b;
            this.f = (String) pl1VarH.d;
            lb1 lb1Var2 = new lb1((byte) 4);
            int iM2 = e78.M(j1sVar);
            for (int i2 = 0; i2 < iM2; i2++) {
                lb1Var2.e(j1sVar.J(Long.MAX_VALUE));
            }
            String str = k;
            String strL = lb1Var2.l(str);
            String str2 = l;
            String strL2 = lb1Var2.l(str2);
            lb1Var2.o(str);
            lb1Var2.o(str2);
            this.i = strL != null ? Long.parseLong(strL) : 0L;
            this.j = strL2 != null ? Long.parseLong(strL2) : 0L;
            this.g = lb1Var2.k();
            if (Intrinsics.f(this.a.a, "https")) {
                String strJ2 = j1sVar.J(Long.MAX_VALUE);
                if (strJ2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + strJ2 + '\"');
                }
                zl4 zl4VarT = zl4.b.t(j1sVar.J(Long.MAX_VALUE));
                List listA = a(j1sVar);
                List listA2 = a(j1sVar);
                if (j1sVar.x0()) {
                    zvyVarA = zvy.SSL_3_0;
                } else {
                    yvy yvyVar = zvy.Companion;
                    String strJ3 = j1sVar.J(Long.MAX_VALUE);
                    yvyVar.getClass();
                    zvyVarA = yvy.a(strJ3);
                }
                zvyVarA.getClass();
                listA.getClass();
                listA2.getClass();
                this.h = new iif(zvyVarA, zl4VarT, ua20.x(listA2), new hif(ua20.x(listA), (byte) 0));
            } else {
                this.h = null;
            }
            Unit unit = Unit.a;
            tswVar.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(tswVar, th);
                throw th2;
            }
        }
    }

    public static List a(j1s j1sVar) throws IOException {
        int iM = e78.M(j1sVar);
        if (iM == -1) {
            return y9a.b;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(iM);
            for (int i = 0; i < iM; i++) {
                String strJ = j1sVar.J(Long.MAX_VALUE);
                fm3 fm3Var = new fm3();
                cs3 cs3Var = cs3.e;
                cs3 cs3VarO = hct.o(strJ);
                if (cs3VarO == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                fm3Var.G(cs3VarO);
                arrayList.add(certificateFactory.generateCertificate(new cm3(fm3Var, (byte) 0)));
            }
            return arrayList;
        } catch (CertificateException e) {
            k530.n(e.getMessage());
            return null;
        }
    }

    public static void b(i1s i1sVar, List list) throws IOException {
        try {
            i1sVar.h0(list.size());
            i1sVar.writeByte(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                cs3 cs3Var = cs3.e;
                encoded.getClass();
                i1sVar.L(hct.B(-1234567890, encoded).a());
                i1sVar.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            k530.n(e.getMessage());
        }
    }

    public final void c(oh9 oh9Var) {
        n5g n5gVar = this.a;
        iif iifVar = this.h;
        vkf vkfVar = this.g;
        vkf vkfVar2 = this.b;
        i1s i1sVar = new i1s(oh9Var.g(0));
        try {
            i1sVar.L(n5gVar.i);
            i1sVar.writeByte(10);
            i1sVar.L(this.c);
            i1sVar.writeByte(10);
            i1sVar.h0(vkfVar2.size());
            i1sVar.writeByte(10);
            int size = vkfVar2.size();
            for (int i = 0; i < size; i++) {
                i1sVar.L(vkfVar2.k(i));
                i1sVar.L(": ");
                i1sVar.L(vkfVar2.p(i));
                i1sVar.writeByte(10);
            }
            aor aorVar = this.d;
            int i2 = this.e;
            String str = this.f;
            aorVar.getClass();
            str.getClass();
            StringBuilder sb = new StringBuilder();
            if (aorVar == aor.HTTP_1_0) {
                sb.append("HTTP/1.0");
            } else {
                sb.append("HTTP/1.1");
            }
            sb.append(' ');
            sb.append(i2);
            sb.append(' ');
            sb.append(str);
            i1sVar.L(sb.toString());
            i1sVar.writeByte(10);
            i1sVar.h0(vkfVar.size() + 2);
            i1sVar.writeByte(10);
            int size2 = vkfVar.size();
            for (int i3 = 0; i3 < size2; i3++) {
                i1sVar.L(vkfVar.k(i3));
                i1sVar.L(": ");
                i1sVar.L(vkfVar.p(i3));
                i1sVar.writeByte(10);
            }
            i1sVar.L(k);
            i1sVar.L(": ");
            i1sVar.h0(this.i);
            i1sVar.writeByte(10);
            i1sVar.L(l);
            i1sVar.L(": ");
            i1sVar.h0(this.j);
            i1sVar.writeByte(10);
            if (Intrinsics.f(n5gVar.a, "https")) {
                i1sVar.writeByte(10);
                iifVar.getClass();
                i1sVar.L(iifVar.b.a);
                i1sVar.writeByte(10);
                b(i1sVar, iifVar.a());
                b(i1sVar, iifVar.c);
                i1sVar.L(iifVar.a.javaName());
                i1sVar.writeByte(10);
            }
            Unit unit = Unit.a;
            i1sVar.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(i1sVar, th);
                throw th2;
            }
        }
    }

    public vs3(kbt kbtVar) {
        vkf vkfVar;
        n6t n6tVar = kbtVar.b;
        this.a = n6tVar.a;
        kbt kbtVar2 = kbtVar.i;
        kbtVar2.getClass();
        vkf vkfVar2 = kbtVar2.b.c;
        vkf vkfVar3 = kbtVar.g;
        Set setZ = e78.Z(vkfVar3);
        if (setZ.isEmpty()) {
            vkfVar = ua20.b;
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size = vkfVar2.size();
            for (int i = 0; i < size; i++) {
                String strK = vkfVar2.k(i);
                if (setZ.contains(strK)) {
                    String strP = vkfVar2.p(i);
                    strK.getClass();
                    strP.getClass();
                    vbh.l(strK);
                    vbh.n(strP, strK);
                    arrayList.add(strK);
                    arrayList.add(StringsKt.r0(strP).toString());
                }
            }
            vkfVar = new vkf((String[]) arrayList.toArray(new String[0]));
        }
        this.b = vkfVar;
        this.c = n6tVar.b;
        this.d = kbtVar.c;
        this.e = kbtVar.e;
        this.f = kbtVar.d;
        this.g = vkfVar3;
        this.h = kbtVar.f;
        this.i = kbtVar.l;
        this.j = kbtVar.m;
    }
}
