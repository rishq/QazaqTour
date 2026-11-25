package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qa10 {
    public k930 a;
    public k930 b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    public final void a(vly vlyVar) {
        k930 k930Var;
        vly vlyVar2;
        this.e = false;
        k930 k930Var2 = this.a;
        if (Intrinsics.f(vlyVar, k930Var2 != null ? (vly) k930Var2.d : null)) {
            return;
        }
        String str = vlyVar.a.c;
        k930 k930Var3 = this.a;
        boolean zF = Intrinsics.f(str, (k930Var3 == null || (vlyVar2 = (vly) k930Var3.d) == null) ? null : vlyVar2.a.c);
        k930 k930Var4 = this.a;
        if (zF) {
            if (k930Var4 != null) {
                k930Var4.d = vlyVar;
                return;
            }
            return;
        }
        this.a = new k930((Object) k930Var4, (Object) vlyVar, (byte) 23);
        this.b = null;
        int length = vlyVar.a.c.length() + this.c;
        this.c = length;
        if (length > 100000) {
            k930 k930Var5 = this.a;
            if ((k930Var5 != null ? (k930) k930Var5.c : null) == null) {
                return;
            }
            while (true) {
                if (k930Var5 == null) {
                    k930Var = null;
                } else {
                    k930 k930Var6 = (k930) k930Var5.c;
                    if (k930Var6 != null) {
                        k930Var = (k930) k930Var6.c;
                    } else {
                        k930Var = null;
                    }
                }
                if (k930Var == null) {
                    break;
                } else {
                    k930Var5 = (k930) k930Var5.c;
                }
            }
            if (k930Var5 != null) {
                k930Var5.c = null;
            }
        }
    }
}
