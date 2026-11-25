package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tm1 implements View.OnClickListener {
    public final View b;
    public final String c;
    public Method d;
    public Context e;

    public tm1(View view, String str) {
        this.b = view;
        this.c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        OnClickBytecodeEntrypoint.onClick(view);
        Method method2 = this.d;
        if (method2 == null) {
            View view2 = this.b;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.c;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    cjd.h(u.u("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view "), view2.getClass(), str);
                    return;
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.d = method;
                        this.e = context;
                        method2 = method;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            method2.invoke(this.e, view);
        } catch (IllegalAccessException e) {
            i1f.n("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            i1f.n("Could not execute method for android:onClick", e2);
        }
    }
}
