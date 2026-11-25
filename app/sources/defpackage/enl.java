package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class enl {
    public static final /* synthetic */ int g = 0;
    public final String b;
    public final m050 c;
    public unl d;
    public CharSequence e;
    public final yvw f;

    static {
        new LinkedHashMap();
    }

    public enl(vwl vwlVar) {
        vwlVar.getClass();
        LinkedHashMap linkedHashMap = pjm.b;
        this.b = cn1.R(vwlVar.getClass());
        this.c = new m050(this);
        this.f = new yvw(0);
    }

    public final kml d() {
        yvw yvwVar = this.f;
        kml kmlVar = yvwVar.d() == 0 ? null : (kml) ut3.h0(yvwVar, R.id.action_placeholder_to_flyoverFragment);
        if (kmlVar != null) {
            return kmlVar;
        }
        unl unlVar = this.d;
        if (unlVar != null) {
            return unlVar.d();
        }
        return null;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof enl)) {
                m050 m050Var = this.c;
                ArrayList arrayListE = m050Var.e();
                enl enlVar = (enl) obj;
                yvw yvwVar = enlVar.f;
                m050 m050Var2 = enlVar.c;
                boolean zEquals = arrayListE.equals(m050Var2.e());
                yvw yvwVar2 = this.f;
                if (yvwVar2.d() != yvwVar.d()) {
                    z = false;
                    break;
                }
                Iterator it = vlv.b(new zvw(yvwVar2)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!Intrinsics.f(ut3.h0(yvwVar2, iIntValue), ut3.h0(yvwVar, iIntValue))) {
                        z = false;
                        break;
                    }
                }
                if (f().size() != enlVar.f().size()) {
                    z2 = false;
                    break;
                }
                Iterator it2 = ((Iterable) CollectionsKt.J(f().entrySet()).b).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!enlVar.f().containsKey(entry.getKey()) || !Intrinsics.f(enlVar.f().get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (m050Var.f() != m050Var2.f() || !Intrinsics.f(m050Var.h(), m050Var2.h()) || !zEquals || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    public final Map f() {
        return sjk.m(this.c.d());
    }

    public int hashCode() {
        m050 m050Var = this.c;
        int iF = m050Var.f() * 31;
        String strH = m050Var.h();
        int iHashCode = iF + (strH != null ? strH.hashCode() : 0);
        for (bnl bnlVar : m050Var.e()) {
            int i = iHashCode * 31;
            String str = bnlVar.a;
            int iHashCode2 = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = bnlVar.b;
            int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = bnlVar.c;
            iHashCode = iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }
        yvw yvwVar = this.f;
        yvwVar.getClass();
        int i2 = 0;
        while (true) {
            if (!(i2 < yvwVar.d())) {
                break;
            }
            int i3 = i2 + 1;
            kml kmlVar = (kml) yvwVar.e(i2);
            int i4 = ((iHashCode * 31) + kmlVar.a) * 31;
            nol nolVar = kmlVar.b;
            iHashCode = i4 + (nolVar != null ? nolVar.hashCode() : 0);
            Bundle bundle = kmlVar.c;
            if (bundle != null) {
                iHashCode = x9j.y(bundle) + (iHashCode * 31);
            }
            i2 = i3;
        }
        for (String str4 : f().keySet()) {
            int iA = fbu.a(iHashCode * 31, 31, str4);
            Object obj = f().get(str4);
            iHashCode = iA + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public cnl k(c9j c9jVar) {
        return this.c.i(c9jVar);
    }

    public void l(Context context, AttributeSet attributeSet) {
        String strValueOf;
        context.getClass();
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, yur.e);
        typedArrayObtainAttributes.getClass();
        String string = typedArrayObtainAttributes.getString(2);
        m050 m050Var = this.c;
        m050Var.m(string);
        if (typedArrayObtainAttributes.hasValue(1)) {
            m050Var.k(typedArrayObtainAttributes.getResourceId(1, 0));
            int iF = m050Var.f();
            if (iF <= 16777215) {
                strValueOf = String.valueOf(iF);
            } else {
                try {
                    strValueOf = context.getResources().getResourceName(iF);
                    strValueOf.getClass();
                } catch (Resources.NotFoundException unused) {
                    strValueOf = String.valueOf(iF);
                }
            }
            m050Var.l(strValueOf);
        }
        this.e = typedArrayObtainAttributes.getText(0);
        Unit unit = Unit.a;
        typedArrayObtainAttributes.recycle();
    }

    public final void n(int i, kml kmlVar) {
        kmlVar.getClass();
        if (!(this instanceof jj)) {
            if (i != 0) {
                this.f.c(i, kmlVar);
                return;
            } else {
                k530.l("Cannot have an action with actionId 0");
                return;
            }
        }
        throw new UnsupportedOperationException("Cannot add action " + i + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("(");
        m050 m050Var = this.c;
        if (m050Var.g() == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(m050Var.f()));
        } else {
            sb.append(m050Var.g());
        }
        sb.append(")");
        String strH = m050Var.h();
        if (strH != null && !StringsKt.T(strH)) {
            sb.append(" route=");
            sb.append(m050Var.h());
        }
        if (this.e != null) {
            sb.append(" label=");
            sb.append(this.e);
        }
        return sb.toString();
    }
}
