package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lmwx;", "Lw7l;", "Luwx;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class mwx extends w7l {
    public final Object c;
    public final Object d;
    public final Object[] e;
    public final PointerInputEventHandler f;

    public mwx(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj = (i & 1) != 0 ? null : obj;
        obj2 = (i & 2) != 0 ? null : obj2;
        objArr = (i & 4) != 0 ? null : objArr;
        this.c = obj;
        this.d = obj2;
        this.e = objArr;
        this.f = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mwx)) {
            return false;
        }
        mwx mwxVar = (mwx) obj;
        if (!Intrinsics.f(this.c, mwxVar.c) || !Intrinsics.f(this.d, mwxVar.d)) {
            return false;
        }
        Object[] objArr = mwxVar.e;
        Object[] objArr2 = this.e;
        if (objArr2 != null) {
            if (objArr == null || !Arrays.equals(objArr2, objArr)) {
                return false;
            }
        } else if (objArr != null) {
            return false;
        }
        return this.f == mwxVar.f;
    }

    public final int hashCode() {
        Object obj = this.c;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.d;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.e;
        return this.f.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new uwx(this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("pointerInput");
        logVar.b().c(this.c, "key1");
        logVar.b().c(this.d, "key2");
        logVar.b().c(this.e, "keys");
        logVar.b().c(this.f, "pointerInputEventHandler");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        uwx uwxVar = (uwx) n7lVar;
        Object obj = uwxVar.p;
        Object obj2 = this.c;
        boolean z = !Intrinsics.f(obj, obj2);
        uwxVar.p = obj2;
        Object obj3 = uwxVar.q;
        Object obj4 = this.d;
        if (!Intrinsics.f(obj3, obj4)) {
            z = true;
        }
        uwxVar.q = obj4;
        Object[] objArr = uwxVar.r;
        Object[] objArr2 = this.e;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        if (objArr != null && objArr2 != null && !Arrays.equals(objArr2, objArr)) {
            z = true;
        }
        uwxVar.r = objArr2;
        Class<?> cls = uwxVar.t.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.f;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            uwxVar.e1();
        }
        uwxVar.t = pointerInputEventHandler;
    }
}
