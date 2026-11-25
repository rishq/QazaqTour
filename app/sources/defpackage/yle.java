package defpackage;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yle {
    public final ki a;

    public yle(ki kiVar) {
        kiVar.getClass();
        this.a = kiVar;
    }

    public final uo1 a() {
        WeakReference weakReference = this.a.d;
        ComponentCallbacks2 componentCallbacks2 = weakReference != null ? (Activity) weakReference.get() : null;
        a23 a23Var = componentCallbacks2 instanceof a23 ? (a23) componentCallbacks2 : null;
        if (a23Var != null) {
            return a23Var.c();
        }
        return null;
    }
}
