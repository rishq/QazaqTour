package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dyg implements hfw, ubl {
    public final /* synthetic */ byte b;
    public boolean c;
    public Object d;
    public Object e;

    public dyg(zah zahVar, c1 c1Var) {
        boolean z = true;
        this.b = (byte) 1;
        this.d = zahVar;
        this.e = c1Var;
        if (!zahVar.d && c1Var.invoke(o6h.a) != z5t.IGNORE) {
            z = false;
        }
        this.c = z;
    }

    @Override // defpackage.ubl
    public void a() {
        if (this.c) {
            ((lly) this.e).n((tny) this.d);
        }
    }

    @Override // defpackage.ubl
    public boolean b(long j, mfv mfvVar, int i) {
        x5i x5iVar;
        lly llyVar = (lly) this.e;
        if (!llyVar.i() || llyVar.l().a.c.length() == 0 || (x5iVar = llyVar.d) == null || x5iVar.h() == null) {
            return false;
        }
        vmd vmdVar = llyVar.l;
        if (vmdVar != null) {
            vmd.a(vmdVar);
        }
        llyVar.o = j;
        llyVar.t = -1;
        llyVar.e(true);
        long jE = e(llyVar.l(), llyVar.o, true, mfvVar);
        if (i >= 2) {
            this.c = true;
            this.d = new tny(jE);
        }
        return true;
    }

    @Override // defpackage.hfw
    public void c(cj9 cj9Var) {
        hfw hfwVar = (hfw) this.d;
        try {
            ((r96) this.e).accept(cj9Var);
            hfwVar.c(cj9Var);
        } catch (Throwable th) {
            hvo.K(th);
            this.c = true;
            cj9Var.dispose();
            v9a.error(th, hfwVar);
        }
    }

    public boolean d(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((s39) this.e).c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (uq50.D(((usq) obj).a, j)) {
                break;
            }
            i++;
        }
        usq usqVar = (usq) obj;
        if (usqVar != null) {
            return usqVar.h;
        }
        return false;
    }

    public long e(vly vlyVar, long j, boolean z, mfv mfvVar) {
        lly llyVar = (lly) this.e;
        long jV = llyVar.v(vlyVar, j, z, false, mfvVar, false, null);
        if (!tny.a(jV, (tny) this.d)) {
            this.c = false;
        }
        llyVar.r(tny.c(jV) ? rhf.Cursor : rhf.Selection);
        return jV;
    }

    @Override // defpackage.ubl
    public boolean f(long j, mfv mfvVar) {
        x5i x5iVar;
        lly llyVar = (lly) this.e;
        if (!llyVar.i() || llyVar.l().a.c.length() == 0 || (x5iVar = llyVar.d) == null || x5iVar.h() == null) {
            return false;
        }
        e(llyVar.l(), j, false, mfvVar);
        return true;
    }

    @Override // defpackage.ubl
    public boolean g(long j) {
        x5i x5iVar;
        lly llyVar = (lly) this.e;
        if (!llyVar.i() || llyVar.l().a.c.length() == 0 || (x5iVar = llyVar.d) == null || x5iVar.h() == null) {
            return false;
        }
        e(llyVar.l(), j, false, e3o.o);
        return true;
    }

    public void h(e070 e070Var) {
        synchronized (this.d) {
            try {
                ArrayDeque arrayDeque = (ArrayDeque) this.e;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.e = arrayDeque;
                }
                arrayDeque.add(e070Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ubl
    public boolean i(long j) {
        lly llyVar = (lly) this.e;
        x5i x5iVar = llyVar.d;
        if (x5iVar == null || x5iVar.h() == null || !llyVar.i()) {
            return false;
        }
        llyVar.t = -1;
        vmd vmdVar = llyVar.l;
        if (vmdVar != null) {
            vmd.a(vmdVar);
        }
        e(llyVar.l(), j, false, e3o.o);
        return true;
    }

    public void j(Task task) {
        e070 e070Var;
        synchronized (this.d) {
            if (((ArrayDeque) this.e) != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.d) {
                        try {
                            e070Var = (e070) ((ArrayDeque) this.e).poll();
                            if (e070Var == null) {
                                this.c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    e070Var.a(task);
                }
            }
        }
    }

    @Override // defpackage.hfw
    public void onError(Throwable th) {
        if (this.c) {
            eo1.E(th);
        } else {
            ((hfw) this.d).onError(th);
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        if (this.c) {
            return;
        }
        ((hfw) this.d).onSuccess(obj);
    }

    public String toString() {
        switch (this.b) {
            case 1:
                return "JavaTypeEnhancementState(jsr305=" + ((zah) this.d) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ dyg(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
    }

    public dyg() {
        this.b = (byte) 4;
        this.d = new Object();
    }

    public dyg(lly llyVar) {
        this.b = (byte) 3;
        this.e = llyVar;
        this.c = true;
    }
}
