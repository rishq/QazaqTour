package defpackage;

import android.app.Application;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g5q extends bl20 {
    public final sb60 c;
    public final zdk d;
    public final ofy e;
    public final Application f;
    public final hz0 g;
    public Long h;
    public final e6x i;
    public final e6x j;
    public final e6x k;
    public final g1s l;
    public final m4w m;
    public final e1s n;
    public final e6x o;
    public final g1s p;

    public g5q(sb60 sb60Var, zdk zdkVar, ofy ofyVar, Application application, hz0 hz0Var, ki8 ki8Var) {
        ofyVar.getClass();
        hz0Var.getClass();
        this.c = sb60Var;
        this.d = zdkVar;
        this.e = ofyVar;
        this.f = application;
        this.g = hz0Var;
        y9a y9aVar = y9a.b;
        e6x e6xVarO = al6.O(y9aVar);
        this.i = e6xVarO;
        e6x e6xVarO2 = al6.O(y9aVar);
        this.j = e6xVarO2;
        s4q s4qVar = s4q.a;
        e6x e6xVarO3 = al6.O(s4qVar);
        this.k = e6xVarO3;
        this.l = oo3.U(ut3.f0(ki8Var.a.a(ggc.PetProfiles), e6xVarO2, e6xVarO, e6xVarO3, new a85(5, null, (byte) 1)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), new h5q(false, y9aVar, jaa.b, s4qVar));
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.m = m4wVarC;
        this.n = oo3.r(m4wVarC);
        e6x e6xVarO4 = al6.O(n3q.a);
        this.o = e6xVarO4;
        this.p = oo3.s(e6xVarO4);
    }

    public final String B6() {
        Long l = this.h;
        String strValueOf = l != null ? String.valueOf(l.longValue()) : null;
        return strValueOf == null ? "" : strValueOf;
    }

    public final void C6(long j) {
        Object next;
        String str;
        Iterator it = ((Iterable) this.j.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((o4q) next).a != j);
        o4q o4qVar = (o4q) next;
        if (o4qVar == null || (str = o4qVar.b) == null) {
            return;
        }
        o3q o3qVar = new o3q(j, str);
        e6x e6xVar = this.o;
        e6xVar.getClass();
        e6xVar.m(null, o3qVar);
    }

    public final void D6(long j) {
        Object next;
        Iterator it = ((Iterable) this.i.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((o4q) next).a != j);
        o4q o4qVar = (o4q) next;
        if (o4qVar == null) {
            return;
        }
        r4q r4qVar = new r4q(j, o4qVar.b, o4qVar.c, null, false, false);
        e6x e6xVar = this.k;
        e6xVar.getClass();
        e6xVar.m(null, r4qVar);
    }

    public final void E6() {
        this.g.b(new z7y(B6()));
        e6x e6xVar = this.k;
        e6xVar.getClass();
        e6xVar.m(null, s4q.a);
    }

    public final boolean F6(long j) {
        Object value = this.k.getValue();
        r4q r4qVar = value instanceof r4q ? (r4q) value : null;
        x3q x3qVar = r4qVar != null ? new x3q(r4qVar.a) : null;
        return x3qVar != null && x3qVar.a == j;
    }

    public final void G6(String str) {
        tfj.h(this.e.a(), "PetTaggingViewModel", str, null, null, null, 28);
        this.m.a(Unit.a);
    }

    public final u4q H6() {
        e6x e6xVar = this.i;
        return ((List) e6xVar.getValue()).isEmpty() ? s4q.a : new t4q((List) e6xVar.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object I6(long j, yk6 yk6Var) {
        f5q f5qVar;
        Object objM;
        long j2;
        e6x e6xVar;
        Object value;
        Object objA;
        if (yk6Var instanceof f5q) {
            f5qVar = (f5q) yk6Var;
            int i = f5qVar.k;
            if ((i & Level.ALL_INT) != 0) {
                f5qVar.k = i - Level.ALL_INT;
            } else {
                f5qVar = new f5q(this, yk6Var);
            }
        } else {
            f5qVar = new f5q(this, yk6Var);
        }
        f5q f5qVar2 = f5qVar;
        Object obj = f5qVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f5qVar2.k;
        if (i2 == 0) {
            hzg.W(obj);
            Long l = this.h;
            if (l == null) {
                G6("Cannot tag pet for unsynced map");
                return Boolean.FALSE;
            }
            long jLongValue = l.longValue();
            f5qVar2.h = j;
            f5qVar2.k = 1;
            objM = this.d.M(jLongValue, j, f5qVar2);
            if (objM == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = f5qVar2.h;
            hzg.W(obj);
            objM = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        boolean z = objM instanceof fct;
        boolean z2 = !z;
        if (!z) {
            List list = (List) objM;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(J6((a4q) it.next()));
            }
            e6x e6xVar2 = this.j;
            e6xVar2.getClass();
            e6xVar2.m(null, arrayList);
            this.g.b(new b8y(B6(), String.valueOf(j2)));
        }
        Throwable thB = gct.b(objM);
        if (thB != null) {
            do {
                e6xVar = this.k;
                value = e6xVar.getValue();
                objA = (u4q) value;
                q4q q4qVar = objA instanceof q4q ? (q4q) objA : null;
                if (q4qVar != null) {
                    objA = q4q.a(q4qVar, null, null, false, false, 11);
                }
            } while (!e6xVar.k(value, objA));
            G6("Error tagging pet " + j2 + ", " + thB);
        }
        return Boolean.valueOf(z2);
    }

    public final o4q J6(a4q a4qVar) {
        String str;
        long j = a4qVar.a;
        String str2 = a4qVar.b;
        y3q y3qVar = a4qVar.d;
        if (y3qVar != null) {
            long j2 = y3qVar.a;
            ri1.a.getClass();
            str = new oeg(ri1.a(this.f), d6e.j(j2, "photos/", "/image"), feg.c, tdg.b, "", false, null, false, false, null, null, null, null, null, null, 65504).p;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        return new o4q(j, str2, str, a4qVar.e);
    }

    public final void K6(String str) {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
            objA = (u4q) value;
            if (objA != null) {
                if (objA instanceof q4q) {
                    objA = q4q.a((q4q) objA, StringsKt.r0(str).toString(), null, false, false, 6);
                } else if (objA instanceof r4q) {
                    objA = r4q.a((r4q) objA, StringsKt.r0(str).toString(), null, false, false, 61);
                }
            }
        } while (!e6xVar.k(value, objA));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    public final void L6(Uri uri) {
        ep0 ep0Var;
        Uri uri2;
        e6x e6xVar = this.k;
        u4q u4qVar = (u4q) e6xVar.getValue();
        if (u4qVar == null) {
            ep0Var = null;
        } else if (u4qVar instanceof q4q) {
            ep0Var = ep0.Create;
        } else if (u4qVar instanceof r4q) {
            ep0Var = ep0.Edit;
        } else {
            ep0Var = null;
        }
        while (true) {
            Object value = e6xVar.getValue();
            Object objA = (u4q) value;
            if (objA == null) {
                uri2 = uri;
            } else if (objA instanceof q4q) {
                Uri uri3 = uri;
                objA = q4q.a((q4q) objA, null, uri3, false, false, 5);
                uri2 = uri3;
            } else {
                uri2 = uri;
                if (objA instanceof r4q) {
                    objA = r4q.a((r4q) objA, null, uri2, false, false, 55);
                }
            }
            if (e6xVar.k(value, objA)) {
                break;
            } else {
                uri = uri2;
            }
        }
        if (uri2 == null || ep0Var == null) {
            return;
        }
        this.g.b(new x7y(B6(), ep0Var));
    }
}
