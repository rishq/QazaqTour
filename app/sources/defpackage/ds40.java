package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ds40 implements dxs {
    public final Context b;
    public final String c;
    public final WeakReference d;

    public ds40(gt40 gt40Var) {
        Context context = gt40Var.getContext();
        this.b = context;
        this.c = g470.A.c.x(context, gt40Var.o().b);
        this.d = new WeakReference(gt40Var);
    }

    public static /* bridge */ /* synthetic */ void i(ds40 ds40Var, HashMap map) {
        gt40 gt40Var = (gt40) ds40Var.d.get();
        if (gt40Var != null) {
            gt40Var.c("onPrecacheEvent", map);
        }
    }

    public final void k(String str, String str2, String str3, String str4) {
        sp50.b.post(new p830((Object) this, (Object) str, (Object) str2, (Object) str3, (Object) str4, (byte) 1));
    }

    public boolean p(String str) {
        String strA = sp50.a(str, "MD5");
        gt40 gt40Var = (gt40) this.d.get();
        if (gt40Var != null && strA != null) {
            gt40Var.N(strA, this);
        }
        zvz.W("VideoStreamNoopCache is doing nothing.");
        k(str, strA, "noop", "Noop cache is a noop.");
        return false;
    }

    public boolean q(String str, String[] strArr) {
        return p(str);
    }

    public boolean r(String str, String[] strArr, zr40 zr40Var) {
        return p(str);
    }

    public void j() {
    }

    @Override // defpackage.dxs
    public void release() {
    }

    public void l(int i) {
    }

    public void m(int i) {
    }

    public void n(int i) {
    }

    public void o(int i) {
    }
}
