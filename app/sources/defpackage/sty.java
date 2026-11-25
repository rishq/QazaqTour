package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sty extends tty {
    @Override // defpackage.tty
    public final void a(String str, Object... objArr) {
        for (tty ttyVar : uty.c) {
            ttyVar.a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // defpackage.tty
    public final void b(String str, Object... objArr) {
        for (tty ttyVar : uty.c) {
            ttyVar.b(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // defpackage.tty
    public final void c(String str, Object[] objArr, Throwable th) {
        for (tty ttyVar : uty.c) {
            ttyVar.c(str, Arrays.copyOf(objArr, objArr.length), th);
        }
    }

    @Override // defpackage.tty
    public final void d(Throwable th) {
        for (tty ttyVar : uty.c) {
            ttyVar.d(th);
        }
    }

    @Override // defpackage.tty
    public final void f(String str, Object... objArr) {
        for (tty ttyVar : uty.c) {
            ttyVar.f(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // defpackage.tty
    public final void g(int i, String str, String str2, Throwable th) {
        str2.getClass();
        throw new AssertionError();
    }

    @Override // defpackage.tty
    public final void i(String str, Object... objArr) {
        for (tty ttyVar : uty.c) {
            ttyVar.i(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // defpackage.tty
    public final void j(String str, Object... objArr) {
        for (tty ttyVar : uty.c) {
            ttyVar.j(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // defpackage.tty
    public final void k(String str, Object[] objArr, Throwable th) {
        for (tty ttyVar : uty.c) {
            ttyVar.k(str, Arrays.copyOf(objArr, objArr.length), th);
        }
    }

    public final void l(rty rtyVar) {
        if (rtyVar == this) {
            k530.l("Cannot plant Timber into itself.");
            return;
        }
        ArrayList arrayList = uty.b;
        synchronized (arrayList) {
            arrayList.add(rtyVar);
            Object[] array = arrayList.toArray(new tty[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            uty.c = (tty[]) array;
            Unit unit = Unit.a;
        }
    }

    public final void m(String str) {
        str.getClass();
        tty[] ttyVarArr = uty.c;
        int length = ttyVarArr.length;
        int i = 0;
        while (i < length) {
            tty ttyVar = ttyVarArr[i];
            i++;
            ttyVar.a.set(str);
        }
    }
}
