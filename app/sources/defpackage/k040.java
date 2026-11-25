package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k040 implements Comparable {
    public final r040 b;
    public final boolean c;
    public final String d;
    public final int e;
    public final Object f;
    public final l040 g;
    public Integer h;
    public i60 i;
    public boolean j;
    public a040 k;
    public euw l;
    public final xm m;

    /* JADX WARN: Multi-variable type inference failed */
    public k040(int i, String str, l040 l040Var) {
        Uri uri;
        String host;
        this.b = r040.c ? new r040() : null;
        this.f = new Object();
        int iHashCode = 0;
        this.j = false;
        this.k = null;
        this.c = i;
        this.d = str;
        this.g = l040Var;
        xm xmVar = new xm();
        xmVar.a = 2500;
        this.m = xmVar;
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.e = iHashCode;
    }

    public rc2 a(j040 j040Var) {
        return new rc2(j040Var, mcj.k0(j040Var));
    }

    public final String b() {
        boolean z = this.c;
        String str = this.d;
        return z ? d6e.o(Integer.toString(1), "-", str) : str;
    }

    public Map c() {
        return Collections.EMPTY_MAP;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.h.intValue() - ((k040) obj).h.intValue();
    }

    public final void d(String str) {
        if (r040.c) {
            this.b.a(Thread.currentThread().getId(), str);
        }
    }

    public abstract void e(Object obj);

    public final void f(String str) {
        i60 i60Var = this.i;
        if (i60Var != null) {
            synchronized (((HashSet) i60Var.b)) {
                ((HashSet) i60Var.b).remove(this);
            }
            synchronized (((ArrayList) i60Var.c)) {
                Iterator it = ((ArrayList) i60Var.c).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            i60Var.p();
        }
        if (r040.c) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new hr30(this, str, id, (byte) 1));
            } else {
                this.b.a(id, str);
                this.b.b(toString());
            }
        }
    }

    public final void g() {
        euw euwVar;
        synchronized (this.f) {
            euwVar = this.l;
        }
        if (euwVar != null) {
            euwVar.D(this);
        }
    }

    public final void h(rc2 rc2Var) {
        euw euwVar;
        List list;
        synchronized (this.f) {
            euwVar = this.l;
        }
        if (euwVar != null) {
            a040 a040Var = (a040) rc2Var.d;
            if (a040Var != null) {
                if (a040Var.e >= System.currentTimeMillis()) {
                    String strB = b();
                    synchronized (euwVar) {
                        list = (List) ((HashMap) euwVar.c).remove(strB);
                    }
                    if (list != null) {
                        if (s040.a) {
                            s040.c("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), strB);
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((qvy) euwVar.f).u((k040) it.next(), rc2Var, null);
                        }
                        return;
                    }
                    return;
                }
            }
            euwVar.D(this);
        }
    }

    public final void i() {
        i60 i60Var = this.i;
        if (i60Var != null) {
            i60Var.p();
        }
    }

    public final boolean j() {
        boolean z;
        synchronized (this.f) {
            z = this.j;
        }
        return z;
    }

    public byte[] k() {
        return null;
    }

    public final String toString() {
        String strValueOf = String.valueOf(Integer.toHexString(this.e));
        synchronized (this.f) {
        }
        return "[ ] " + this.d + ServerSentEventKt.SPACE + "0x".concat(strValueOf) + " NORMAL " + this.h;
    }
}
