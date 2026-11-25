package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zhl extends df1 {
    public final uhl d;
    public final uhl e;

    public zhl(Object obj) {
        super((byte) 6);
        vlf vlfVar = vlf.t;
        this.d = b.d(obj, vlfVar);
        this.e = b.d(obj, vlfVar);
    }

    @Override // defpackage.df1
    public final Object j0() {
        return ((nqw) this.d).getValue();
    }

    @Override // defpackage.df1
    public final Object k0() {
        return ((nqw) this.e).getValue();
    }

    @Override // defpackage.df1
    public final void l0(Object obj) {
        ((nqw) this.d).setValue(obj);
    }

    public final boolean p0() {
        return Intrinsics.f(((nqw) this.d).getValue(), ((nqw) this.e).getValue()) && !((Boolean) ((nqw) ((uhl) this.c)).getValue()).booleanValue();
    }

    public final void q0(Boolean bool) {
        ((nqw) this.e).setValue(bool);
    }
}
