package androidx.databinding;

import android.util.Log;
import android.view.View;
import defpackage.ek20;
import defpackage.h68;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends h68 {
    public final HashSet a = new HashSet();
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();

    @Override // defpackage.h68
    public final ek20 b(int i, View[] viewArr) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ek20 ek20VarB = ((h68) it.next()).b(i, viewArr);
            if (ek20VarB != null) {
                return ek20VarB;
            }
        }
        if (f()) {
            return b(i, viewArr);
        }
        return null;
    }

    @Override // defpackage.h68
    public final ek20 c(View view, int i) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ek20 ek20VarC = ((h68) it.next()).c(view, i);
            if (ek20VarC != null) {
                return ek20VarC;
            }
        }
        if (f()) {
            return c(view, i);
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            int iD = ((h68) it.next()).d(str);
            if (iD != 0) {
                return iD;
            }
        }
        if (f()) {
            return d(str);
        }
        return 0;
    }

    public final void e(h68 h68Var) {
        if (this.a.add(h68Var.getClass())) {
            this.b.add(h68Var);
            Iterator it = h68Var.a().iterator();
            while (it.hasNext()) {
                e((h68) it.next());
            }
        }
    }

    public final boolean f() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.c;
        boolean z = false;
        for (String str : copyOnWriteArrayList) {
            try {
                Class<?> cls = Class.forName(str);
                if (h68.class.isAssignableFrom(cls)) {
                    e((h68) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e);
            } catch (InstantiationException e2) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e2);
            }
        }
        return z;
    }
}
