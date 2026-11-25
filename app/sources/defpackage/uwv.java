package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uwv implements tqp, p33, shh {
    public final String b;
    public final boolean c;
    public final ylj d;
    public final bxv e;
    public boolean f;
    public final Path a = new Path();
    public final lb1 g = new lb1((byte) 3);

    public uwv(ylj yljVar, v33 v33Var, lxv lxvVar) {
        this.b = lxvVar.a;
        this.c = lxvVar.d;
        this.d = yljVar;
        bxv bxvVar = new bxv((List) lxvVar.c.c);
        this.e = bxvVar;
        v33Var.f(bxvVar);
        bxvVar.a(this);
    }

    @Override // defpackage.p33
    public final void a() {
        this.f = false;
        this.d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[SYNTHETIC] */
    @Override // defpackage.ja6
    public final void b(List list, List list2) {
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i >= arrayList2.size()) {
                this.e.m = arrayList;
                return;
            }
            ja6 ja6Var = (ja6) arrayList2.get(i);
            if (ja6Var instanceof at00) {
                at00 at00Var = (at00) ja6Var;
                if (at00Var.c == sxv.SIMULTANEOUSLY) {
                    this.g.b.add(at00Var);
                    at00Var.c(this);
                } else if (!(ja6Var instanceof twt)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    twt twtVar = (twt) ja6Var;
                    twtVar.b.a(this);
                    arrayList.add(twtVar);
                }
            } else if (!(ja6Var instanceof twt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                twt twtVar2 = (twt) ja6Var;
                twtVar2.b.a(this);
                arrayList.add(twtVar2);
            }
            i++;
        }
    }

    @Override // defpackage.rhh
    public final void c(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        t4l.g(qhhVar, i, arrayList, qhhVar2, this);
    }

    @Override // defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        if (obj == gmj.N) {
            this.e.k(s39Var);
        }
    }

    @Override // defpackage.ja6
    public final String getName() {
        return this.b;
    }

    @Override // defpackage.tqp
    public final Path getPath() {
        boolean z = this.f;
        bxv bxvVar = this.e;
        Path path = this.a;
        if (z && bxvVar.e == null) {
            return path;
        }
        path.reset();
        if (this.c) {
            this.f = true;
            return path;
        }
        Path path2 = (Path) bxvVar.f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.g.i(path);
        this.f = true;
        return path;
    }
}
