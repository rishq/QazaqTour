package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qr2 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public kq6 g;
    public br6 h;
    public ar6 i;
    public lq6 j;
    public List k;
    public int l;
    public byte m;

    public final rr2 a() {
        String str;
        String str2;
        kq6 kq6Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (kq6Var = this.g) != null) {
            return new rr2(str, str2, this.c, this.d, this.e, this.f, kq6Var, this.h, this.i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }
}
