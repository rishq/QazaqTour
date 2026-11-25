package defpackage;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ehc {
    public static final ehc a = new ehc();
    public static final HashMap b = new HashMap();

    public static final void a(ygc ygcVar, bhc bhcVar) {
        bhcVar.getClass();
        vuc.c(new dhc(ygcVar, bhcVar));
    }

    public static final boolean b(bhc bhcVar) {
        boolean z;
        bhcVar.getClass();
        boolean z2 = false;
        if (bhc.Unknown != bhcVar) {
            if (bhc.Core != bhcVar) {
                String string = y8c.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString(bhcVar.toKey(), null);
                if (string == null || !string.equals("15.0.2")) {
                    bhc parent = bhcVar.getParent();
                    if (parent == bhcVar) {
                        switch (chc.a[bhcVar.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                break;
                            default:
                                z2 = true;
                                break;
                        }
                        AtomicBoolean atomicBoolean = vuc.a;
                        return vuc.b(bhcVar.toKey(), y8c.b(), z2);
                    }
                    if (b(parent)) {
                        switch (chc.a[bhcVar.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                z = false;
                                break;
                            default:
                                z = true;
                                break;
                        }
                        AtomicBoolean atomicBoolean2 = vuc.a;
                        if (vuc.b(bhcVar.toKey(), y8c.b(), z)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
