package defpackage;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rel implements n78, m78 {
    public final ArrayList b;
    public final ko40 c;
    public int d;
    public o5r e;
    public m78 f;
    public List g;
    public boolean h;

    public rel(ArrayList arrayList, ko40 ko40Var) {
        this.c = ko40Var;
        if (arrayList.isEmpty()) {
            k530.l("Must not be empty.");
            throw null;
        }
        this.b = arrayList;
        this.d = 0;
    }

    @Override // defpackage.n78
    public final Class a() {
        return ((n78) this.b.get(0)).a();
    }

    @Override // defpackage.n78
    public final c98 b() {
        return ((n78) this.b.get(0)).b();
    }

    @Override // defpackage.n78
    public final void c() {
        List list = this.g;
        if (list != null) {
            this.c.a(list);
        }
        this.g = null;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((n78) it.next()).c();
        }
    }

    @Override // defpackage.n78
    public final void cancel() {
        this.h = true;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((n78) it.next()).cancel();
        }
    }

    @Override // defpackage.n78
    public final void d(o5r o5rVar, m78 m78Var) {
        this.e = o5rVar;
        this.f = m78Var;
        this.g = (List) this.c.acquire();
        ((n78) this.b.get(this.d)).d(o5rVar, this);
        if (this.h) {
            cancel();
        }
    }

    public final void e() {
        if (this.h) {
            return;
        }
        if (this.d < this.b.size() - 1) {
            this.d++;
            d(this.e, this.f);
        } else {
            mcj.H(this.g);
            this.f.f(new GlideException("Fetch failed", new ArrayList(this.g)));
        }
    }

    @Override // defpackage.m78
    public final void f(Exception exc) {
        List list = this.g;
        mcj.I(list, "Argument must not be null");
        list.add(exc);
        e();
    }

    @Override // defpackage.m78
    public final void n(Object obj) {
        if (obj != null) {
            this.f.n(obj);
        } else {
            e();
        }
    }
}
