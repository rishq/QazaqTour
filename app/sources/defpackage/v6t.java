package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v6t {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final n5g b;
    public String c;
    public m5g d;
    public final m6t e = new m6t();
    public final lb1 f;
    public usk g;
    public final boolean h;
    public final tuc i;
    public final z930 j;
    public t6t k;

    public v6t(String str, n5g n5gVar, String str2, vkf vkfVar, usk uskVar, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = n5gVar;
        this.c = str2;
        this.g = uskVar;
        this.h = z;
        if (vkfVar != null) {
            this.f = vkfVar.l();
        } else {
            this.f = new lb1((byte) 4);
        }
        if (z2) {
            this.j = new z930((byte) 8);
        } else if (z3) {
            tuc tucVar = new tuc((byte) 18);
            this.i = tucVar;
            tucVar.R(zfl.f);
        }
    }

    public final void a(String str, String str2, boolean z) {
        z930 z930Var = this.j;
        if (!z) {
            z930Var.g(str, str2);
            return;
        }
        z930Var.getClass();
        str.getClass();
        ((ArrayList) z930Var.c).add(pk5.A(0, 0, 83, str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true));
        ((ArrayList) z930Var.d).add(pk5.A(0, 0, 83, str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true));
    }

    public final void b(String str, String str2, boolean z) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                Pattern pattern = usk.e;
                this.g = eo1.s(str2);
                return;
            } catch (IllegalArgumentException e) {
                bwm.q(rr4.l("Malformed content type: ", str2), e);
                return;
            }
        }
        lb1 lb1Var = this.f;
        if (z) {
            lb1Var.h(str, str2);
        } else {
            lb1Var.d(str, str2);
        }
    }

    public final void c(String str, String str2, boolean z) {
        m5g m5gVar;
        String str3 = this.c;
        if (str3 != null) {
            n5g n5gVar = this.b;
            n5gVar.getClass();
            try {
                m5gVar = new m5g();
                m5gVar.f(n5gVar, str3);
            } catch (IllegalArgumentException unused) {
                m5gVar = null;
            }
            this.d = m5gVar;
            if (m5gVar == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(n5gVar);
                ea20.m(sb, ", Relative: ", this.c);
                return;
            }
            this.c = null;
        }
        m5g m5gVar2 = this.d;
        if (!z) {
            m5gVar2.b(str, str2);
            return;
        }
        m5gVar2.getClass();
        str.getClass();
        ArrayList arrayList = (ArrayList) m5gVar2.i;
        if (arrayList == null) {
            arrayList = new ArrayList();
            m5gVar2.i = arrayList;
        }
        arrayList.add(pk5.A(0, 0, 211, str, " \"'<>#&=", true));
        ArrayList arrayList2 = (ArrayList) m5gVar2.i;
        arrayList2.getClass();
        arrayList2.add(str2 != null ? pk5.A(0, 0, 211, str2, " \"'<>#&=", true) : null);
    }
}
