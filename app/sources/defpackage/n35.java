package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n35 implements iyo {
    public Object b;
    public long c;
    public Object d;
    public Object e;
    public Object f;

    public n35(ax60 ax60Var) {
        this.f = ax60Var;
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        q15 q15Var = (q15) obj;
        q15Var.getClass();
        return new a25(new d25(q15Var, this.c, (Function1) this.d, (Function1) this.e), (Context) this.b, (qdw) this.f);
    }

    public void a(k360 k360Var) {
        this.d = k360Var;
    }

    public boolean b(long j, c360 c360Var) {
        ax60 ax60Var = (ax60) this.f;
        if (((ArrayList) this.b) == null) {
            this.b = new ArrayList();
        }
        if (((ArrayList) this.e) == null) {
            this.e = new ArrayList();
        }
        if (((ArrayList) this.b).isEmpty() || ((((c360) ((ArrayList) this.b).get(0)).y() / 1000) / 60) / 60 == ((c360Var.y() / 1000) / 60) / 60) {
            long jA = this.c + ((long) c360Var.a(null));
            ax60Var.T();
            if (jA < Math.max(0, ((Integer) se40.j.a(null)).intValue())) {
                this.c = jA;
                ((ArrayList) this.b).add(c360Var);
                ((ArrayList) this.e).add(Long.valueOf(j));
                int size = ((ArrayList) this.b).size();
                ax60Var.T();
                if (size < Math.max(1, ((Integer) se40.k.a(null)).intValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void c() {
        uj60 uj60Var = (uj60) this.f;
        uj60Var.S1();
        ((ln60) uj60Var.c).o.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = uj60Var.c2().edit();
        editorEdit.remove((String) this.e);
        editorEdit.remove((String) this.b);
        editorEdit.putLong((String) this.d, jCurrentTimeMillis);
        editorEdit.apply();
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        q15 q15Var = (q15) obj;
        q15Var.getClass();
        if (u7fVar instanceof a25) {
            return new a25(new d25(q15Var, this.c, (Function1) this.d, (Function1) this.e), (Context) this.b, (qdw) this.f);
        }
        return null;
    }
}
