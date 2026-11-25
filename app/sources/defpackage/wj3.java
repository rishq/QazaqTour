package defpackage;

import androidx.media3.common.ParserException;
import com.google.android.gms.internal.ads.zzaz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wj3 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public int f;
    public int g;
    public final Object h;
    public final Object i;

    public wj3(rd50 rd50Var, rd50 rd50Var2, boolean z) throws zzaz {
        this.i = rd50Var;
        this.h = rd50Var2;
        this.e = z;
        rd50Var2.j(12);
        this.a = rd50Var2.w();
        rd50Var.j(12);
        this.g = rd50Var.w();
        s2j.i0("first_chunk must be 1", rd50Var.o() == 1);
        this.b = -1;
    }

    public boolean a() {
        lop lopVar = (lop) this.i;
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        lop lopVar2 = (lop) this.h;
        this.d = this.e ? lopVar2.F() : lopVar2.B();
        if (this.b == this.f) {
            this.c = lopVar.D();
            lopVar.N(4);
            int i2 = this.g - 1;
            this.g = i2;
            this.f = i2 > 0 ? lopVar.D() - 1 : -1;
        }
        return true;
    }

    public boolean b() {
        rd50 rd50Var = (rd50) this.i;
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        rd50 rd50Var2 = (rd50) this.h;
        this.d = this.e ? rd50Var2.C() : rd50Var2.B();
        if (this.b == this.f) {
            this.c = rd50Var.w();
            rd50Var.k(4);
            int i2 = this.g - 1;
            this.g = i2;
            this.f = i2 > 0 ? (-1) + rd50Var.w() : -1;
        }
        return true;
    }

    public wj3(lop lopVar, lop lopVar2, boolean z) throws ParserException {
        this.i = lopVar;
        this.h = lopVar2;
        this.e = z;
        lopVar2.M(12);
        this.a = lopVar2.D();
        lopVar.M(12);
        this.g = lopVar.D();
        fos.s("first_chunk must be 1", lopVar.m() == 1);
        this.b = -1;
    }
}
