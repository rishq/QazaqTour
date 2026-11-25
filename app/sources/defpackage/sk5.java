package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sk5 {
    public final wce a;
    public eg4 b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final vug d = new vug();
    public boolean e = true;
    public final ArrayList h = new ArrayList();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public sk5(wce wceVar, eg4 eg4Var) {
        this.a = wceVar;
        this.b = eg4Var;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            this.g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i = this.g;
        if (i > 0) {
            rao raoVar = this.b.a;
            raoVar.w0(mao.d);
            raoVar.d[raoVar.e - raoVar.b[raoVar.c - 1].b] = i;
            this.g = 0;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        eg4 eg4Var = this.b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        eg4Var.getClass();
        if (size != 0) {
            rao raoVar2 = eg4Var.a;
            raoVar2.w0(l9o.d);
            u2j.M(raoVar2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                rao raoVar = this.b.a;
                raoVar.w0(bao.d);
                int i3 = raoVar.e - raoVar.b[raoVar.c - 1].b;
                int[] iArr = raoVar.d;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.i = -1;
            } else {
                int i4 = this.k;
                int i5 = this.j;
                b();
                rao raoVar2 = this.b.a;
                raoVar2.w0(w9o.d);
                int i6 = raoVar2.e - raoVar2.b[raoVar2.c - 1].b;
                int[] iArr2 = raoVar2.d;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        zjw zjwVar = this.a.G;
        int i = z ? zjwVar.i : zjwVar.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            wk5.a("Tried to seek backward");
        }
        if (i2 > 0) {
            rao raoVar = this.b.a;
            raoVar.w0(e9o.d);
            raoVar.d[raoVar.e - raoVar.b[raoVar.c - 1].b] = i2;
            this.f = i;
        }
    }

    public final void e() {
        zjw zjwVar = this.a.G;
        if (zjwVar.c > 0) {
            int i = zjwVar.i;
            vug vugVar = this.d;
            if (vugVar.a(-2) != i) {
                if (!this.c && this.e) {
                    d(false);
                    this.b.a.w0(r9o.d);
                    this.c = true;
                }
                if (i > 0) {
                    rce rceVarA = zjwVar.a(i);
                    vugVar.c(i);
                    d(false);
                    rao raoVar = this.b.a;
                    raoVar.w0(q9o.d);
                    u2j.M(raoVar, 0, rceVarA);
                    this.c = true;
                }
            }
        }
    }

    public final void f(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                wk5.a("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}
