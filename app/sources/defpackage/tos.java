package defpackage;

import java.util.Collections;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class tos {
    public static final uos a;

    static {
        uos uosVar = null;
        try {
            uosVar = (uos) wos.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (uosVar == null) {
            uosVar = new uos();
        }
        a = uosVar;
    }

    public static fgh a(Class cls) {
        uos uosVar = a;
        return uosVar.m(uosVar.b(cls), Collections.EMPTY_LIST, true);
    }

    public static fgh b(Class cls) {
        uos uosVar = a;
        return uosVar.m(uosVar.b(cls), Collections.EMPTY_LIST, false);
    }

    public static fgh c(Class cls, KTypeProjection kTypeProjection) {
        uos uosVar = a;
        return uosVar.m(uosVar.b(cls), Collections.singletonList(kTypeProjection), false);
    }

    public static fgh d(Class cls, KTypeProjection... kTypeProjectionArr) {
        uos uosVar = a;
        return uosVar.m(uosVar.b(cls), w52.X(kTypeProjectionArr), false);
    }
}
