package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ngn extends dn30 implements h7g {
    public final Object c;

    public ngn(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", (byte) 2);
        this.c = obj;
    }

    public static Object E3(h7g h7gVar) {
        if (h7gVar instanceof ngn) {
            return ((ngn) h7gVar).c;
        }
        IBinder iBinderAsBinder = h7gVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            int length = declaredFields.length;
            k530.l(rr4.q(new StringBuilder(String.valueOf(length).length() + 53), "Unexpected number of IObjectWrapper declared fields: ", length));
            return null;
        }
        cn1.x(field);
        if (field.isAccessible()) {
            k530.l("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            bwm.q("Could not access the field in remoteBinder.", e);
            return null;
        } catch (NullPointerException e2) {
            bwm.q("Binder object is null.", e2);
            return null;
        }
    }

    public static h7g n3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof h7g ? (h7g) iInterfaceQueryLocalInterface : new i740(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", (byte) 0);
    }
}
