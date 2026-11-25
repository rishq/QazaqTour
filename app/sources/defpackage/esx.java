package defpackage;

import android.view.InflateException;
import android.view.MenuItem;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class esx implements MenuItem.OnMenuItemClickListener {
    public static final Class[] e = {MenuItem.class};
    public final /* synthetic */ byte b = 0;
    public final Object c;
    public final Object d;

    public esx(Object obj, String str) {
        this.c = obj;
        Class<?> cls = obj.getClass();
        try {
            this.d = cls.getMethod(str, e);
        } catch (Exception e2) {
            StringBuilder sbU = u.u("Couldn't resolve menu item onClick handler ", str, " in class ");
            sbU.append(cls.getName());
            InflateException inflateException = new InflateException(sbU.toString());
            inflateException.initCause(e2);
            throw inflateException;
        }
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean zBooleanValue;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Method method = (Method) obj;
                try {
                    if (method.getReturnType() == Boolean.TYPE) {
                        zBooleanValue = ((Boolean) method.invoke(obj2, menuItem)).booleanValue();
                    } else {
                        method.invoke(obj2, menuItem);
                        zBooleanValue = true;
                    }
                    return zBooleanValue;
                } catch (Exception e2) {
                    i1f.q(e2);
                    return false;
                }
            default:
                return ((MenuItem.OnMenuItemClickListener) obj2).onMenuItemClick(((vzk) obj).g(menuItem));
        }
    }

    public esx(vzk vzkVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.d = vzkVar;
        this.c = onMenuItemClickListener;
    }
}
