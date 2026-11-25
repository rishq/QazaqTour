package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class lvw {
    public final ofy a;
    public final eaz b;
    public final ruw c;
    public final kvw d;

    public lvw(ofy ofyVar, eaz eazVar, ruw ruwVar) {
        ofyVar.getClass();
        eazVar.getClass();
        ruwVar.getClass();
        this.a = ofyVar;
        this.b = eazVar;
        this.c = ruwVar;
        this.d = new kvw(this);
    }

    public final void a(ivw ivwVar) {
        this.a.o().g(this.b, this.c, ivwVar);
    }

    public final void b(String str) {
        this.a.o().g(this.b, this.c, new hvw(str));
    }

    public final kvw c() {
        return this.d;
    }

    public final ruw d() {
        return this.c;
    }

    public final ofy e() {
        return this.a;
    }

    public final eaz f() {
        return this.b;
    }

    public final void g(Object obj, String str) {
        this.a.m(new dvp(str, obj), this.b);
    }

    public final void h(String str, Function1 function1) {
        ruw ruwVar = new ruw(str, this.c);
        ofy ofyVar = this.a;
        eaz eazVar = this.b;
        lvw lvwVar = new lvw(ofyVar, eazVar, ruwVar);
        phd.r(str, ofyVar.o(), eazVar, ruwVar);
        try {
            function1.invoke(lvwVar);
            phd.k(str, ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k(str, ofyVar.o(), eazVar, lvwVar.c);
            throw th;
        }
    }
}
