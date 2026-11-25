package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a78 implements p78, m78 {
    public final List b;
    public final nh8 c;
    public final o78 d;
    public int e = -1;
    public wgh f;
    public List g;
    public int h;
    public volatile s6l i;
    public File j;

    public a78(List list, nh8 nh8Var, o78 o78Var) {
        this.b = list;
        this.c = nh8Var;
        this.d = o78Var;
    }

    @Override // defpackage.p78
    public final boolean b() {
        while (true) {
            List list = this.g;
            boolean z = false;
            if (list != null && this.h < list.size()) {
                this.i = null;
                while (!z && this.h < this.g.size()) {
                    List list2 = this.g;
                    int i = this.h;
                    this.h = i + 1;
                    u6l u6lVar = (u6l) list2.get(i);
                    File file = this.j;
                    nh8 nh8Var = this.c;
                    this.i = u6lVar.a(file, nh8Var.e, nh8Var.f, nh8Var.i);
                    if (this.i != null && this.c.c(this.i.c.a()) != null) {
                        this.i.c.d(this.c.o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.e + 1;
            this.e = i2;
            if (i2 >= this.b.size()) {
                return false;
            }
            wgh wghVar = (wgh) this.b.get(this.e);
            nh8 nh8Var2 = this.c;
            File fileB = nh8Var2.h.a().b(new b78(wghVar, nh8Var2.n));
            this.j = fileB;
            if (fileB != null) {
                this.f = wghVar;
                this.g = this.c.c.a().f(fileB);
                this.h = 0;
            }
        }
    }

    @Override // defpackage.p78
    public final void cancel() {
        s6l s6lVar = this.i;
        if (s6lVar != null) {
            s6lVar.c.cancel();
        }
    }

    @Override // defpackage.m78
    public final void f(Exception exc) {
        this.d.a(this.f, exc, this.i.c, c98.DATA_DISK_CACHE);
    }

    @Override // defpackage.m78
    public final void n(Object obj) {
        this.d.c(this.f, obj, this.i.c, c98.DATA_DISK_CACHE, this.f);
    }
}
