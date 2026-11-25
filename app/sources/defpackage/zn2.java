package defpackage;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zn2 implements v0s {
    public final Fragment b;
    public final Function1 c;
    public Object d;

    public zn2(Fragment fragment, Function1 function1) {
        fragment.getClass();
        this.b = fragment;
        this.c = function1;
        fragment.getLifecycle().a(new yn2(this));
    }

    @Override // defpackage.p0s
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object getValue(Fragment fragment, dgh dghVar) {
        fragment.getClass();
        dghVar.getClass();
        Object obj = this.d;
        if (obj != null) {
            return obj;
        }
        k530.f("should never call auto-cleared-value get when it might not be available");
        return null;
    }

    @Override // defpackage.v0s
    public final void setValue(Object obj, dgh dghVar, Object obj2) {
        ((Fragment) obj).getClass();
        dghVar.getClass();
        this.d = obj2;
    }
}
