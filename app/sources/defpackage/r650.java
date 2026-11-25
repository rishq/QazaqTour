package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r650 implements View.OnClickListener {
    public final t850 b;
    public final vl8 c;
    public je40 d;
    public bf40 e;
    public String f;
    public Long g;
    public WeakReference h;

    public r650(t850 t850Var, vl8 vl8Var) {
        this.b = t850Var;
        this.c = vl8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2;
        OnClickBytecodeEntrypoint.onClick(view);
        WeakReference weakReference = this.h;
        if (weakReference == null || weakReference.get() != view) {
            return;
        }
        if (this.f != null && this.g != null) {
            HashMap map = new HashMap();
            map.put("id", this.f);
            this.c.getClass();
            map.put("time_interval", String.valueOf(System.currentTimeMillis() - this.g.longValue()));
            map.put("messageType", "onePointFiveClick");
            this.b.b(map);
        }
        this.f = null;
        this.g = null;
        WeakReference weakReference2 = this.h;
        if (weakReference2 == null || (view2 = (View) weakReference2.get()) == null) {
            return;
        }
        view2.setClickable(false);
        view2.setOnClickListener(null);
        this.h = null;
    }
}
