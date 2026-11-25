package defpackage;

import android.content.Context;
import android.os.Build;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k61 implements l4f {
    public static boolean f = true;
    public final a41 a;
    public final Object b = new Object();
    public zk20 c;
    public boolean d;
    public final h61 e;

    public k61(a41 a41Var) {
        this.a = a41Var;
        h61 h61Var = new h61(this);
        this.e = h61Var;
        if (a41Var.isAttachedToWindow()) {
            Context context = a41Var.getContext();
            if (!this.d) {
                context.getApplicationContext().registerComponentCallbacks(h61Var);
                this.d = true;
            }
        }
        a41Var.addOnAttachStateChangeListener(new i61(this, (byte) 0));
    }

    @Override // defpackage.l4f
    public final void a(m4f m4fVar) {
        synchronized (this.b) {
            if (!m4fVar.s) {
                m4fVar.s = true;
                m4fVar.b();
            }
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.l4f
    public final m4f b() {
        o4f v4fVar;
        o4f t4fVar;
        m4f m4fVar;
        synchronized (this.b) {
            try {
                a41 a41Var = this.a;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    j61.d0(a41Var);
                }
                if (i >= 29) {
                    t4fVar = new t4f();
                } else {
                    if (f) {
                        try {
                            v4fVar = new r4f(this.a, new n74(), new m74());
                        } catch (Throwable unused) {
                            f = false;
                            v4fVar = new v4f(c(this.a));
                        }
                    } else {
                        v4fVar = new v4f(c(this.a));
                    }
                    t4fVar = v4fVar;
                }
                m4fVar = new m4f(t4fVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return m4fVar;
    }

    public final ur9 c(a41 a41Var) {
        zk20 zk20Var = this.c;
        if (zk20Var != null) {
            return zk20Var;
        }
        zk20 zk20Var2 = new zk20(a41Var.getContext());
        zk20Var2.setClipChildren(false);
        zk20Var2.setClipToPadding(false);
        zk20Var2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        a41Var.addView(zk20Var2, -1);
        this.c = zk20Var2;
        return zk20Var2;
    }
}
