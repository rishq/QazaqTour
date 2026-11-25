package defpackage;

import android.content.SharedPreferences;
import com.qazaqtour.infra.prefs.PreferenceDelegate$InvalidPreferenceTypeException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ozq {
    public final SharedPreferences a;
    public final io6 b;

    public ozq(SharedPreferences sharedPreferences, io6 io6Var) {
        sharedPreferences.getClass();
        io6Var.getClass();
        this.a = sharedPreferences;
        this.b = io6Var;
    }

    public final Object a(lzq lzqVar, Object obj, kzq kzqVar) {
        lzqVar.getClass();
        kzqVar.getClass();
        return e(obj, lzqVar.getName());
    }

    public final ycd b(lzq lzqVar, Object obj) {
        lzqVar.getClass();
        obj.getClass();
        return a930.p(new a88(this, lzqVar, obj, (Continuation) null));
    }

    public final v0s c(lzq lzqVar, Object obj, kzq kzqVar) {
        lzqVar.getClass();
        obj.getClass();
        kzqVar.getClass();
        return new m930(this, lzqVar.getName(), obj, kzqVar);
    }

    public final void d(lzq lzqVar) {
        lzqVar.getClass();
        this.a.edit().remove(lzqVar.getName()).apply();
    }

    public final Object e(Object obj, String str) {
        Object obj2 = this.a.getAll().get(str);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 == null) {
            return obj;
        }
        if ((obj2 instanceof String) || (obj2 instanceof Integer) || (obj2 instanceof Long) || (obj2 instanceof Boolean) || (obj2 instanceof Float)) {
            return obj2;
        }
        throw new PreferenceDelegate$InvalidPreferenceTypeException();
    }

    public final void f(lzq lzqVar, Object obj, kzq kzqVar) {
        lzqVar.getClass();
        obj.getClass();
        kzqVar.getClass();
        h(lzqVar.getName(), obj, kzqVar);
    }

    public final void h(String str, Object obj, kzq kzqVar) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        int iB = jwo.B(obj);
        if (iB == 0) {
            editorEdit.putString(str, (String) obj);
        } else if (iB == 1) {
            editorEdit.putInt(str, ((Number) obj).intValue());
        } else if (iB == 2) {
            editorEdit.putLong(str, ((Number) obj).longValue());
        } else if (iB == 3) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else {
            if (iB != 4) {
                throw new PreferenceDelegate$InvalidPreferenceTypeException();
            }
            editorEdit.putFloat(str, ((Number) obj).floatValue());
        }
        int i = mzq.a[kzqVar.ordinal()];
        if (i == 1) {
            gn1.U(this.b, new sno(editorEdit, null, (byte) 6));
        } else if (i == 2) {
            editorEdit.apply();
        } else {
            k530.a();
        }
    }
}
