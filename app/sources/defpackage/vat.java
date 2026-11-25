package defpackage;

import android.content.res.Resources;
import android.util.TypedValue;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vat {
    public final jgl a = new jgl();

    public final void a() {
        synchronized (this) {
            this.a.c();
            Unit unit = Unit.a;
        }
    }

    public final TypedValue b(Resources resources, int i) {
        TypedValue typedValue;
        synchronized (this) {
            typedValue = (TypedValue) this.a.b(i);
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i, typedValue, true);
                jgl jglVar = this.a;
                int iD = jglVar.d(i);
                Object[] objArr = jglVar.c;
                Object obj = objArr[iD];
                jglVar.b[iD] = i;
                objArr[iD] = typedValue;
            }
        }
        return typedValue;
    }
}
