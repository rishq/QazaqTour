package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kr2 {
    public String a;
    public String b;
    public String c;

    public lr2 a() {
        String str;
        String str2;
        String str3 = this.a;
        if (str3 != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new lr2(str3, str, str2);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" arch");
        }
        if (this.b == null) {
            sb.append(" libraryName");
        }
        if (this.c == null) {
            sb.append(" buildId");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }

    public void b(String str) {
        if (str != null) {
            this.a = str;
        } else {
            k530.j("Null arch");
        }
    }

    public void c(String str) {
        if (str != null) {
            this.c = str;
        } else {
            k530.j("Null buildId");
        }
    }

    public void d(String str) {
        if (str != null) {
            this.b = str;
        } else {
            k530.j("Null libraryName");
        }
    }
}
