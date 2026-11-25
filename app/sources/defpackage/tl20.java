package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import kotlin.text.c;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tl20 implements View.OnClickListener {
    public static final HashSet f = new HashSet();
    public final View.OnClickListener b;
    public final WeakReference c;
    public final WeakReference d;
    public final String e;

    public tl20(View view, View view2, String str) {
        this.b = nk20.f(view);
        this.c = new WeakReference(view2);
        this.d = new WeakReference(view);
        if (str == null) {
            k530.j("null cannot be cast to non-null type java.lang.String");
            throw null;
        }
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        this.e = c.q(lowerCase, ggz.ACTIVITY, "", false);
    }

    public final void b() {
        tl20 tl20Var;
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            View view = (View) this.c.get();
            View view2 = (View) this.d.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String strD = zox.d(view2);
                String strB = wyq.b(view2, strD);
                if (strB != null && !mcj.c0(strB, strD)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("view", zox.b(view, view2));
                    jSONObject.put("screenname", this.e);
                    if (!set.contains(this)) {
                        try {
                            tl20Var = this;
                            try {
                                y8c.c().execute(new fr8(jSONObject, strD, tl20Var, strB, (byte) 9));
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    qp6.a(tl20Var, th);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            tl20Var = this;
                        }
                    }
                }
                return;
            } catch (Exception unused) {
                return;
            }
        } catch (Throwable th4) {
            th = th4;
            tl20Var = this;
        }
        qp6.a(tl20Var, th);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (set.contains(this)) {
                return;
            }
            try {
                view.getClass();
                View.OnClickListener onClickListener = this.b;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                b();
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }
}
