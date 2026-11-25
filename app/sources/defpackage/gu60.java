package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gu60 {
    public final long a;
    public final ci40 b;
    public final int c;
    public final z270 d;
    public final long e;
    public final ci40 f;
    public final int g;
    public final z270 h;
    public final long i;
    public final long j;

    public gu60(long j, ci40 ci40Var, int i, z270 z270Var, long j2, ci40 ci40Var2, int i2, z270 z270Var2, long j3, long j4) {
        this.a = j;
        this.b = ci40Var;
        this.c = i;
        this.d = z270Var;
        this.e = j2;
        this.f = ci40Var2;
        this.g = i2;
        this.h = z270Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gu60.class != obj.getClass()) {
            return false;
        }
        gu60 gu60Var = (gu60) obj;
        return this.a == gu60Var.a && this.c == gu60Var.c && this.e == gu60Var.e && this.g == gu60Var.g && this.i == gu60Var.i && this.j == gu60Var.j && mz50.k(this.b, gu60Var.b) && mz50.k(this.d, gu60Var.d) && mz50.k(this.f, gu60Var.f) && mz50.k(this.h, gu60Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j)});
    }
}
