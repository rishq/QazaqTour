package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class unl extends enl implements Iterable, efh {
    public static final /* synthetic */ int i = 0;
    public final zez h;

    public unl(xnl xnlVar) {
        super(xnlVar);
        this.h = new zez(this);
    }

    @Override // defpackage.enl
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof unl) || !super.equals(obj)) {
            return false;
        }
        zez zezVar = this.h;
        int iD = zezVar.q().d();
        zez zezVar2 = ((unl) obj).h;
        if (iD != zezVar2.q().d() || zezVar.u() != zezVar2.u()) {
            return false;
        }
        for (enl enlVar : vlv.b(new s3(zezVar.q(), (byte) 3))) {
            if (!enlVar.equals(ut3.h0(zezVar2.q(), enlVar.c.f()))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.enl
    public final int hashCode() {
        zez zezVar = this.h;
        int iU = zezVar.u();
        yvw yvwVarQ = zezVar.q();
        int iD = yvwVarQ.d();
        for (int i2 = 0; i2 < iD; i2++) {
            iU = (((iU * 31) + yvwVarQ.b(i2)) * 31) + ((enl) yvwVarQ.e(i2)).hashCode();
        }
        return iU;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.h.y();
    }

    @Override // defpackage.enl
    public final cnl k(c9j c9jVar) {
        return this.h.z(this.c.i(c9jVar), c9jVar);
    }

    @Override // defpackage.enl
    public final void l(Context context, AttributeSet attributeSet) {
        context.getClass();
        super.l(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, yur.d);
        typedArrayObtainAttributes.getClass();
        int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
        zez zezVar = this.h;
        zezVar.G(resourceId);
        gn3 gn3Var = new gn3(context, false);
        int iS = zezVar.s();
        zezVar.C(iS <= 16777215 ? String.valueOf(iS) : gn3Var.b(iS));
        Unit unit = Unit.a;
        typedArrayObtainAttributes.recycle();
    }

    public final cnl p(c9j c9jVar, enl enlVar) {
        return this.h.A(this.c.i(c9jVar), c9jVar, true, enlVar);
    }

    public final cnl q(String str, boolean z, enl enlVar) {
        str.getClass();
        return this.h.B(str, z, enlVar);
    }

    @Override // defpackage.enl
    public final String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        zez zezVar = this.h;
        enl enlVarK = zezVar.k(zezVar.v());
        if (enlVarK == null) {
            enlVarK = zezVar.j(zezVar.u());
        }
        sb.append(" startDestination=");
        if (enlVarK != null) {
            sb.append("{");
            sb.append(enlVarK.toString());
            sb.append("}");
        } else if (zezVar.v() != null) {
            sb.append(zezVar.v());
        } else if (zezVar.t() != null) {
            sb.append(zezVar.t());
        } else {
            sb.append("0x" + Integer.toHexString(zezVar.s()));
        }
        return sb.toString();
    }
}
